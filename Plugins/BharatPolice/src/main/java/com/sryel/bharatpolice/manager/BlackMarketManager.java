package com.sryel.bharatpolice.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.Base64Util;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.model.BlackMarketItem;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BlackMarketManager {

    private final BharatPolice plugin;
    private final Map<Integer, BlackMarketItem> activeAuctions = new ConcurrentHashMap<>();

    public BlackMarketManager(BharatPolice plugin) {
        this.plugin = plugin;
        initTable();
        loadAuctions();
        startExpirationTask();
    }

    private void initTable() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 Statement stmt = con.createStatement()) {
                
                String storageType = BharatCore.getInstance().getConfig().getString("storage.type", "H2").toUpperCase();
                if (storageType.equals("POSTGRES")) {
                    stmt.execute("CREATE TABLE IF NOT EXISTS bharat_police_blackmarket (" +
                            "id SERIAL PRIMARY KEY, " +
                            "seller_uuid VARCHAR(36), " +
                            "item_data TEXT, " +
                            "starting_bid DOUBLE PRECISION, " +
                            "buy_now_price DOUBLE PRECISION, " +
                            "current_bid DOUBLE PRECISION DEFAULT 0.0, " +
                            "highest_bidder VARCHAR(36), " +
                            "expires_at BIGINT)");
                } else {
                    stmt.execute("CREATE TABLE IF NOT EXISTS bharat_police_blackmarket (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "seller_uuid VARCHAR(36), " +
                            "item_data TEXT, " +
                            "starting_bid DOUBLE, " +
                            "buy_now_price DOUBLE, " +
                            "current_bid DOUBLE DEFAULT 0.0, " +
                            "highest_bidder VARCHAR(36), " +
                            "expires_at BIGINT)");
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to initialize BlackMarket table: " + e.getMessage());
            }
        });
    }

    private void loadAuctions() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM bharat_police_blackmarket WHERE expires_at > " + System.currentTimeMillis())) {
                
                while (rs.next()) {
                    int id = rs.getInt("id");
                    UUID seller = UUID.fromString(rs.getString("seller_uuid"));
                    ItemStack item = Base64Util.itemStackFromBase64(rs.getString("item_data"));
                    double startingBid = rs.getDouble("starting_bid");
                    double buyNowPrice = rs.getDouble("buy_now_price");
                    double currentBid = rs.getDouble("current_bid");
                    
                    String bidderStr = rs.getString("highest_bidder");
                    UUID highestBidder = bidderStr != null && !bidderStr.isEmpty() ? UUID.fromString(bidderStr) : null;
                    
                    long expiresAt = rs.getLong("expires_at");

                    BlackMarketItem bmItem = new BlackMarketItem(id, seller, item, startingBid, buyNowPrice, currentBid, highestBidder, expiresAt);
                    activeAuctions.put(id, bmItem);
                }
                plugin.getLogger().info("Loaded " + activeAuctions.size() + " active Black Market auctions.");
            } catch (SQLException | IOException e) {
                plugin.getLogger().severe("Error loading Black Market auctions: " + e.getMessage());
            }
        });
    }

    public List<BlackMarketItem> getActiveAuctions() {
        return new ArrayList<>(activeAuctions.values());
    }

    public void listNewItem(UUID seller, ItemStack item, double startingBid, double buyNow, long expiresAt) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_police_blackmarket (seller_uuid, item_data, starting_bid, buy_now_price, current_bid, highest_bidder, expires_at) VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
                
                ps.setString(1, seller.toString());
                ps.setString(2, Base64Util.itemStackToBase64(item));
                ps.setDouble(3, startingBid);
                ps.setDouble(4, buyNow);
                ps.setDouble(5, startingBid); // current bid starts at startingBid if no one has bid
                ps.setString(6, null);
                ps.setLong(7, expiresAt);
                
                ps.executeUpdate();
                
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        BlackMarketItem bmItem = new BlackMarketItem(id, seller, item, startingBid, buyNow, startingBid, null, expiresAt);
                        activeAuctions.put(id, bmItem);
                    }
                }
            } catch (SQLException | IOException e) {
                e.printStackTrace();
            }
        });
    }

    public void placeBid(UUID bidder, int auctionId, double bidAmount) {
        BlackMarketItem item = activeAuctions.get(auctionId);
        if (item == null || item.isExpired()) return;

        item.setCurrentBid(bidAmount);
        item.setHighestBidder(bidder);

        if (bidAmount >= item.getBuyNowPrice() && item.getBuyNowPrice() > 0) {
            // Auto-sold!
            item.setCurrentBid(item.getBuyNowPrice());
            finalizeAuction(item);
        } else {
            // Just update DB
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                     PreparedStatement ps = con.prepareStatement("UPDATE bharat_police_blackmarket SET current_bid = ?, highest_bidder = ? WHERE id = ?")) {
                    ps.setDouble(1, item.getCurrentBid());
                    ps.setString(2, item.getHighestBidder().toString());
                    ps.setInt(3, item.getId());
                    ps.executeUpdate();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            });
        }
    }

    private void finalizeAuction(BlackMarketItem item) {
        activeAuctions.remove(item.getId());
        
        // Mark as expired in DB
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("UPDATE bharat_police_blackmarket SET expires_at = ? WHERE id = ?")) {
                ps.setLong(1, System.currentTimeMillis() - 1000); // Expiry in the past
                ps.setInt(2, item.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        // Add item to highest bidder's mailbox or inventory (depends on core setup)
        // Add funds to seller
        if (item.getHighestBidder() != null) {
            double finalAmount = item.getCurrentBid();
            BharatCore.getInstance().getProfileManager().getProfile(item.getSeller()).addBalance(finalAmount);
            // Delivery to highest bidder
            org.bukkit.entity.Player winner = Bukkit.getPlayer(item.getHighestBidder());
            if (winner != null && winner.isOnline()) {
                java.util.HashMap<Integer, ItemStack> left = winner.getInventory().addItem(item.getItem());
                com.sryel.bharatcore.utils.CC.send(winner, "&aYou won a Black Market auction for &e$" + finalAmount + "&a!");
                if (!left.isEmpty()) {
                    winner.getWorld().dropItemNaturally(winner.getLocation(), left.get(0));
                }
            } else {
                // If offline, store it in Mailbox if available (not implemented here, drop for now or keep in claim/mail system)
                // Assuming BharatCore mailbox
                try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                     PreparedStatement mailPs = con.prepareStatement("INSERT INTO bharat_mail (receiver_uuid, sender_name, message) VALUES (?, ?, ?)")) {
                    mailPs.setString(1, item.getHighestBidder().toString());
                    mailPs.setString(2, "BlackMarket");
                    mailPs.setString(3, "You won an auction! Since you were offline, please contact an admin to claim your item.");
                    mailPs.executeUpdate();
                } catch (Exception ignored) {}
            }

            org.bukkit.entity.Player seller = Bukkit.getPlayer(item.getSeller());
            if (seller != null && seller.isOnline()) {
                com.sryel.bharatcore.utils.CC.send(seller, "&aYour Black Market item sold for &e$" + finalAmount + "&a!");
            }
        } else {
            // Return to seller
            org.bukkit.entity.Player seller = Bukkit.getPlayer(item.getSeller());
            if (seller != null && seller.isOnline()) {
                seller.getInventory().addItem(item.getItem());
                com.sryel.bharatcore.utils.CC.send(seller, "&cYour Black Market item expired without any bids and was returned.");
            }
        }
    }

    private void startExpirationTask() {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            List<BlackMarketItem> toFinalize = new ArrayList<>();
            for (BlackMarketItem item : activeAuctions.values()) {
                if (item.isExpired()) {
                    toFinalize.add(item);
                }
            }
            for (BlackMarketItem item : toFinalize) {
                finalizeAuction(item);
            }
        }, 20 * 60, 20 * 60); // Check every minute
    }
}

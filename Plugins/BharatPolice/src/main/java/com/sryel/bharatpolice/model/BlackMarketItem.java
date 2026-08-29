package com.sryel.bharatpolice.model;

import org.bukkit.inventory.ItemStack;
import java.util.UUID;

public class BlackMarketItem {
    private final int id;
    private final UUID seller;
    private final ItemStack item;
    private final double startingBid;
    private final double buyNowPrice;
    private double currentBid;
    private UUID highestBidder;
    private final long expiresAt;

    public BlackMarketItem(int id, UUID seller, ItemStack item, double startingBid, double buyNowPrice, double currentBid, UUID highestBidder, long expiresAt) {
        this.id = id;
        this.seller = seller;
        this.item = item;
        this.startingBid = startingBid;
        this.buyNowPrice = buyNowPrice;
        this.currentBid = currentBid;
        this.highestBidder = highestBidder;
        this.expiresAt = expiresAt;
    }

    public int getId() { return id; }
    public UUID getSeller() { return seller; }
    public ItemStack getItem() { return item; }
    public double getStartingBid() { return startingBid; }
    public double getBuyNowPrice() { return buyNowPrice; }
    public double getCurrentBid() { return currentBid; }
    public UUID getHighestBidder() { return highestBidder; }
    public long getExpiresAt() { return expiresAt; }

    public void setCurrentBid(double bid) { this.currentBid = bid; }
    public void setHighestBidder(UUID bidder) { this.highestBidder = bidder; }

    public boolean isExpired() {
        return System.currentTimeMillis() >= expiresAt;
    }
}

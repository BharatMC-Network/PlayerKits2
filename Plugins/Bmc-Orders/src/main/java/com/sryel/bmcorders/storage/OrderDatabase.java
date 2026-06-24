package com.sryel.bmcorders.storage;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ItemSerializer;
import com.sryel.bmcorders.utils.Order;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderDatabase {

    private final BMCOrders plugin;
    private HikariDataSource dataSource;
    private final boolean useCore;
    private final com.sryel.bharatcore.manager.DatabaseManager coreDb;
    private final String tableOrders;

    public OrderDatabase(BMCOrders plugin) {
        this.plugin = plugin;
        
        FileConfiguration cfg = plugin.getConfig();
        this.useCore = cfg.getBoolean("database.use-core-database", true);
        
        com.sryel.bharatcore.manager.DatabaseManager db = null;
        if (useCore) {
            org.bukkit.plugin.Plugin corePlugin = Bukkit.getPluginManager().getPlugin("Bharat-core");
            if (corePlugin instanceof com.sryel.bharatcore.BharatCore && corePlugin.isEnabled()) {
                db = ((com.sryel.bharatcore.BharatCore) corePlugin).getDatabaseManager();
            } else {
                plugin.getLogger().warning("Bharat-core not found or not enabled. Falling back to local H2 database.");
            }
        }
        this.coreDb = db;
        
        String prefix = cfg.getString("database.table-prefix", "bmc_orders_");
        this.tableOrders = prefix + "orders";
        
        initializeConnection(cfg);
        createTables();
    }

    private void initializeConnection(FileConfiguration cfg) {
        if (useCore && coreDb != null) {
            plugin.getLogger().info("Using centralized BharatCore database connection.");
            return;
        }

        // Try local MySQL/MariaDB first if useCore is false
        if (!useCore) {
            try {
                plugin.getLogger().info("Attempting to connect to local MySQL database...");
                HikariConfig hc = new HikariConfig();
                hc.setJdbcUrl("jdbc:mysql://" + cfg.getString("database.host", "localhost")
                        + ":" + cfg.getInt("database.port", 3306)
                        + "/" + cfg.getString("database.database", "bharatmc")
                        + "?useSSL=false&autoReconnect=true&allowPublicKeyRetrieval=true");
                hc.setUsername(cfg.getString("database.username", "root"));
                hc.setPassword(cfg.getString("database.password", "password"));
                hc.setMaximumPoolSize(5);
                hc.setPoolName("BMCOrders-Pool");
                hc.setConnectionTimeout(5000); // fail fast
                
                dataSource = new HikariDataSource(hc);
                try (Connection conn = dataSource.getConnection()) {
                    plugin.getLogger().info("Successfully connected to local MySQL database.");
                    return;
                }
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to connect to local MySQL: " + e.getMessage() + ". Falling back to H2 database.");
                if (dataSource != null) {
                    dataSource.close();
                    dataSource = null;
                }
            }
        }

        // Fallback to H2 database
        plugin.getLogger().info("Initializing local H2 database...");
        try {
            HikariConfig hc = new HikariConfig();
            java.io.File dbFile = new java.io.File(plugin.getDataFolder(), "storage/orders_data");
            if (!dbFile.getParentFile().exists()) dbFile.getParentFile().mkdirs();
            
            hc.setJdbcUrl("jdbc:h2:" + dbFile.getAbsolutePath());
            hc.setDriverClassName("org.h2.Driver");
            hc.setMaximumPoolSize(5);
            hc.setConnectionTimeout(10000);
            
            dataSource = new HikariDataSource(hc);
            plugin.getLogger().info("Successfully initialized local H2 database.");
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to initialize H2 database: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private Connection getConnection() throws SQLException {
        return (useCore && coreDb != null) ? coreDb.getConnection() : dataSource.getConnection();
    }

    private void createTables() {
        String sql = "CREATE TABLE IF NOT EXISTS " + tableOrders + " ("
                + "id VARCHAR(36) NOT NULL PRIMARY KEY,"
                + "owner_uuid VARCHAR(36) NOT NULL,"
                + "owner_name VARCHAR(32) NOT NULL,"
                + "item_data TEXT NOT NULL,"
                + "requested_amount INT NOT NULL,"
                + "delivered_amount INT NOT NULL DEFAULT 0,"
                + "claimed_amount INT NOT NULL DEFAULT 0,"
                + "price_per_item DOUBLE NOT NULL,"
                + "created_time BIGINT NOT NULL,"
                + "expiry_time BIGINT NOT NULL,"
                + "status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE'"
                + ")";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            try {
                stmt.execute("ALTER TABLE " + tableOrders + " ADD COLUMN claimed_amount INT NOT NULL DEFAULT 0");
            } catch (SQLException e) {
                // Column probably already exists, safe to ignore
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to create orders table: " + e.getMessage());
        }
    }

    public void saveOrder(Order order) {
        String selectSql = "SELECT 1 FROM " + tableOrders + " WHERE id = ?";
        String insertSql = "INSERT INTO " + tableOrders + " "
                + "(id, owner_uuid, owner_name, item_data, requested_amount, delivered_amount, claimed_amount, price_per_item, created_time, expiry_time, status) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        String updateSql = "UPDATE " + tableOrders + " SET delivered_amount = ?, claimed_amount = ?, status = ? WHERE id = ?";
        
        try (Connection conn = getConnection()) {
            boolean exists = false;
            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setString(1, order.getId().toString());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        exists = true;
                    }
                }
            }
            
            if (exists) {
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setInt(1, order.getDeliveredAmount());
                    ps.setInt(2, order.getClaimedAmount());
                    ps.setString(3, order.getStatus().name());
                    ps.setString(4, order.getId().toString());
                    ps.executeUpdate();
                }
            } else {
                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    ps.setString(1, order.getId().toString());
                    ps.setString(2, order.getOwnerUuid().toString());
                    ps.setString(3, order.getOwnerName());
                    ps.setString(4, ItemSerializer.serialize(order.getRequestedItem()));
                    ps.setInt(5, order.getRequestedAmount());
                    ps.setInt(6, order.getDeliveredAmount());
                    ps.setInt(7, order.getClaimedAmount());
                    ps.setDouble(8, order.getPricePerItem());
                    ps.setLong(9, order.getCreatedTime());
                    ps.setLong(10, order.getExpiryTime());
                    ps.setString(11, order.getStatus().name());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to save/update order: " + e.getMessage());
        }
    }

    public void updateOrder(Order order) {
        String sql = "UPDATE " + tableOrders + " SET delivered_amount = ?, claimed_amount = ?, status = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getDeliveredAmount());
            ps.setInt(2, order.getClaimedAmount());
            ps.setString(3, order.getStatus().name());
            ps.setString(4, order.getId().toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to update order: " + e.getMessage());
        }
    }

    public void deleteOrder(UUID id) {
        String sql = "DELETE FROM " + tableOrders + " WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id.toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to delete order: " + e.getMessage());
        }
    }

    public List<Order> loadAllActive() {
        String sql = "SELECT * FROM " + tableOrders + " WHERE status IN ('ACTIVE','PARTIALLY_FULFILLED') OR delivered_amount > claimed_amount";
        return loadWithQuery(sql);
    }

    public List<Order> loadByOwner(UUID ownerUuid) {
        String sql = "SELECT * FROM " + tableOrders + " WHERE owner_uuid = ?";
        List<Order> result = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ownerUuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(fromResultSet(rs));
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to load player orders: " + e.getMessage());
        }
        return result;
    }

    private List<Order> loadWithQuery(String sql) {
        List<Order> result = new ArrayList<>();
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(fromResultSet(rs));
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to load orders: " + e.getMessage());
        }
        return result;
    }

    private Order fromResultSet(ResultSet rs) throws SQLException {
        Order o = new Order();
        o.setId(UUID.fromString(rs.getString("id")));
        o.setOwnerUuid(UUID.fromString(rs.getString("owner_uuid")));
        o.setOwnerName(rs.getString("owner_name"));
        o.setRequestedItem(ItemSerializer.deserialize(rs.getString("item_data")));
        o.setRequestedAmount(rs.getInt("requested_amount"));
        o.setDeliveredAmount(rs.getInt("delivered_amount"));
        o.setClaimedAmount(rs.getInt("claimed_amount"));
        o.setPricePerItem(rs.getDouble("price_per_item"));
        o.setCreatedTime(rs.getLong("created_time"));
        o.setExpiryTime(rs.getLong("expiry_time"));
        o.setStatus(Order.Status.valueOf(rs.getString("status")));
        return o;
    }

    public void close() {
        if (dataSource != null && !dataSource.isClosed()) dataSource.close();
    }
}

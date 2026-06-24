package com.sryel.bmcorders.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    public enum Status { ACTIVE, PARTIALLY_FULFILLED, FULFILLED, EXPIRED, CANCELLED }

    private UUID id;
    private UUID ownerUuid;
    private String ownerName;
    private ItemStack requestedItem;   // The item type (amount = 1 for reference)
    private int requestedAmount;       // Total items wanted
    private int deliveredAmount;       // Items delivered so far
    private int claimedAmount;         // Items claimed by owner so far
    private double pricePerItem;       // Price buyer pays per delivered item
    private long createdTime;
    private long expiryTime;
    private Status status;

    public boolean isExpired() {
        return System.currentTimeMillis() > expiryTime && status == Status.ACTIVE;
    }

    public boolean isFulfilled() {
        return deliveredAmount >= requestedAmount;
    }

    public int getRemainingAmount() {
        return Math.max(0, requestedAmount - deliveredAmount);
    }

    public double getTotalPrice() {
        return requestedAmount * pricePerItem;
    }

    public double getPaidSoFar() {
        return deliveredAmount * pricePerItem;
    }

    public double getRemainingPayout() {
        return getRemainingAmount() * pricePerItem;
    }

    public int getClaimableAmount() {
        return Math.max(0, deliveredAmount - claimedAmount);
    }
}

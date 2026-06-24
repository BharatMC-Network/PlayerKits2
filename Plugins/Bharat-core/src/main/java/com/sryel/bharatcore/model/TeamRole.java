package com.sryel.bharatcore.model;

public enum TeamRole {
    LEADER(3),
    ADMIN(2),
    MODERATOR(1),
    MEMBER(0);

    private final int weight;

    TeamRole(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public boolean isAtLeast(TeamRole role) {
        return this.weight >= role.weight;
    }

    public static TeamRole fromString(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (Exception e) {
            return MEMBER;
        }
    }
}

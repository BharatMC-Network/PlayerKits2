package com.sryel.bharatcore.bounty.model;

import java.util.UUID;

public record ClaimRecord(long id, UUID killerId, String killerName, UUID targetId, String targetName, double amount, long createdAt) {}

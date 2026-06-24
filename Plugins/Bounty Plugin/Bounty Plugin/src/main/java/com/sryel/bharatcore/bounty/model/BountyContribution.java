package com.sryel.bharatcore.bounty.model;

import java.util.UUID;

public record BountyContribution(
        long id,
        UUID targetId,
        String targetName,
        UUID placerId,
        String placerName,
        double amount,
        long createdAt
) {
}

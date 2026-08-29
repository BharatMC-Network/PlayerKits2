package com.sryel.bmccoinflip.api;

import com.sryel.bmccoinflip.model.CoinFlip;
import com.sryel.bmccoinflip.service.CoinFlipManager;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public final class CoinFlipApi {
    private final CoinFlipManager manager;

    public CoinFlipApi(CoinFlipManager manager) {
        this.manager = manager;
    }

    public Collection<CoinFlip> getActiveCoinFlips() {
        return manager.getActiveCoinFlips();
    }

    public Optional<CoinFlip> getCoinFlip(UUID id) {
        return manager.getCoinFlip(id);
    }
}

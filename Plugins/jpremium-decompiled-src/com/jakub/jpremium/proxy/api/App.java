/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.proxy.api;

import com.jakub.jpremium.proxy.api.JPremiumApi;
import com.jakub.jpremium.proxy.api.user.User;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface App {
    public Set<? extends User> getUserProfiles();

    public Optional<? extends User> getUserProfileByUniqueId(UUID var1);

    public Optional<? extends User> getUserProfileByPremiumId(UUID var1);

    public Optional<? extends User> getUserProfileByNickname(String var1);

    public Optional<? extends User> fetchUserProfileByUniqueId(UUID var1);

    public Optional<? extends User> fetchUserProfileByPremiumId(UUID var1);

    public Optional<? extends User> fetchUserProfileByNickname(String var1);

    public void forceLogin(User var1);

    public void forceRegister(User var1, String var2);

    public void forceUnregister(User var1);

    public void forceChangePassword(User var1, String var2);

    public void forceCreatePassword(User var1, String var2);

    public void forcePremium(User var1);

    public void forceCracked(User var1);

    public void forceStartSession(User var1);

    public void forceDestroySession(User var1);

    public void forceChangeEmailAddress(User var1, String var2);

    public void forcePurgeUserProfile(User var1);

    @Deprecated
    public void forceRecoveryPassword(User var1);

    public boolean validatePassword(User var1, String var2);

    public boolean validateSecondFactorCode(User var1, int var2);

    public static App getApp() {
        return JPremiumApi.getApp();
    }
}


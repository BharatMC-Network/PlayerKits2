package com.bharatmc.login.api;

/**
 * Static accessor for the BharatMC-Login API.
 */
public class BharatLoginAPI {
    private static volatile BharatLoginProvider provider;

    /**
     * Internal method to set the provider instance.
     */
    public static void setProvider(BharatLoginProvider p) {
        if (provider != null) {
            throw new IllegalStateException("BharatLoginProvider is already set!");
        }
        provider = p;
    }

    /**
     * Checks if the BharatLoginProvider is initialized and ready.
     */
    public static boolean isAvailable() {
        return provider != null;
    }

    /**
     * Gets the BharatLoginProvider instance.
     * @return The API provider.
     */
    public static BharatLoginProvider get() {
        if (provider == null) {
            throw new IllegalStateException("BharatLoginAPI is not initialized yet!");
        }
        return provider;
    }
}

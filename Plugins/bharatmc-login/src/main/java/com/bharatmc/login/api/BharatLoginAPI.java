package com.bharatmc.login.api;

/**
 * Static accessor for the BharatMC-Login API.
 */
public class BharatLoginAPI {
    private static BharatLoginProvider provider;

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

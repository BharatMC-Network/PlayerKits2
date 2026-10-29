package net.bharatmc.sync.exceptions;

import com.google.gson.JsonObject;

/**
 * Custom exception for API errors with detailed error information
 */
public class ApiException extends Exception {
    
    private final int statusCode;
    private final JsonObject errorData;
    private final String errorMessage;
    
    public ApiException(int statusCode, String message, JsonObject errorData) {
        super(message);
        this.statusCode = statusCode;
        this.errorMessage = message;
        this.errorData = errorData;
    }
    
    public ApiException(int statusCode, String message) {
        this(statusCode, message, null);
    }
    
    public int getStatusCode() {
        return statusCode;
    }
    
    public JsonObject getErrorData() {
        return errorData;
    }
    
    public String getErrorMessage() {
        return errorMessage;
    }
    
    /**
     * Check if this is an insufficient balance error
     */
    public boolean isInsufficientBalance() {
        if (statusCode == 400 && errorData != null) {
            return errorData.has("currentBalance") && errorData.has("requestedAmount");
        }
        return errorMessage != null && errorMessage.toLowerCase().contains("insufficient balance");
    }
    
    /**
     * Get current balance from error data (for insufficient balance errors)
     */
    public double getCurrentBalance() {
        if (errorData != null && errorData.has("currentBalance")) {
            return errorData.get("currentBalance").getAsDouble();
        }
        return 0;
    }
    
    /**
     * Get requested amount from error data (for insufficient balance errors)
     */
    public double getRequestedAmount() {
        if (errorData != null && errorData.has("requestedAmount")) {
            return errorData.get("requestedAmount").getAsDouble();
        }
        return 0;
    }
    
    /**
     * Get user-friendly error message
     */
    public String getUserFriendlyMessage() {
        if (isInsufficientBalance()) {
            double current = getCurrentBalance();
            double requested = getRequestedAmount();
            double needed = requested - current;
            return String.format("Insufficient balance. Has: %.0f BMC, Needs: %.0f BMC, Short by: %.0f BMC", 
                current, requested, needed);
        }
        return errorMessage != null ? errorMessage : "Unknown error occurred";
    }
}

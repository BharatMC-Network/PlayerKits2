package net.bharatmc.sync.exceptions;

/**
 * Exception thrown when a player has insufficient balance for an operation
 */
public class InsufficientBalanceException extends ApiException {
    
    private final String playerName;
    private final double currentBalance;
    private final double requestedAmount;
    
    public InsufficientBalanceException(String playerName, double currentBalance, double requestedAmount) {
        super(400, String.format("Player %s has insufficient balance: %.0f BMC (required: %.0f BMC)", 
            playerName, currentBalance, requestedAmount));
        this.playerName = playerName;
        this.currentBalance = currentBalance;
        this.requestedAmount = requestedAmount;
    }
    
    public String getPlayerName() {
        return playerName;
    }
    
    public double getCurrentBalance() {
        return currentBalance;
    }
    
    public double getRequestedAmount() {
        return requestedAmount;
    }
    
    public double getShortfall() {
        return requestedAmount - currentBalance;
    }
    
    @Override
    public String getUserFriendlyMessage() {
        return String.format("Insufficient balance. Current: %.0f BMC, Required: %.0f BMC, Short by: %.0f BMC", 
            currentBalance, requestedAmount, getShortfall());
    }
}

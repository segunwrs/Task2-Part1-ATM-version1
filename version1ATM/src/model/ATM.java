package model;

/**
 * ATM class - Represents an ATM machine
 * Based on class diagram: ATM with location, ATMId, authenticate, and
 * makeTransaction
 */
public class ATM {
    private String atmId;
    private String location;
    private Bank bank;
    private double cashAvailable;
    private String status;

    public ATM(String atmId, String location, Bank bank) {
        this.atmId = atmId;
        this.location = location;
        this.bank = bank;
        this.cashAvailable = 10000.0; // Default cash
        this.status = "Active";
    }

    public String getAtmId() {
        return atmId;
    }

    public String getLocation() {
        return location;
    }

    public double getCashAvailable() {
        return cashAvailable;
    }

    public String getStatus() {
        return status;
    }

    /**
     * Authenticate customer using card and PIN
     * 
     * @param cardNumber Card number
     * @param pin        PIN code
     * @return Customer object if authenticated, null otherwise
     */
    public Customer authenticate(String cardNumber, int pin) {
        return bank.validateCustomer(cardNumber, pin);
    }

    /**
     * Make a transaction (placeholder)
     */
    public void makeTransaction() {
        // Placeholder for transaction logic
    }

    /**
     * Dispense cash from ATM
     * 
     * @param amount Amount to dispense
     * @return true if successful, false if insufficient cash
     */
    public boolean dispenseCash(double amount) {
        if (amount > 0 && amount <= cashAvailable) {
            cashAvailable -= amount;
            return true;
        }
        return false;
    }

    /**
     * Accept deposit into ATM
     * 
     * @param amount Amount deposited
     */
    public void acceptDeposit(double amount) {
        if (amount > 0) {
            cashAvailable += amount;
        }
    }

    /**
     * Check ATM status
     * 
     * @return Status string
     */
    public String checkStatus() {
        return String.format("ATM ID: %s\nLocation: %s\nStatus: %s\nCash Available: $%.2f",
                atmId, location, status, cashAvailable);
    }
}

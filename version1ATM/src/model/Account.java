package model;

/**
 * Account class - Represents a bank account
 * Based on class diagram: Account with accountNo and balance
 */
public class Account {
    private String accountNo;
    private double balance;

    public Account(String accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Credit (add) amount to account
     * @param amount Amount to add
     * @return true if successful, false otherwise
     */
    public boolean credit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Debit (subtract) amount from account
     * @param amount Amount to subtract
     * @return true if successful, false if insufficient funds
     */
    public boolean debit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Account[%s] Balance: $%.2f", accountNo, balance);
    }
}

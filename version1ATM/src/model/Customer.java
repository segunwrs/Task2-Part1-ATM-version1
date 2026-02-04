package model;

/**
 * Customer class - Represents a bank customer
 * Based on class diagram: Customer with name, customerId, and operations
 */
public class Customer {
    private String name;
    private String customerId;
    private Account account;
    private Card card;

    public Customer(String name, String customerId, Account account, Card card) {
        this.name = name;
        this.customerId = customerId;
        this.account = account;
        this.card = card;
    }

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Account getAccount() {
        return account;
    }

    public Card getCard() {
        return card;
    }

    /**
     * Check account balance
     * 
     * @return Current balance
     */
    public double checkBalance() {
        return account.getBalance();
    }

    /**
     * Deposit funds into account
     * 
     * @param amount Amount to deposit
     * @return true if successful
     */
    public boolean deposit(double amount) {
        return account.credit(amount);
    }

    /**
     * Withdraw funds from account
     * 
     * @param amount Amount to withdraw
     * @return true if successful, false if insufficient funds
     */
    public boolean withdraw(double amount) {
        return account.debit(amount);
    }

    /**
     * Transfer funds to another account
     * 
     * @param amount        Amount to transfer
     * @param targetAccount Target account
     * @return true if successful, false if insufficient funds
     */
    public boolean transfer(double amount, Account targetAccount) {
        if (account.debit(amount)) {
            targetAccount.credit(amount);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Customer[%s - %s]", customerId, name);
    }
}

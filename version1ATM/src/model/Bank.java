package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Bank class - Manages customers and validates authentication
 * Based on class diagram: Bank with validateCustomer and processTransaction
 */
public class Bank {
    private List<Customer> customers;

    public Bank() {
        this.customers = new ArrayList<>();
    }

    /**
     * Add a customer to the bank
     * 
     * @param customer Customer to add
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Validate customer credentials
     * 
     * @param cardNumber Card number
     * @param pin        PIN code
     * @return Customer object if valid, null otherwise
     */
    public Customer validateCustomer(String cardNumber, int pin) {
        for (Customer customer : customers) {
            if (customer.getCard().getCardNumber().equals(cardNumber) &&
                    customer.getCard().getPin() == pin) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Process transaction (placeholder for complex transaction logic)
     */
    public void processTransaction() {
        // Placeholder for bank-level transaction processing
    }

    public List<Customer> getCustomers() {
        return customers;
    }
}

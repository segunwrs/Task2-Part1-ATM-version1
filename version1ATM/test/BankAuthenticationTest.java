import model.*;

/**
 * Integration Test for Bank Authentication
 * Tests bank-level customer validation and multi-customer scenarios
 */
public class BankAuthenticationTest {

    private static int passed = 0;
    private static int failed = 0;
    private static Bank bank;
    private static Customer customer1;
    private static Customer customer2;

    public static void main(String[] args) {
        System.out.println("=== BankAuthenticationTest (Integration Test) ===\n");

        testValidateCustomer1();
        testValidateCustomer2();
        testValidateWithWrongPIN();
        testValidateWithWrongCard();
        testMultipleCustomersIndependence();
        testBankCustomerList();

        printResults();
    }

    private static void setUp() {
        bank = new Bank();

        // Setup customer 1
        Account acc1 = new Account("ACC-001", 5000.0);
        Card card1 = new Card("CARD-1234", 1234);
        customer1 = new Customer("Jack", "CUST-001", acc1, card1);
        bank.addCustomer(customer1);

        // Setup customer 2
        Account acc2 = new Account("ACC-002", 1000.0);
        Card card2 = new Card("CARD-5678", 5678);
        customer2 = new Customer("John", "CUST-002", acc2, card2);
        bank.addCustomer(customer2);
    }

    private static void testValidateCustomer1() {
        setUp();

        Customer validated = bank.validateCustomer("CARD-1234", 1234);
        assertNotNull("Customer 1 should be validated", validated);
        assertEquals("Should validate as Jack", "Jack", validated.getName());
        assertEquals("Should have correct customer ID", "CUST-001", validated.getCustomerId());
    }

    private static void testValidateCustomer2() {
        setUp();

        Customer validated = bank.validateCustomer("CARD-5678", 5678);
        assertNotNull("Customer 2 should be validated", validated);
        assertEquals("Should validate as John", "John", validated.getName());
        assertEquals("Should have correct customer ID", "CUST-002", validated.getCustomerId());
    }

    private static void testValidateWithWrongPIN() {
        setUp();

        Customer validated = bank.validateCustomer("CARD-1234", 9999);
        assertNull("Validation should fail with wrong PIN", validated);
    }

    private static void testValidateWithWrongCard() {
        setUp();

        Customer validated = bank.validateCustomer("CARD-9999", 1234);
        assertNull("Validation should fail with wrong card number", validated);
    }

    private static void testMultipleCustomersIndependence() {
        setUp();

        // Transfer from customer1 to customer2
        double initialBalance1 = customer1.checkBalance();
        double initialBalance2 = customer2.checkBalance();
        double transferAmount = 1000.0;

        assertTrue("Transfer should succeed",
                customer1.transfer(transferAmount, customer2.getAccount()));

        assertEquals("Customer 1 balance should decrease",
                initialBalance1 - transferAmount, customer1.checkBalance());
        assertEquals("Customer 2 balance should increase",
                initialBalance2 + transferAmount, customer2.checkBalance());

        // Verify both customers can still be validated
        assertNotNull("Customer 1 should still be valid",
                bank.validateCustomer("CARD-1234", 1234));
        assertNotNull("Customer 2 should still be valid",
                bank.validateCustomer("CARD-5678", 5678));
    }

    private static void testBankCustomerList() {
        setUp();

        assertEquals("Bank should have 2 customers", 2, bank.getCustomers().size());
        assertTrue("Bank should contain customer 1", bank.getCustomers().contains(customer1));
        assertTrue("Bank should contain customer 2", bank.getCustomers().contains(customer2));
    }

    // Helper methods
    private static void assertTrue(String msg, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg);
        }
    }

    private static void assertEquals(String msg, double expected, double actual) {
        if (Math.abs(expected - actual) < 0.01) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg + " (expected: " + expected + ", actual: " + actual + ")");
        }
    }

    private static void assertEquals(String msg, int expected, int actual) {
        if (expected == actual) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg + " (expected: " + expected + ", actual: " + actual + ")");
        }
    }

    private static void assertEquals(String msg, String expected, String actual) {
        if (expected.equals(actual)) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg + " (expected: " + expected + ", actual: " + actual + ")");
        }
    }

    private static void assertNotNull(String msg, Object obj) {
        if (obj != null) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg);
        }
    }

    private static void assertNull(String msg, Object obj) {
        if (obj == null) {
            passed++;
            System.out.println("✓ " + msg);
        } else {
            failed++;
            System.out.println("✗ FAILED: " + msg);
        }
    }

    private static void printResults() {
        System.out.println("\n--- Results ---");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        if (failed == 0) {
            System.out.println("✓ All tests passed!\n");
        }
    }
}

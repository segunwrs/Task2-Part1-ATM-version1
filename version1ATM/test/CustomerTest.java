import model.*;

/**
 * Unit Test for Customer class
 * Tests customer operations: deposit, withdraw, transfer
 */
public class CustomerTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== CustomerTest (Unit Test) ===\n");

        testCheckBalance();
        testDeposit();
        testWithdraw();
        testWithdrawInsufficientFunds();
        testTransfer();
        testTransferInsufficientFunds();

        printResults();
    }

    private static void testCheckBalance() {
        Account account = new Account("ACC-001", 5000.0);
        Card card = new Card("CARD-1234", 1234);
        Customer customer = new Customer("Jack", "CUST-001", account, card);

        assertEquals("Balance should be 5000", 5000.0, customer.checkBalance());
    }

    private static void testDeposit() {
        Account account = new Account("ACC-001", 5000.0);
        Card card = new Card("CARD-1234", 1234);
        Customer customer = new Customer("Jack", "CUST-001", account, card);

        assertTrue("Deposit should succeed", customer.deposit(1000.0));
        assertEquals("Balance should be 6000", 6000.0, customer.checkBalance());
    }

    private static void testWithdraw() {
        Account account = new Account("ACC-001", 5000.0);
        Card card = new Card("CARD-1234", 1234);
        Customer customer = new Customer("Jack", "CUST-001", account, card);

        assertTrue("Withdraw should succeed", customer.withdraw(2000.0));
        assertEquals("Balance should be 3000", 3000.0, customer.checkBalance());
    }

    private static void testWithdrawInsufficientFunds() {
        Account account = new Account("ACC-001", 5000.0);
        Card card = new Card("CARD-1234", 1234);
        Customer customer = new Customer("Jack", "CUST-001", account, card);

        assertFalse("Withdraw should fail with insufficient funds", customer.withdraw(6000.0));
        assertEquals("Balance should remain 5000", 5000.0, customer.checkBalance());
    }

    private static void testTransfer() {
        Account account1 = new Account("ACC-001", 5000.0);
        Card card1 = new Card("CARD-1234", 1234);
        Customer customer1 = new Customer("Jack", "CUST-001", account1, card1);

        Account account2 = new Account("ACC-002", 1000.0);

        assertTrue("Transfer should succeed", customer1.transfer(1500.0, account2));
        assertEquals("Source balance should be 3500", 3500.0, customer1.checkBalance());
        assertEquals("Target balance should be 2500", 2500.0, account2.getBalance());
    }

    private static void testTransferInsufficientFunds() {
        Account account1 = new Account("ACC-001", 5000.0);
        Card card1 = new Card("CARD-1234", 1234);
        Customer customer1 = new Customer("Jack", "CUST-001", account1, card1);

        Account account2 = new Account("ACC-002", 1000.0);

        assertFalse("Transfer should fail with insufficient funds", customer1.transfer(6000.0, account2));
        assertEquals("Source balance should remain 5000", 5000.0, customer1.checkBalance());
        assertEquals("Target balance should remain 1000", 1000.0, account2.getBalance());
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

    private static void assertFalse(String msg, boolean condition) {
        assertTrue(msg, !condition);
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

    private static void printResults() {
        System.out.println("\n--- Results ---");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        if (failed == 0) {
            System.out.println("✓ All tests passed!\n");
        }
    }
}

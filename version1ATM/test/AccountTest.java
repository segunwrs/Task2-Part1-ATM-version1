import model.*;

/**
 * Unit Test for Account class
 * Tests credit and debit operations
 */
public class AccountTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== AccountTest (Unit Test) ===\n");

        testCredit();
        testCreditNegativeAmount();
        testDebit();
        testDebitInsufficientFunds();
        testGetBalance();

        printResults();
    }

    private static void testCredit() {
        Account account = new Account("ACC-001", 1000.0);
        assertTrue("Credit should succeed", account.credit(500.0));
        assertEquals("Balance should be 1500", 1500.0, account.getBalance());
    }

    private static void testCreditNegativeAmount() {
        Account account = new Account("ACC-001", 1000.0);
        assertFalse("Credit with negative amount should fail", account.credit(-100.0));
        assertEquals("Balance should remain 1000", 1000.0, account.getBalance());
    }

    private static void testDebit() {
        Account account = new Account("ACC-001", 1000.0);
        assertTrue("Debit should succeed", account.debit(300.0));
        assertEquals("Balance should be 700", 700.0, account.getBalance());
    }

    private static void testDebitInsufficientFunds() {
        Account account = new Account("ACC-001", 1000.0);
        assertFalse("Debit should fail with insufficient funds", account.debit(1500.0));
        assertEquals("Balance should remain 1000", 1000.0, account.getBalance());
    }

    private static void testGetBalance() {
        Account account = new Account("ACC-001", 2500.0);
        assertEquals("Initial balance should be 2500", 2500.0, account.getBalance());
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

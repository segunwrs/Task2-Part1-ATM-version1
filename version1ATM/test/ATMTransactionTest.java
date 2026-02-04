import model.*;

/**
 * Integration Test for ATM Transactions
 * Tests end-to-end transaction flow through ATM
 */
public class ATMTransactionTest {

    private static int passed = 0;
    private static int failed = 0;
    private static Bank bank;
    private static ATM atm;
    private static Customer customer1;
    private static Customer customer2;

    public static void main(String[] args) {
        System.out.println("=== ATMTransactionTest (Integration Test) ===\n");

        testAuthenticateAndWithdraw();
        testAuthenticateAndDeposit();
        testFailedAuthentication();
        testWithdrawExceedsATMCash();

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

        atm = new ATM("ATM-001", "Downtown Branch", bank);
    }

    private static void testAuthenticateAndWithdraw() {
        setUp();

        // Authenticate
        Customer authenticated = atm.authenticate("CARD-1234", 1234);
        assertNotNull("Authentication should succeed", authenticated);
        assertEquals("Should authenticate as Jack", "Jack", authenticated.getName());

        // Withdraw
        double initialATMCash = atm.getCashAvailable();
        double initialBalance = authenticated.checkBalance();
        double withdrawAmount = 500.0;

        assertTrue("Withdraw from account should succeed", authenticated.withdraw(withdrawAmount));
        assertTrue("ATM should dispense cash", atm.dispenseCash(withdrawAmount));

        assertEquals("Customer balance should decrease", initialBalance - withdrawAmount,
                authenticated.checkBalance());
        assertEquals("ATM cash should decrease", initialATMCash - withdrawAmount,
                atm.getCashAvailable());
    }

    private static void testAuthenticateAndDeposit() {
        setUp();

        // Authenticate
        Customer authenticated = atm.authenticate("CARD-1234", 1234);
        assertNotNull("Authentication should succeed", authenticated);

        // Deposit
        double initialATMCash = atm.getCashAvailable();
        double initialBalance = authenticated.checkBalance();
        double depositAmount = 1000.0;

        assertTrue("Deposit to account should succeed", authenticated.deposit(depositAmount));
        atm.acceptDeposit(depositAmount);

        assertEquals("Customer balance should increase", initialBalance + depositAmount,
                authenticated.checkBalance());
        assertEquals("ATM cash should increase", initialATMCash + depositAmount,
                atm.getCashAvailable());
    }

    private static void testFailedAuthentication() {
        setUp();

        Customer authenticated = atm.authenticate("CARD-9999", 9999);
        assertNull("Authentication should fail with invalid credentials", authenticated);
    }

    private static void testWithdrawExceedsATMCash() {
        setUp();

        Customer authenticated = atm.authenticate("CARD-1234", 1234);
        assertNotNull("Authentication should succeed", authenticated);

        double atmCash = atm.getCashAvailable();
        double excessiveAmount = atmCash + 1000.0;

        // Even if customer has enough balance, ATM doesn't have enough cash
        assertFalse("ATM should not dispense more cash than available",
                atm.dispenseCash(excessiveAmount));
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

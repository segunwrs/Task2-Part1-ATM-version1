package gui;

import model.*;
import javax.swing.*;
import java.awt.*;

/**
 * ATM System GUI Application - Version 1 (Before Extension)
 * Provides customer login and banking operations interface
 */
public class ATMSystemApp extends JFrame {
    private Bank bank;
    private ATM atm;
    private Customer currentUser;

    // UI Components
    private JPanel mainPanel;
    private JLabel balanceLabel;

    // Styling
    private final Color BG_COLOR = new Color(44, 62, 80);
    private final Color FG_COLOR = new Color(236, 240, 241);
    private final Color BTN_COLOR = new Color(52, 73, 94);
    private final Color ACCENT_COLOR = new Color(52, 152, 219);
    private final Font TITLE_FONT = new Font("Helvetica", Font.BOLD, 24);
    private final Font BTN_FONT = new Font("Helvetica", Font.PLAIN, 12);

    public ATMSystemApp() {
        setupData();
        setupUI();
    }

    /**
     * Setup initial test data
     */
    private void setupData() {
        bank = new Bank();

        // Customer 1: Jack
        Account acc1 = new Account("ACC-001", 5000.0);
        Card card1 = new Card("CARD-1234", 1234);
        Customer customer1 = new Customer("Jack", "CUST-001", acc1, card1);
        bank.addCustomer(customer1);

        // Customer 2: John (for transfer testing)
        Account acc2 = new Account("ACC-002", 1000.0);
        Card card2 = new Card("CARD-5678", 5678);
        Customer customer2 = new Customer("John", "CUST-002", acc2, card2);
        bank.addCustomer(customer2);

        atm = new ATM("ATM-001", "Downtown Branch", bank);
    }

    /**
     * Setup main UI
     */
    private void setupUI() {
        setTitle("ATM System - Version 1");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel);

        showMainMenu();
    }

    /**
     * Clear the main panel
     */
    private void clearPanel() {
        mainPanel.removeAll();
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Show main menu screen
     */
    private void showMainMenu() {
        clearPanel();

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel titleLabel = new JLabel("Welcome to ATM System");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(FG_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(Box.createVerticalStrut(100));
        centerPanel.add(titleLabel);
        centerPanel.add(Box.createVerticalStrut(50));

        // Customer Login Button
        JButton customerBtn = createButton("Customer Login", ACCENT_COLOR);
        customerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        customerBtn.addActionListener(e -> showCustomerLogin());
        centerPanel.add(customerBtn);
        centerPanel.add(Box.createVerticalStrut(20));

        // Exit Button
        JButton exitBtn = createButton("Exit", new Color(192, 57, 43));
        exitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitBtn.addActionListener(e -> System.exit(0));
        centerPanel.add(exitBtn);

        // Footer
        centerPanel.add(Box.createVerticalStrut(100));
        JLabel footerLabel = new JLabel("Insert Card to Begin");
        footerLabel.setFont(new Font("Helvetica", Font.ITALIC, 10));
        footerLabel.setForeground(new Color(149, 165, 166));
        footerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(footerLabel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Show customer login screen
     */
    private void showCustomerLogin() {
        clearPanel();

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel titleLabel = new JLabel("Customer Login");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(FG_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(Box.createVerticalStrut(80));
        centerPanel.add(titleLabel);
        centerPanel.add(Box.createVerticalStrut(40));

        // Card Number
        JLabel cardLabel = new JLabel("Card Number (Default: CARD-1234):");
        cardLabel.setForeground(FG_COLOR);
        cardLabel.setFont(BTN_FONT);
        cardLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(cardLabel);

        JTextField cardField = new JTextField("CARD-1234", 20);
        cardField.setMaximumSize(new Dimension(300, 30));
        cardField.setFont(BTN_FONT);
        centerPanel.add(cardField);
        centerPanel.add(Box.createVerticalStrut(20));

        // PIN
        JLabel pinLabel = new JLabel("PIN (Default: 1234):");
        pinLabel.setForeground(FG_COLOR);
        pinLabel.setFont(BTN_FONT);
        pinLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(pinLabel);

        JPasswordField pinField = new JPasswordField("1234", 20);
        pinField.setMaximumSize(new Dimension(300, 30));
        pinField.setFont(BTN_FONT);
        centerPanel.add(pinField);
        centerPanel.add(Box.createVerticalStrut(30));

        // Login Button
        JButton loginBtn = createButton("Login", ACCENT_COLOR);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.addActionListener(e -> {
            String cardNumber = cardField.getText();
            try {
                int pin = Integer.parseInt(new String(pinField.getPassword()));
                Customer customer = atm.authenticate(cardNumber, pin);
                if (customer != null) {
                    currentUser = customer;
                    showCustomerDashboard();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Credentials", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "PIN must be numeric", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        centerPanel.add(loginBtn);
        centerPanel.add(Box.createVerticalStrut(15));

        // Back Button
        JButton backBtn = createButton("Back", new Color(127, 140, 141));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> showMainMenu());
        centerPanel.add(backBtn);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Show customer dashboard
     */
    private void showCustomerDashboard() {
        clearPanel();

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName());
        welcomeLabel.setFont(TITLE_FONT);
        welcomeLabel.setForeground(FG_COLOR);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(Box.createVerticalStrut(50));
        centerPanel.add(welcomeLabel);
        centerPanel.add(Box.createVerticalStrut(10));

        // Account info
        JLabel accountLabel = new JLabel("Account: " + currentUser.getAccount().getAccountNo());
        accountLabel.setFont(new Font("Helvetica", Font.PLAIN, 14));
        accountLabel.setForeground(new Color(189, 195, 199));
        accountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(accountLabel);
        centerPanel.add(Box.createVerticalStrut(20));

        // Balance
        balanceLabel = new JLabel(String.format("Balance: $%.2f", currentUser.checkBalance()));
        balanceLabel.setFont(new Font("Helvetica", Font.BOLD, 18));
        balanceLabel.setForeground(new Color(46, 204, 113));
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(balanceLabel);
        centerPanel.add(Box.createVerticalStrut(40));

        // Operation buttons in grid
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setMaximumSize(new Dimension(400, 150));

        JButton withdrawBtn = createButton("Withdraw", BTN_COLOR);
        withdrawBtn.addActionListener(e -> handleWithdraw());
        buttonPanel.add(withdrawBtn);

        JButton depositBtn = createButton("Deposit", BTN_COLOR);
        depositBtn.addActionListener(e -> handleDeposit());
        buttonPanel.add(depositBtn);

        JButton transferBtn = createButton("Transfer", BTN_COLOR);
        transferBtn.addActionListener(e -> handleTransfer());
        buttonPanel.add(transferBtn);

        JButton balanceBtn = createButton("Check Balance", BTN_COLOR);
        balanceBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    String.format("Current Balance: $%.2f", currentUser.checkBalance()),
                    "Balance", JOptionPane.INFORMATION_MESSAGE);
        });
        buttonPanel.add(balanceBtn);

        centerPanel.add(buttonPanel);
        centerPanel.add(Box.createVerticalStrut(40));

        // Logout Button
        JButton logoutBtn = createButton("Logout", new Color(192, 57, 43));
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            showMainMenu();
        });
        centerPanel.add(logoutBtn);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Handle withdraw operation
     */
    private void handleWithdraw() {
        String input = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
        if (input != null && !input.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount > atm.getCashAvailable()) {
                    JOptionPane.showMessageDialog(this, "ATM has insufficient cash.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (currentUser.withdraw(amount)) {
                    atm.dispenseCash(amount);
                    updateBalanceLabel();
                    JOptionPane.showMessageDialog(this, "Please take your cash.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient funds.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Handle deposit operation
     */
    private void handleDeposit() {
        String input = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
        if (input != null && !input.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (currentUser.deposit(amount)) {
                    atm.acceptDeposit(amount);
                    updateBalanceLabel();
                    JOptionPane.showMessageDialog(this, "Deposit successful.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Handle transfer operation
     */
    private void handleTransfer() {
        String targetAccountNo = JOptionPane.showInputDialog(this, "Enter target Account No (Try: ACC-002):");
        if (targetAccountNo != null && !targetAccountNo.trim().isEmpty()) {
            Account targetAccount = null;
            for (Customer c : bank.getCustomers()) {
                if (c.getAccount().getAccountNo().equals(targetAccountNo)) {
                    targetAccount = c.getAccount();
                    break;
                }
            }

            if (targetAccount != null) {
                String input = JOptionPane.showInputDialog(this,
                        "Enter amount to transfer to " + targetAccountNo + ":");
                if (input != null && !input.trim().isEmpty()) {
                    try {
                        double amount = Double.parseDouble(input);
                        if (currentUser.transfer(amount, targetAccount)) {
                            updateBalanceLabel();
                            JOptionPane.showMessageDialog(this, "Transfer complete.", "Success",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(this, "Insufficient funds.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Target account not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Update balance label
     */
    private void updateBalanceLabel() {
        if (balanceLabel != null) {
            balanceLabel.setText(String.format("Balance: $%.2f", currentUser.checkBalance()));
        }
    }

    /**
     * Create styled button
     */
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BTN_FONT);
        button.setBackground(bgColor);
        button.setForeground(FG_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(200, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ATMSystemApp app = new ATMSystemApp();
            app.setVisible(true);
        });
    }
}

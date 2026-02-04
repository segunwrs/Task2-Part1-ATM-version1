# ATM System - Version 1 (Before Extension)

## Overview
This is Version 1 of the ATM System, implementing basic customer banking operations without technician maintenance features.

## Features
- Customer authentication using card number and PIN
- Check account balance
- Withdraw cash
- Deposit funds
- Transfer funds between accounts

## Project Structure
```
version1ATM/
├── src/
│   ├── model/
│   │   ├── Account.java       - Bank account with credit/debit operations
│   │   ├── Card.java          - ATM card with PIN
│   │   ├── Customer.java      - Customer with banking operations
│   │   ├── Bank.java          - Bank with customer management
│   │   └── ATM.java           - ATM machine with authentication
│   ├── gui/
│   │   └── ATMSystemApp.java  - Swing GUI application
│   └── Main.java              - Application entry point
├── test/
│   ├── AccountTest.java              - Unit test for Account
│   ├── CustomerTest.java             - Unit test for Customer
│   ├── ATMTransactionTest.java       - Integration test for transactions
│   └── BankAuthenticationTest.java   - Integration test for authentication
└── README.md
```

## Class Diagram Alignment
This implementation follows the provided class diagram:
- **Account**: accountNo, balance, getBalance(), credit(), debit()
- **Card**: cardNumber, pin
- **Customer**: name, customerId, checkBalance(), deposit(), withdraw(), transfer()
- **Bank**: validateCustomer(), processTransaction()
- **ATM**: location, ATMId, authenticate(), makeTransaction()

## Default Test Data

### Customers
1. **Jack**
   - Customer ID: CUST-001
   - Card Number: CARD-1234
   - PIN: 1234
   - Account: ACC-001
   - Initial Balance: $5000.00

2. **John**
   - Customer ID: CUST-002
   - Card Number: CARD-5678
   - PIN: 5678
   - Account: ACC-002
   - Initial Balance: $1000.00

### ATM
- ATM ID: ATM-001
- Location: Downtown Branch
- Initial Cash: $10,000.00
- Status: Active

## How to Compile and Run

### Compile
```bash
# Navigate to the version1ATM directory
cd version1ATM

# Compile all source files
javac -d bin src/model/*.java src/gui/*.java src/Main.java
```

### Run Application
```bash
# Run the GUI application
java -cp bin Main
```

### Run Tests
```bash
# Compile tests (requires JUnit 4.13.2)
javac -cp "bin;junit-4.13.2.jar;hamcrest-core-1.3.jar" -d bin test/*.java

# Run individual tests
java -cp "bin;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore AccountTest
java -cp "bin;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore CustomerTest
java -cp "bin;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore ATMTransactionTest
java -cp "bin;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore BankAuthenticationTest
```

## Usage Instructions

1. **Launch Application**: Run the Main class
2. **Customer Login**: 
   - Click "Customer Login"
   - Enter card number (default: CARD-1234)
   - Enter PIN (default: 1234)
   - Click "Login"
3. **Perform Operations**:
   - **Withdraw**: Enter amount to withdraw
   - **Deposit**: Enter amount to deposit
   - **Transfer**: Enter target account number (try ACC-002) and amount
   - **Check Balance**: View current balance
4. **Logout**: Click "Logout" to return to main menu

## Testing

### Unit Tests (2)
1. **AccountTest**: Tests Account class credit/debit operations
2. **CustomerTest**: Tests Customer class banking operations

### Integration Tests (2)
1. **ATMTransactionTest**: Tests end-to-end transaction flows through ATM
2. **BankAuthenticationTest**: Tests bank authentication and multi-customer scenarios

All tests use JUnit 4 framework.

## Notes
- No database required - all data is in-memory
- GUI built with Java Swing
- Follows MVC pattern (Model-View-Controller)
- Aligned with provided class diagram specifications

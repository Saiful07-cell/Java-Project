/**
 * CurrentAccount class - Represents a Current Account
 * Extends Account class and provides current account specific functionality
 * Current accounts do not earn interest
 */
public class CurrentAccount extends Account {

    /**
     * Constructor for CurrentAccount
     * Calls parent Account constructor with account number and holder name
     * 
     * @param accNo - Account number for the current account
     * @param name - Name of the account holder
     */
    public CurrentAccount(String accNo, String name) {
        super(accNo, name);
    }

    /**
     * calculateInterest method - Current accounts do not earn interest
     * This method is overridden but does nothing for current accounts
     * Overrides abstract method from Account class
     */
    @Override
    public void calculateInterest() {
        // No interest for current account - method is empty by design
        System.out.println("Current accounts do not earn interest.");
    }

    /**
     * displayTransactionHistory method - Displays all transactions for this account
     * Overrides abstract method from Account class
     */
    @Override
    public void displayTransactionHistory() {
        // Display transaction history for current account
        showTransactions();
    }

    /**
     * getAccountType method - Returns the account type
     * Overrides abstract method from Account class
     * 
     * @return String - "Current" to indicate this is a Current Account
     */
    @Override
    public String getAccountType() {
        return "Current";
    }

}

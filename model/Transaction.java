import java.time.LocalDateTime;

/**
 * Transaction class - Represents a single banking transaction
 * Stores transaction type (Deposit, Withdraw, Interest), amount, and timestamp
 */
public class Transaction {
    // Type of transaction: "Deposit", "Withdraw", or "Interest"
    private String type;
    // Amount involved in the transaction
    private double amount;
    // Timestamp when the transaction occurred
    private LocalDateTime date;

    /**
     * Constructor - Creates a new transaction with type and amount
     * Automatically records the current date and time
     * 
     * @param type - Type of transaction (e.g., "Deposit", "Withdraw", "Interest")
     * @param amount - Amount of money involved in the transaction
     */
    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        // Capture current date and time when transaction is created
        this.date = LocalDateTime.now();
    }

    /**
     * showTransaction method - Displays the transaction details
     * Shows transaction type, amount, and date/time in a formatted way
     */
    public void showTransaction() {
        // Display transaction information in format: TYPE : AMOUNT | DATE_TIME
        System.out.println(type + " : " + amount + " | " + date);
    }
}

import java.util.ArrayList;

public abstract class Account {
    protected String accountNumber;
    protected String holderName;
    protected double balance;
    protected ArrayList<Transaction> transactions;

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
        transactions = new ArrayList<>();
    }
    

    public String getAccountNumber() {
        return accountNumber;
    }
    public void showAccountDetails() {
    System.out.println("\n----- Account Details -----");
    System.out.println("Account Number : " + accountNumber);
    System.out.println("Account Holder : " + holderName);

    if (this instanceof SavingsAccount)
        System.out.println("Account Type   : Savings Account");
    else
        System.out.println("Account Type   : Current Account");

    System.out.println("Balance        : " + balance);
    System.out.println("Total Transactions : " + transactions.size());
}


    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount));
    }

    public void showTransactions() {
    if (transactions.isEmpty()) {
        System.out.println("No transactions found!");
        return;
    }

    System.out.println("\n----- Transaction History -----");
    for (Transaction t : transactions) {
        t.showTransaction();
    }
}


    public abstract void calculateInterest();

    public String getAccNo() {
        return accountNumber;
    }

    public String getName() {
        return holderName;
    }

    public double getAllBalance() {
        return balance;
    }

    public abstract String getAccountType();


    protected abstract void displayTransactionHistory();
    
}

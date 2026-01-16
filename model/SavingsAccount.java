public class SavingsAccount extends Account {

    public SavingsAccount(String accNo, String name) {
        super(accNo, name);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.10;
        balance += interest;
        transactions.add(new Transaction("Interest", interest));
    }
    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public void displayTransactionHistory() {
        System.out.println("Transaction History for " + getName() + " (" + getAccNo() + "):");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

}

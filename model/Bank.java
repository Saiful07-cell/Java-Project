import java.util.ArrayList;
import java.util.List;

public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }

    //Iterable<Account> getAccounts() {
     //   throw new UnsupportedOperationException("Not supported yet.");
    //}
    public List<Account> getAccounts() {
    return accounts;
}
 public List<Account> getAccountsName() {
    return accounts;
}
}

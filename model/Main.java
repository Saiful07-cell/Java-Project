
import java.util.Scanner;

/**
 * Main class - Entry point for the Online Banking System
 * This class handles the main menu and all user interactions
 * It provides features for account creation, deposits, withdrawals, and admin access
 */
public class Main {
    // Static variable to store the administrator password (default is "admin")
    private static String adminPassword = "admin"; // Default administrator password

    /**
     * Main method - Starts the banking system and displays the main menu
     * Creates a Bank object to manage all accounts
     * Uses Scanner to read user input from console
     */
    public static void main(String[] args) {

        // Initialize the Bank to store and manage all accounts
        Bank bank = new Bank();
        
        // Scanner object to read user input from console
        Scanner sc = new Scanner(System.in);

        // Infinite loop to keep the menu running until user exits
        while (true) {
            // Display the main menu with all available options
            System.out.println("\n===== Online Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Add Interest");
            System.out.println("8. Administrator");
            System.out.println("9. Exit");

            // Read the user's choice from console input
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            // Process the user's choice using switch statement
            switch (choice) {
                // Case 1: Create a new account
                case 1:
                    // Generate account number automatically and get other details
                    String accNo = AccountNumberGenerator.generate();
                    System.out.println("Generated Account Number: " + accNo);
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Type (1-Savings, 2-Current): ");
                    int type = sc.nextInt();
                    System.out.print("Initial Deposit: ");
                    double initialDeposit = sc.nextDouble();

                     // Validate minimum opening balance based on account type
                     try {
                         if (type == 1 && initialDeposit < 500) {
                             throw new MinimumOpeningBalanceException("Minimum opening balance for Savings Account is 500");
                         } else if (type == 2 && initialDeposit < 1000) {
                             throw new MinimumOpeningBalanceException("Minimum opening balance for Current Account is 1000");
                         }
                     } catch (MinimumOpeningBalanceException e) {
                         System.out.println(e.getMessage());
                         break;
                     }

                    // Create account based on type (1 for Savings, 2 for Current)
                    Account newAccount;
                    if (type == 1)
                        newAccount = new SavingsAccount(accNo, name);
                    else
                        newAccount = new CurrentAccount(accNo, name);
                    
                    // Add the initial deposit to the account
                    newAccount.deposit(initialDeposit);
                    
                    // Add the account to the bank
                    bank.addAccount(newAccount);

                    System.out.println("Account Created Successfully!");
                    break;

                // Case 2: View account details for a specific account
                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    // Find account in bank by account number
                    Account acc = bank.findAccount(accNo);

                    // Display account details if found, otherwise show error message
                    if (acc != null) {
                        acc.showAccountDetails();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                // Case 3: Deposit money into an account
                case 3:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    // Find the account in the bank
                    acc = bank.findAccount(accNo);
                    // Deposit the amount if account exists
                    if (acc != null) {
                        System.out.print("Amount: ");
                        acc.deposit(sc.nextDouble());
                        System.out.println("Deposit Successful!");
                    }
                    break;

                // Case 4: Withdraw money from an account
                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    // Find the account in the bank
                    acc = bank.findAccount(accNo);
                    // Withdraw the amount if account exists
                    if (acc != null) {
                        System.out.print("Amount: ");
                        try {
                            acc.withdraw(sc.nextDouble());
                            System.out.println("Withdraw Successful!");
                        } catch (Exception e) {
                            // Catch InsufficientBalanceException if withdrawal fails
                            System.out.println(e.getMessage());
                        }
                    }
                    break;

                // Case 5: Check the balance of an account
                case 5:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    // Find the account in the bank
                    acc = bank.findAccount(accNo);
                    // Display balance if account exists
                    if (acc != null) {
                        System.out.println("Balance: " + acc.getBalance());
                    }
                    break;

                // Case 6: View transaction history of an account
                case 6:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    // Find the account in the bank
                    acc = bank.findAccount(accNo);

                    // Display transactions if account exists
                    if (acc != null) {
                        acc.displayTransactionHistory();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                // Case 7: Add interest to an account
                case 7:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    // Find the account in the bank
                    acc = bank.findAccount(accNo);
                    // Calculate and add interest if account exists
                    if (acc != null) {
                        acc.calculateInterest();
                        System.out.println("Interest Added!");
                    }
                    break;

                // Case 8: Access Administrator Panel (requires password)
                case 8:
                    // Call method to handle admin access with password verification
                    handleAdminAccess(bank, sc);
                    break;

                // Case 9: Exit the banking system
                case 9:
                    System.out.println("Exiting... Thank you for using the Online Banking System!");
                    sc.close();
                    System.exit(0);
                    break;

                // Default case: Handle invalid menu choice
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
 

    /**
     * handleAdminAccess method - Verifies administrator password with retry mechanism
     * Allows maximum of 3 attempts to enter the correct password
     * If password is correct, opens the admin menu
     * If all attempts fail, denies access
     * 
     * @param bank - Bank object containing all accounts
     * @param sc - Scanner object for user input
     */
    private static void handleAdminAccess(Bank bank, Scanner sc) {
        // Maximum number of password attempts allowed
        int maxAttempts = 3;
        int attempts = 0;

        // Loop to allow multiple password attempts
        while (attempts < maxAttempts) {
            System.out.print("Enter Administrator Password: ");
            String enteredPassword = sc.next();

            // Check if entered password matches the admin password
            if (enteredPassword.equals(adminPassword)) {
                // Password is correct, open admin menu
                adminMenu(bank, sc);
                return;
            } else {
                // Increment attempt counter
                attempts++;
                // Show remaining attempts if not exceeded
                if (attempts < maxAttempts) {
                    System.out.println("Invalid Password! Please try again. (" + (maxAttempts - attempts) + " attempts remaining)");
                } else {
                    // All attempts exhausted, deny access
                    System.out.println("Maximum attempts exceeded! Access Denied.");
                }
            }
        }
    } 

    /**
     * adminMenu method - Displays the administrator panel with menu options
     * Allows admin to view all accounts, view all users, and change admin password
     * Admin can access this menu only after entering correct password
     * 
     * @param bank - Bank object containing all accounts
     * @param sc - Scanner object for user input
     */
    private static void adminMenu(Bank bank, Scanner sc) {
        // Loop to keep admin menu open until user chooses to go back
        while (true) {
            // Display admin menu options
            System.out.println("\n----- Admin Panel -----");
            System.out.println("1. View All Accounts");
            System.out.println("2. View All Users");
            System.out.println("3. Change Administrator Password");
            System.out.println("0. Back");
            
            // Read admin's choice
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            
            // Process admin's choice
            switch (choice) {
                // Option 1: Display all accounts in the bank
                case 1 -> {
                    System.out.println("----- ALL ACCOUNTS -----");
                    // Iterate through all accounts and display their account numbers
                    for (Account account : bank.getAccounts()) {
                        System.out.println("Account Number: " + account.getAccountNumber());
                    }
                    // Show message if no accounts exist
                    if (bank.getAccounts().isEmpty()) {
                        System.out.println("No accounts found.");
                    }
                }
                
                // Option 2: Display all users (account holders) in the bank
                case 2 -> {
                    System.out.println("----- ALL USERS -----");
                    // Iterate through all accounts and display account holder names
                    for (Account account : bank.getAccountsName()) {
                        System.out.println("Name: " + account.getName());
                    }
                    // Show message if no users exist
                    if (bank.getAccountsName().isEmpty()) {
                        System.out.println("No users found.");
                    }
                }
                
                // Option 3: Change the administrator password
                case 3 -> {
                    changeAdminPassword(sc);
                }
                
                // Option 0: Return to main menu
                case 0 -> {
                    return;
                }
                
                // Default: Invalid choice
                default -> System.out.println("Invalid choice");
            }
        }
    }

    /**
     * changeAdminPassword method - Allows admin to change the administrator password
     * Requires current password verification before allowing new password entry
     * New password must be confirmed (entered twice and must match)
     * 
     * @param sc - Scanner object for user input
     */
    private static void changeAdminPassword(Scanner sc) {
        // Prompt for current (existing) admin password
        System.out.print("Enter Current Administrator Password: ");
        String currentPassword = sc.next();

        // Verify that the entered current password is correct
        if (!currentPassword.equals(adminPassword)) {
            System.out.println("Current password is incorrect! Cannot change password.");
            return;
        }

        // Prompt for new admin password
        System.out.print("Enter New Administrator Password: ");
        String newPassword = sc.next();

        // Prompt to confirm the new password (user must enter it again)
        System.out.print("Confirm New Administrator Password: ");
        String confirmPassword = sc.next();

        // Verify that both new password entries match
        if (newPassword.equals(confirmPassword)) {
            // Update the admin password with the new password
            adminPassword = newPassword;
            System.out.println("Administrator Password Changed Successfully!");
        } else {
            // Show error if passwords don't match
            System.out.println("Passwords do not match! Password change failed.");
        }
    }
            }
    


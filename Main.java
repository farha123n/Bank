import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        Bank bank;
        try {
            List<Account> accounts = FileStorage.loadAccounts("account.txt");

            List<Transaction> transactions=TransactionStorage.loadTransactions("transaction.txt");
            bank = new Bank(accounts);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Open account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List accounts");
            System.out.println("5,Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();

                    bank.openAccount(name);

                    System.out.println("Account opened successfully!");
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    int depositAccount = scanner.nextInt();

                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    try {
                        bank.deposit(depositAccount, depositAmount);
                    }catch (RuntimeException e){
                        System.out.println("no account number found");

                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    int withdrawAccount = scanner.nextInt();

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                   try {
                       bank.withDraw(withdrawAccount, withdrawAmount);
                   }catch (RuntimeException e){
                       System.out.println(e);
                   }
                    break;

                case 4:
                    List<Account> accounts1 = bank.listsAccount();

                    if (accounts1.isEmpty()) {
                        System.out.println("No accounts found.");
                    } else {
                        accounts1.forEach(System.out::println);
                    }
                    break;
                case 5:


                    bank.printStatement();
                    break;

                case 6:
                    try {
                        FileStorage.saveAccount(bank.getAcccount(), "account.txt");
                        for (Account account : bank.getAcccount()) {
                            TransactionStorage.saveTransactions(
                                    account.transactions,
                                    "transaction.txt"
                            );
                        }                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Thank you for using our bank!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Open account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List accounts");
            System.out.println("5. Exit");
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

                    bank.deposit(depositAccount, depositAmount);
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    int withdrawAccount = scanner.nextInt();

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    bank.withDraw(withdrawAccount, withdrawAmount);
                    break;

                case 4:
                    List<Account> accounts = bank.listsAccount();

                    if (accounts.isEmpty()) {
                        System.out.println("No accounts found.");
                    } else {
                        accounts.forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using our bank!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

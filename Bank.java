import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public Bank(List<Account> accounts) {
            this.accounts=accounts;
    }

    public void openAccount(String name){
        Account account = new Account();
        account.setHolderName(name);
         account.setAccountNumber((int)(Math.random() * 10) + 1000);
         account.setBalance(0);
        System.out.println(account.getAccountNumber());
        accounts.add(account);
    }
    public void findAccount(long accountNumber){
           Account account=this.accounts.stream().filter(account1 ->account1.accountNumber==accountNumber )
                   .findFirst()
                .orElse(null);
    }
    public List<Account> listsAccount(){
        System.out.println(this.accounts);
        return this.accounts;
    }
    public void deposit(long accountNumber,double balance){
        Account account=this.accounts.stream().filter(account1 ->account1.accountNumber==accountNumber )
                .findFirst()
                .orElse(null);
        account.deposit(balance);
    }
    public void withDraw(long accountNumber,double balance){
         Account account=this.accounts.stream().filter(account1 ->account1.accountNumber==accountNumber )
                .findFirst()
                .orElse(null);
         account.withdraw(balance);
    }

    public List<Transaction> printStatement()
            throws FileNotFoundException {




        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader bufferedReader =
                     new BufferedReader(new FileReader("transaction.txt"))) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {

                String[] data = line.split(",");





                    TransactionType type =
                            TransactionType.valueOf(data[0]);

                    double amount = Double.parseDouble(data[1]);

                    LocalDateTime timestamp =
                            LocalDateTime.parse(data[2]);

                    Transaction transaction = new Transaction(
                             type, amount,timestamp
                    );
                System.out.println(transaction.toString());
                    transactions.add(transaction);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return transactions;
    }

    public List<Account> getAcccount(){
        return accounts;
    }
}

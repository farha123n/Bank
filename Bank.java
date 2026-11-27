import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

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
}

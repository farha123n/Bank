import java.util.ArrayList;
import java.util.List;

public class Account {
    long accountNumber;
    String holderName;
    double balance=0;
    List<Transaction> transactions=new ArrayList<>();
    public long getAccountNumber() {
        return accountNumber;
    }




    public String getHolderName() {
        return holderName;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public void setBalance(double balance) {
        this.balance = this.balance+balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }


        this.balance += amount;
        Transaction transaction=new Transaction(TransactionType.DEPOSIT,amount);
        transactions.add(transaction);
        System.out.println("deposited successfully");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount > this.balance) {
            System.out.println("Insufficient balance");
        }
        else {
            this.balance -= amount;
            Transaction transaction=new Transaction(TransactionType.WITHDRAWAL,amount);
            System.out.println("withdrawal successful");
        }
    }
    public void printStream(){
        transactions.stream().forEach(transaction -> System.out.println(transaction.toString()));
    }

    public Account(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public Account() {
    }
    public void printStatement() {
        if (transactions == null || transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n----- ACCOUNT STATEMENT -----");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                ", Holder: " + holderName +
                ", Balance: " + balance;
    }
}

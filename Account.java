public class Account {
    long accountNumber;
    String holderName;
    double balance=0;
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
        }
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                ", Holder: " + holderName +
                ", Balance: " + balance;
    }
}

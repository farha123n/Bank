package com.example.bank.bank.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNumber;

    private String holderName;

    private double balance = 0;

    // One account has many transactions. Saving the account also saves its new transactions.
    // @JsonIgnore keeps GET /accounts small; transactions have their own endpoint.
    @JsonIgnore
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("timestamp ASC")
    private List<Transaction> transactions = new ArrayList<>();

    // JPA needs a no-argument constructor
    public Account() {
    }

    public Account(String holderName) {
        this.holderName = holderName;
    }

    // ---------- business logic (from Weeks 1-2) ----------

    public void deposit(double amount) {
        credit(amount, TransactionType.DEPOSIT);
    }

    public void withdraw(double amount) {
        debit(amount, TransactionType.WITHDRAWAL);
    }

    public void transferOut(double amount) {
        debit(amount, TransactionType.TRANSFER_OUT);
    }

    public void transferIn(double amount) {
        credit(amount, TransactionType.TRANSFER_IN);
    }

    private void credit(double amount, TransactionType type) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.balance += amount;
        transactions.add(new Transaction(this, type, amount));
    }

    private void debit(double amount, TransactionType type) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        this.balance -= amount;
        transactions.add(new Transaction(this, type, amount));
    }

    // ---------- getters / setters ----------

    public Long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    // No setBalance(): balance should only change through deposit/withdraw/transfer,
    // so every change leaves a transaction behind.
    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                ", Holder: " + holderName +
                ", Balance: " + balance;
    }

    public void setBalance(double v) {
        this.balance=v;
    }
}

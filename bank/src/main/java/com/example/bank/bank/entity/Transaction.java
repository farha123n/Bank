package com.example.bank.bank.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions") // "transaction" is a reserved word in many databases
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // stores "DEPOSIT" instead of 0, 1, 2...
    private TransactionType transactionType;

    private double amount;

    private LocalDateTime timestamp;

    // Many transactions belong to one account. @JsonIgnore stops an endless
    // account -> transactions -> account -> ... loop when turning it into JSON.
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_number")
    private Account account;

    // JPA needs a no-argument constructor
    protected Transaction() {
    }

    public Transaction(Account account, TransactionType type, double amount) {
        this.account = account;
        this.transactionType = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public TransactionType getType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Account getAccount() {
        return account;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "type=" + transactionType +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                '}';
    }
}

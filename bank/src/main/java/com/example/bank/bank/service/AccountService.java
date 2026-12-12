package com.example.bank.bank.service;

import com.example.bank.bank.entity.Account;
import com.example.bank.bank.entity.Transaction;
import com.example.bank.bank.exp.AccountNotFoundException;
import com.example.bank.bank.exp.InsufficientFundsException;
import com.example.bank.bank.repository.AccountRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    AccountRepository accountRepository;
    @Transactional
    public Account createAccount(String holderName, double initialDeposit) {
        if (holderName == null || holderName.isBlank()) {
            throw new InsufficientFundsException("give a positive value");
        }
        if (initialDeposit < 0) {
            throw new InsufficientFundsException("give a positive value");
        }
        Account account = new Account(holderName);
        if (initialDeposit > 0) {
            account.deposit(initialDeposit); // records a DEPOSIT transaction too
        }
        return accountRepository.save(account);
    }
    @Transactional(readOnly = true)
    public List<Transaction> getTransactions(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        return List.copyOf(account.getTransactions());
    }
    public Account deposit(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->new AccountNotFoundException("Account not found"));

        if (amount <= 0) {
            throw new InsufficientFundsException("give a positive value");
        }

        account.deposit(amount);

        return accountRepository.save(account);
    }

    @Transactional()
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    public Account withdraw(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->new AccountNotFoundException("Account not found"));

        if (amount <= 0) {
            throw new InsufficientFundsException("give a positive value");
        }

        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("give a valid value");
        }

        account.withdraw(amount);

        return accountRepository.save(account);
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new RuntimeException(String.valueOf(HttpStatus.NOT_FOUND)))
;    }
    public Double getAccountBalance(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with ID: " + id
                        )
                );

        return account.getBalance();
    }
}

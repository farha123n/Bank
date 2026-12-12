package com.example.bank.bank.controller;

import com.example.bank.bank.entity.Account;
import com.example.bank.bank.entity.Transaction;
import com.example.bank.bank.entity.TransactionRequest;
import com.example.bank.bank.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {

        String holderName = account.getHolderName();
        double balance = account.getBalance();

        Account newAccount = accountService.createAccount(holderName, balance);

        return ResponseEntity.status(HttpStatus.CREATED).body(newAccount);
    }


    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAccounts() {

        List<Account> accounts = accountService.getAllAccounts();

        return ResponseEntity.ok(accounts);
    }
    @GetMapping("/accounts/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id) {

        Account account = accountService.getAccountById(id);

        return ResponseEntity.ok(account);
    }

    @GetMapping("/accounts/{id}/transactions")
    public ResponseEntity<List<Transaction>> getAccountByTransaction(@PathVariable long id){
        List<Transaction> transaction =accountService.getTransactions(id);
        return ResponseEntity.ok(transaction);
    }
    @PostMapping("/accounts/{id}/deposit")
    public ResponseEntity<?> deposit(
            @PathVariable Long id,
          @Valid @RequestBody TransactionRequest transactionRequest) {

        try {
            Account account = accountService.deposit(
                    id, transactionRequest.getAmount());

            return ResponseEntity.ok(account);

        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body(e.getReason());

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/accounts/{id}/withdraw")
    public ResponseEntity<?> withdraw(
            @PathVariable Long id,
            @RequestBody TransactionRequest transactionRequest) {

        try {
            Account account = accountService.withdraw(
                    id, transactionRequest.getAmount());

            return ResponseEntity.ok(account);

        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body(e.getReason());

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/{id}/balance")
    public ResponseEntity<Double> getAccountBalance(
            @PathVariable Long id) {

        Double balance = accountService.getAccountBalance(id);

        return ResponseEntity.ok(balance);
    }

}

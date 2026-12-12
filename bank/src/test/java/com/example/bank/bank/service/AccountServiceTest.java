package com.example.bank.bank.service;

import com.example.bank.bank.entity.Account;
import com.example.bank.bank.exp.AccountNotFoundException;
import com.example.bank.bank.exp.InsufficientFundsException;
import com.example.bank.bank.repository.AccountRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account();
        account.setBalance(1000.0);
    }

    // TEST 1: Successful deposit
    @Test
    void shouldDepositSuccessfully() {

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(account))
                .thenReturn(account);

        Account result = accountService.deposit(1L, 500.0);

        assertEquals(1500.0, result.getBalance(), 0.001);

        verify(accountRepository).findById(1L);
        verify(accountRepository).save(account);
    }

    // TEST 2: Successful withdrawal
    @Test
    void shouldWithdrawSuccessfully() {

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(account))
                .thenReturn(account);

        Account result = accountService.withdraw(1L, 300.0);

        assertEquals(700.0, result.getBalance(), 0.001);

        verify(accountRepository).findById(1L);
        verify(accountRepository).save(account);
    }

    // TEST 3: Withdrawal with insufficient funds
    @Test
    void shouldThrowExceptionWhenInsufficientBalance() {

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        assertThrows(
                InsufficientFundsException.class,
                () -> accountService.withdraw(1L, 2000.0)
        );

        verify(accountRepository).findById(1L);

        // Account should not be saved
        verify(accountRepository, never()).save(any(Account.class));
    }

    // TEST 4: Deposit to missing account
    @Test
    void shouldThrowExceptionWhenAccountNotFound() {

        when(accountRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                AccountNotFoundException.class,
                () -> accountService.deposit(999L, 500.0)
        );

        verify(accountRepository).findById(999L);

        // No account should be saved
        verify(accountRepository, never()).save(any(Account.class));
    }
}

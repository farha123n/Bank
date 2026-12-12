package com.example.bank.bank.exp;

public class InsufficientFundsException  extends RuntimeException{
    public InsufficientFundsException(String message){
        super(message);
    }
}

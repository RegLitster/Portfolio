package com.pluralsight.finance;

import com.pluralsight.Valuable;

public class BankAccount implements Valuable {
    private String name;
    private int accountNumber;
    private double balance;

    public BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){

    }

    void withdraw(double amount){

    }

    @Override
    public double getValue() { //TODO also need to add something here
        return 0;
    }
}

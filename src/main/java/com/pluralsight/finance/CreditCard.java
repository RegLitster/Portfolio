package com.pluralsight.finance;

import com.pluralsight.Valuable;

public class CreditCard implements Valuable {
    private String name;
    private int accountNumber;
    private double balance;

    public CreditCard(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

     void charge(double amount){
    }

    void pay(double amount){

    }

    @Override
    public double getValue() {//TODO also need to add this at some point
        return 0;
    }
}

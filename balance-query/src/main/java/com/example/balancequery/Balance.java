package com.example.balancequery;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Balance {
    @JsonProperty("balance")
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
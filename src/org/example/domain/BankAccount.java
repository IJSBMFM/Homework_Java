package org.example.domain;

import org.example.enums.AccountType;

public abstract class BankAccount {
    protected long balance;

    public BankAccount(long initialBalance) {
        this.balance = initialBalance;
    }

    public abstract AccountType getAccountType();

    public abstract void deposit(long amount);

    public abstract void withdraw(long amount);

    public long getBalance() {
        return balance;
    }
}
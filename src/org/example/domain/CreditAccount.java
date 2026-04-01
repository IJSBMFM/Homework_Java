package org.example.domain;

import org.example.enums.AccountType;
import org.example.exception.NotEnoughMoneyException;

public class CreditAccount extends BankAccount {
    private final long creditLine;

    public CreditAccount() {
        super(20000);
        this.creditLine = 20000;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.CREDIT;
    }

    @Override
    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        balance += amount;
    }

    @Override
    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        if (amount > balance) {
            throw new NotEnoughMoneyException("Превышен кредитный лимит");
        }
        balance -= amount;
    }
}
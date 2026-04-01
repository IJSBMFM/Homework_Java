package org.example.domain;

import org.example.enums.AccountType;
import org.example.exception.NotEnoughMoneyException;

public class DebitAccount extends BankAccount {
    public DebitAccount() {
        super(0);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.DEBIT;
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
            throw new NotEnoughMoneyException("Недостаточно средств на счёте");
        }
        balance -= amount;
    }
}
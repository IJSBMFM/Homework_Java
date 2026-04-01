package org.example.service;

import org.example.domain.BankAccount;
import org.example.domain.CreditAccount;
import org.example.domain.DebitAccount;
import org.example.domain.User;
import org.example.enums.AccountType;

import java.util.List;

public class AccountService {

    public void openAccount(User user, AccountType type) {
        BankAccount account;
        if (type == AccountType.DEBIT) {
            account = new DebitAccount();
        } else {
            account = new CreditAccount();
        }
        user.addAccount(account);
    }

    public void deposit(User user, int accountIndex, long amount) {
        BankAccount account = getAccount(user, accountIndex);
        account.deposit(amount);
    }

    public void withdraw(User user, int accountIndex, long amount) {
        BankAccount account = getAccount(user, accountIndex);
        account.withdraw(amount);
    }

    public long getTotalBalance(List<? extends BankAccount> accounts) {
        long total = 0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    private BankAccount getAccount(User user, int index) {
        List<BankAccount> accounts = user.getAccounts();
        if (index < 0 || index >= accounts.size()) {
            throw new IndexOutOfBoundsException("Счёт с таким номером не найден");
        }
        return accounts.get(index);
    }
}
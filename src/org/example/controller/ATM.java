package org.example.controller;

import org.example.domain.BankAccount;
import org.example.domain.User;
import org.example.enums.AccountType;
import org.example.enums.Denomination;
import org.example.service.AccountService;
import org.example.service.UserService;

import java.util.Scanner;

public class ATM {
    private final UserService userService;
    private final AccountService accountService;
    private final Scanner scanner;
    private User currentUser;

    public ATM(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
        this.scanner = new Scanner(System.in);
    }

    public void startAuthMenu() {
        while (currentUser == null) {
            System.out.println("\n=== Добро пожаловать в Банк ===");
            System.out.println("1. Войти");
            System.out.println("2. Регистрация");
            System.out.println("3. Выход");
            System.out.print("> ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> signIn();
                    case "2" -> signUp();
                    case "3" -> {
                        System.out.println("До свидания!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("❌ Ошибка: " + e.getMessage());
            }
        }
        startAccountMenu();
    }

    private void signIn() {
        System.out.print("Логин: ");
        String login = scanner.nextLine().trim();
        System.out.print("Пароль: ");
        String password = scanner.nextLine().trim();

        currentUser = userService.authenticate(login, password);
        System.out.println("✅ Успешный вход, " + currentUser.getLogin() + "!");
    }

    private void signUp() {
        System.out.print("Придумайте логин: ");
        String login = scanner.nextLine().trim();
        System.out.print("Придумайте пароль: ");
        String password = scanner.nextLine().trim();

        userService.register(login, password);
        System.out.println("✅ Регистрация успешна! Теперь войдите.");
    }

    private void startAccountMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Меню счетов ===");
            System.out.println("1. Мои счета");
            System.out.println("2. Открыть новый счёт");
            System.out.println("3. Пополнить счёт");
            System.out.println("4. Снять деньги");
            System.out.println("5. Общий баланс");
            System.out.println("6. Выйти из аккаунта");
            System.out.print("> ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> showAccounts();
                    case "2" -> openNewAccount();
                    case "3" -> depositMoney();
                    case "4" -> withdrawMoney();
                    case "5" -> showTotalBalance();
                    case "6" -> {
                        currentUser = null;
                        running = false;
                        System.out.println("Вы вышли из аккаунта");
                    }
                    default -> System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("❌ Ошибка: " + e.getMessage());
            }
        }
    }

    private void showAccounts() {
        var accounts = currentUser.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("У вас пока нет счетов");
            return;
        }
        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);
            System.out.println((i + 1) + ". " + acc.getAccountType().getDisplayName() +
                    " | Баланс: " + acc.getBalance() + " руб.");
        }
    }

    private void openNewAccount() {
        System.out.println("Какой счёт открыть?");
        System.out.println("1. Дебетовый");
        System.out.println("2. Кредитный");
        System.out.print("> ");
        String choice = scanner.nextLine().trim();

        AccountType type = choice.equals("1") ? AccountType.DEBIT : AccountType.CREDIT;
        accountService.openAccount(currentUser, type);
        System.out.println("✅ Счёт открыт!");
    }

    // ✅ ИСПРАВЛЕНО: Проверка счетов ДО запроса номера
    private void depositMoney() {
        if (currentUser.getAccounts().isEmpty()) {
            System.out.println("⚠️ У вас пока нет счетов. Сначала откройте счёт!");
            return; // Возвращаемся в меню, не запрашивая данные
        }

        showAccounts();
        System.out.print("Номер счёта для пополнения: ");
        int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
        System.out.print("Сумма: ");
        long amount = Long.parseLong(scanner.nextLine().trim());

        accountService.deposit(currentUser, index, amount);
        System.out.println("✅ Пополнено!");
    }

    // ✅ ИСПРАВЛЕНО: Проверка счетов ДО запроса номера
    private void withdrawMoney() {
        if (currentUser.getAccounts().isEmpty()) {
            System.out.println("⚠️ У вас пока нет счетов. Сначала откройте счёт!");
            return; // Возвращаемся в меню, не запрашивая данные
        }

        showAccounts();
        System.out.print("Номер счёта для снятия: ");
        int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
        System.out.print("Сумма: ");
        long amount = Long.parseLong(scanner.nextLine().trim());

        accountService.withdraw(currentUser, index, amount);
        dispenseMoney(amount);
        System.out.println("✅ Деньги выданы!");
    }

    // ✅ ИСПРАВЛЕНО: Проверка счетов ДО вывода баланса
    private void showTotalBalance() {
        if (currentUser.getAccounts().isEmpty()) {
            System.out.println("У вас пока нет счетов");
            return;
        }

        long total = accountService.getTotalBalance(currentUser.getAccounts());
        System.out.println("💰 Общий баланс по всем счетам: " + total + " руб.");
    }

    private void dispenseMoney(long amount) {
        System.out.println("\nВыдача денег:");
        long remaining = amount;
        for (Denomination denom : Denomination.values()) {
            int value = denom.getValue();
            long count = remaining / value;
            if (count > 0) {
                System.out.println(value + " x " + count);
                remaining -= count * value;
            }
        }
    }
}
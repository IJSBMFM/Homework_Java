import java.util.Scanner;

public class ATM {
    private final BankAccount account;
    private final Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n=== Меню банкомата ===");
        System.out.println("1. Проверить баланс");
        System.out.println("2. Пополнить счёт");
        System.out.println("3. Снять деньги");
        System.out.println("4. Выйти");
        System.out.print("> ");
    }

    // Метод выдачи купюр с русскими сообщениями
    public void dispenseMoney(long amount) {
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

    // Главный метод запуска программы
    public void start() {
        boolean running = true;

        System.out.println("Добро пожаловать, " + account.getOwnerName() + "!");

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.println("Ваш баланс: " + account.getBalance() + " руб.");
                }
                case "2" -> {
                    System.out.print("Введите сумму для пополнения: ");
                    try {
                        long amount = Long.parseLong(scanner.nextLine());
                        if (amount > 0) {
                            account.deposit(amount);
                            System.out.println("Успешно! Новый баланс: " + account.getBalance() + " руб.");
                        } else {
                            System.out.println("Сумма должна быть больше нуля");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: введите корректное число");
                    }
                }
                case "3" -> {
                    System.out.print("Какую сумму хотите снять? ");
                    try {
                        long amount = Long.parseLong(scanner.nextLine());
                        if (account.withdraw(amount)) {
                            dispenseMoney(amount);
                            System.out.println("Заберите деньги! Остаток на счёте: " + account.getBalance() + " руб.");
                        } else {
                            System.out.println("Недостаточно средств");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: введите корректное число");
                    }
                }
                case "4" -> {
                    System.out.println("Спасибо! До свидания.");
                    running = false;
                }
                default -> System.out.println("Неверный выбор, попробуйте снова");
            }
        }
        scanner.close();
    }
}
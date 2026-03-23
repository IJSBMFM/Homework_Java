public class Main {
    // Точка входа в программу
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Иван Иванов", 5000);

        ATM atm = new ATM(account);

        atm.start();
    }
}
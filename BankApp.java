package BankAccountSystem;

public class BankApp {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Vaibhav", 2000);
        acc.deposit(5000);
        acc.withdraw(8000);
        System.out.println("Balance "+acc.getBalance());
    }
}

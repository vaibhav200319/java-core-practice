package OOPsPractice;

public class BankAccount {

    private int balance = 1000;

    void deposite(int amount) {
        balance += amount;
    }
    void showBalance(){
        System.out.println("Balance : "+balance);
    }

}

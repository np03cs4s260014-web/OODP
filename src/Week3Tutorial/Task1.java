package Week3Tutorial;

class BankAccount {

    private int accountNumber;
    private double balance;

    public BankAccount(int accountNumber, double balance) {

        this.accountNumber = accountNumber;

        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {

        if (amount > 0) {

            if (amount <= balance) {
                balance -= amount;
            }
        }
    }

    public void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class Task1 {

    public static void main(String[] args) {

        BankAccount bank = new BankAccount(1, 100);

        bank.setAccountNumber(1);
        bank.setBalance(100);

        bank.displayBalance();

        bank.deposit(2000);
        bank.displayBalance();

        bank.withdraw(1000);
        bank.displayBalance();

    }
}

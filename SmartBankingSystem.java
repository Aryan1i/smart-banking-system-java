import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private int pin;
    private double balance;
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountHolder, int accountNumber, int pin, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;

        transactionHistory.add("Account created with balance ₹" + balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance(int enteredPin) {

        if (enteredPin == pin) {
            return balance;
        }

        System.out.println("Incorrect PIN!");
        return -1;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            transactionHistory.add("Deposited ₹" + amount);

            System.out.println("₹" + amount + " Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(double amount, int enteredPin) {

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        }

        else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        }

        else {
            balance -= amount;

            transactionHistory.add("Withdrawn ₹" + amount);

            System.out.println("₹" + amount + " Withdrawn Successfully!");
        }
    }

    public void transferMoney(BankAccount receiver, double amount, int enteredPin) {

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= amount;
        receiver.balance += amount;

        transactionHistory.add("Transferred ₹" + amount + " to " + receiver.accountHolder);

        receiver.transactionHistory.add("Received ₹" + amount + " from " + accountHolder);

        System.out.println("Transfer Successful!");
    }

    public void showTransactionHistory() {

        System.out.println("\n===== Transaction History =====");

        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

    public void changePin(int oldPin, int newPin) {

        if (oldPin == pin) {
            pin = newPin;
            System.out.println("PIN Changed Successfully!");
        } else {
            System.out.println("Incorrect Old PIN!");
        }
    }
}

public class Main {

    public static void SmartBankingSystem(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount user1 = new BankAccount("Aryan Gupta", 1001, 1234, 5000);
        BankAccount user2 = new BankAccount("Gagan Saini", 1002, 4321, 3000);

        int choice;

        do {

            System.out.println("\n========= SMART BANKING SYSTEM =========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Change PIN");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Amount to Deposit: ");
                    double depositAmount = sc.nextDouble();

                    user1.deposit(depositAmount);
                    break;

                case 2:

                    System.out.print("Enter Amount to Withdraw: ");
                    double withdrawAmount = sc.nextDouble();

                    System.out.print("Enter PIN: ");
                    int withdrawPin = sc.nextInt();

                    user1.withdraw(withdrawAmount, withdrawPin);
                    break;

                case 3:

                    System.out.print("Enter PIN: ");
                    int balancePin = sc.nextInt();

                    double balance = user1.getBalance(balancePin);

                    if (balance != -1) {
                        System.out.println("Current Balance: ₹" + balance);
                    }

                    break;

                case 4:

                    System.out.print("Enter Amount to Transfer: ");
                    double transferAmount = sc.nextDouble();

                    System.out.print("Enter PIN: ");
                    int transferPin = sc.nextInt();

                    user1.transferMoney(user2, transferAmount, transferPin);

                    break;

                case 5:

                    user1.showTransactionHistory();
                    break;

                case 6:

                    System.out.print("Enter Old PIN: ");
                    int oldPin = sc.nextInt();

                    System.out.print("Enter New PIN: ");
                    int newPin = sc.nextInt();

                    user1.changePin(oldPin, newPin);

                    break;

                case 7:

                    System.out.println("Thank You for Using Smart Banking System!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}




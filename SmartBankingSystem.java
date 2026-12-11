import java.util.Scanner;

class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else {
            balance = balance + amount;
            System.out.println("Amount deposited successfully!");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
        }
    }

    public void transfer(BankAccount receiver, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;

            System.out.println("Transfer successful!");
        }
    }

    public void displayAccount() {

        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: Rs." + balance);
    }
}

public class SmartBankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        BankAccount account = new BankAccount(number, name);

        BankAccount receiver = new BankAccount(1002, "Receiver");

        int choice;

        do {

            System.out.println("\n===== SMART BANKING SYSTEM =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();

                    account.deposit(deposit);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    account.withdraw(withdraw);
                    break;

                case 3:
                    System.out.print("Enter transfer amount: ");
                    double amount = sc.nextDouble();

                    account.transfer(receiver, amount);
                    break;

                case 4:
                    System.out.println("Available Balance: Rs." +
                            account.getBalance());
                    break;

                case 5:
                    account.displayAccount();
                    break;

                case 6:
                    System.out.println("Thank you for using Smart Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

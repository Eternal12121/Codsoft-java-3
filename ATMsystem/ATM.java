import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BankAccount account = new BankAccount(10000);

        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Current Balance: ₹" + account.getBalance());

                    break;

                case 2:

                    System.out.print("Enter deposit amount: ₹");
                    double depositAmount = scanner.nextDouble();

                    if (account.deposit(depositAmount)) {
                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance: ₹" + account.getBalance());
                    }

                    break;

                case 3:

                    System.out.print("Enter withdrawal amount: ₹");
                    double withdrawAmount = scanner.nextDouble();

                    if (account.withdraw(withdrawAmount)) {
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Remaining Balance: ₹" + account.getBalance());
                    }

                    break;

                case 4:

                    System.out.println("Thank you for using our ATM!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        scanner.close();
    }
}
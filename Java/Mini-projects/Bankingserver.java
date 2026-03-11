import java.util.Scanner;
public class Bankingserver {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while(isRunning){
            System.out.println("**************");
            System.out.println("Welcome To Banking Server");
            System.out.println("**************");
            System.out.println("1.Check Balance");
            System.out.println("2.Make a Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Exit");

            System.out.print("PLease Enter Your Choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");

            }
        }
        System.out.println("Thanks for using!");
    }


    static void showBalance(double balance) {
        System.out.println("**************");
        System.out.printf("$%.2f\n", balance);
        System.out.println("**************");
    }

    static double deposit() {
        double amount;

        System.out.println("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Amount shouldnt be negative!!");
            return 0;
        } else {
            return amount;
        }

    }

    static double withdraw(double balance) {
        double amount;
        System.out.print("Enter the amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("Insufficient Funds");
        } else if (amount < 0) {
            System.out.println("Amount cant be negative");
        } else {
            return amount;
        }

        return 0;

    }

}

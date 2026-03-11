import java.util.Random;
import java.util.Scanner;

public class slotmachine {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout = 0;
        String[] row;
        String playAgain;
        System.out.println("***************************");
        System.out.println("Welcome to java slots game");
        System.out.println("Symbols: 😀 😁 😂 😊 😄");
        System.out.println("***************************");

        while (balance > 0) {
            System.out.println(balance);
            System.out.print("Please place Bet:");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("insufficient funds");
                continue;
            }
            if (bet <= 0) {
                System.out.println("Bet needs to be greater than 0");
                continue;
            }
            balance -= bet;
            System.out.println("Spinning....");
            row = spinrow();
            printrow(row);
            payout = getPayout(row, bet);

            if (payout > 0) {
                System.out.println("You won $" + payout);
                balance += payout;
            } else {
                System.out.println("You lost this round");
            }
            System.out.println("Current balance: $" + balance);
            System.out.print("Do you want to play again?(Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();
            if (!playAgain.equals("Y")) {
                break;
            }

        }
        System.out.println("Game over! your final balance is $" + balance);
        scanner.close();
    }


    static String[] spinrow() {
        String[] symbols = {"😀", "😁", "😂", "😃", "😄"};
        String[] row = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];

        }
        return row;
    }

    static void printrow(String[] row) {
        System.out.println("***************************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("***************************");


    }

    static int getPayout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "😀" -> bet * 3;
                case "😁" -> bet * 4;
                case "😂" -> bet * 5;
                case "😊" -> bet * 10;
                case "😄" -> bet * 20;
                default -> 0;
            };
        }
        if (row[0].equals(row[1]) || row[1].equals(row[2])) {
            return switch (row[0]) {
                case "😀" -> bet * 2;
                case "😁" -> bet * 3;
                case "😂" -> bet * 4;
                case "😊" -> bet * 9;
                case "😄" -> bet * 10;
                default -> 0;
            };
        }

        return 0;
    }
}



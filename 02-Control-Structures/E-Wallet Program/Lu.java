import java.util.Scanner;

public class Lu {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        double amount;
        double balance = input.nextDouble();
        boolean exit = false;
        do {
            int choiceNumber = input.nextInt();
            switch (choiceNumber) {
                case 1:
                    amount = input.nextDouble();
                    balance += amount;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
                    break;
                case 2:
                    amount = input.nextDouble();
                    if (balance >= amount) {
                    balance -= amount;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                    } else {
                    System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f%n", balance);
                    exit = true;
                    break;
            default:
                System.out.println("Invalid Choice.");
            }
        } while (exit == false);
    }
}
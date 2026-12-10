import java.util.Scanner;

public class CanteenChange {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double mealPrice = input.nextDouble();
        int quantity = input.nextInt();
        double cashGiven = input.nextDouble();
        double total = mealPrice * quantity;
        double change = cashGiven - total;
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f", total, cashGiven, change);
        input.close();
    }
}
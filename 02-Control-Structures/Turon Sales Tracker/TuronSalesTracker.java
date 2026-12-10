import java.util.Scanner;

public class TuronSalesTracker {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        final double PRICE = 15.00;
        final int QUANTITY = 120;
        int soldOutDays = 0;
        int total = 0;
        int days = input.nextInt();
        for (int day = 1; day <= days; day++) {
            int sold = input.nextInt();
            System.out.println("Day " + day + ": " + sold + " pieces");
            total += sold;
            if (sold >= 120) {
            soldOutDays++;
            }
        }
        double totalSales = total * PRICE;
        double average = (double) total / days;
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%n Sold-Out Days: %d", total, totalSales, average, soldOutDays);
    }
}
import java.util.Scanner;

public class LibraryFineChecker {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int daysOverdue = input.nextInt();
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        double fine = ratePerDay * daysOverdue;
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%n", name, daysOverdue, fine);
        if (fine >= 100) {
            System.out.print("Borrowing: Suspended");
        } else {
            System.out.print("Borrowing: Allowed");
        }
    }
}
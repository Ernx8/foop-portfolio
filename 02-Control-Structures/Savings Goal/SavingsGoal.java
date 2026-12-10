import java.util.Scanner;

public class SavingsGoal {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double price = input.nextDouble();
        double savedPerWeek = input.nextDouble();
        int weeksNeeded = (int) Math.ceil(price / savedPerWeek);
        double total = savedPerWeek;
        
        for (int week = 1; week <= weeksNeeded; week++) {
            System.out.printf("Week %d: P%.2f%n", week, total);
            total += savedPerWeek;
        }
        double extraMoney = (weeksNeeded * savedPerWeek) % price;
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", name, weeksNeeded, extraMoney);
    }
}
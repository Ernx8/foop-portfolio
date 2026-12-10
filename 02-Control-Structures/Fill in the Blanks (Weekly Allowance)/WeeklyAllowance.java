import java.util.Scanner;

public class WeeklyAllowance {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final int SCHOOL_DAYS = 5;
        String name = input.nextLine();
        double allowance = input.nextDouble();
        double dailyAllowance = allowance / SCHOOL_DAYS;
        
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f%n", name, allowance, dailyAllowance);
        input.close();
    }
}
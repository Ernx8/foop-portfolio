import java.util.Scanner;

public class ReportCardChecker {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int quarter1Grade = input.nextInt();
        int quarter2Grade = input.nextInt();
        int quarter3Grade = input.nextInt();
        int quarter4Grade = input.nextInt();
        double average = (quarter1Grade + quarter2Grade + quarter3Grade + quarter4Grade) / 4.0;
        System.out.printf("Name: %s%nAverage: %.2f%nDescriptor:", name, average);
        if (average >= 90) {
            System.out.println("Outstanding");
        } else if (average >= 85) {
            System.out.println("Very Satisfactory");
        } else if (average >= 80) {
            System.out.println("Satisfactory");
        } else if (average >= 75) {
            System.out.println("Fairly Satisfactory");
        } else {
            System.out.println("Did Not Meet Expectations");
        }
        
        
        if (average >=75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        
        if (average >= 98) {
            System.out.println("Honor: With Highest Honors");
        } else if (average >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (average >= 90) {
            System.out.println("Honor: With Honors");
        } else {
            System.out.println("Honor: None");
        }
        input.close();
    }
}
import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double ww = input.nextDouble();
        double pt = input.nextDouble();
        double beforeExam = ww * 0.2 + pt * 0.5;
        final double PASSING_GRADE = 75.00;
        double scoreNeeded = (PASSING_GRADE - beforeExam) / 0.3;
        double highestPossibleGrade = beforeExam + 100 * 0.3;
        
        System.out.printf("Name: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f", name, ww, pt, beforeExam, scoreNeeded, highestPossibleGrade);
    }
}
import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = input.nextDouble();
        double heightInMeters = height / 100;
        double bmi = weight / (heightInMeters * heightInMeters);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        boolean isNormal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b", name, weight, heightInMeters, bmi, isNormal);
    }
}
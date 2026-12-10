import java.util.Scanner;

public class Lu {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int number = 1;
        int[] numbers = new int[5];
        System.out.printf("Your favorite numbers are:%n");
        for (int i = 0; i < 5; i++) {
            
            numbers[i] = input.nextInt();
            System.out.printf("Number %d: %d%n", number, numbers[i]);
            number++;
        }
    }
}
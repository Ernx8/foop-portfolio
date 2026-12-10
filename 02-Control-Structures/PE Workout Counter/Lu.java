import java.util.Scanner;

public class Lu {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String exerciseName = input.nextLine();
        int sets = input.nextInt();
        int repsPerSet = input.nextInt();
        int totalReps = 0;
        
        System.out.println("Exercise: " + exerciseName);
        for (int set = 1; set <= sets; set++) {
            System.out.printf("Set %d:", set);
            for (int reps = 1; reps <= repsPerSet; reps++) {
                System.out.print(" " + reps);
                totalReps++;
            }
            System.out.println();
        }
        System.out.print("Total Reps: " + totalReps);
    }
}
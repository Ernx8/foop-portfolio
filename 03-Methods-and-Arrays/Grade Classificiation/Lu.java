import java.util.Scanner;

public class Lu {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int[] grades;
        int count = 0;
        int gradeCount = input.nextInt();
        grades = new int[gradeCount];
        int pass = 0;
        int fail = 0;
        while (count < gradeCount) {
            grades[count] = input.nextInt();
            count++;
        }

        for (int i = 0; i < gradeCount; i++) {
            if (grades[i] >= 75) pass++;
            else fail++;
        }
        System.out.printf("Results:%nPass: %d%nFail: %d", pass, fail);
    }
}
public class Lu{
    public static void main(String[] args){
        int time = 4000;
        int hours = time / 3600;
        int minutes = time % 3600 / 60;
        int seconds = time % 3600 % 60;
        int quiz1 = 85;
        int quiz2 = 90;
        int quiz3 = 78;
        double average = (double) (quiz1 + quiz2 + quiz3) / 3;
        boolean isEven = 4000 % 2 == 0;
        
        System.out.println(time + " seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        System.out.println("Average of " + quiz1 + ", " + quiz2 + ", " + quiz3 + " = " + average);
        System.out.println("Is " + time + " even? " + isEven);
    }
}
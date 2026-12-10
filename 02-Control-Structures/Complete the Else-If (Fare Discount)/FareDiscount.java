import java.util.Scanner;

public class FareDiscount {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double MINIMUM_FARE = 13.00;
        final double discount = 0.2;
        char passengerType = input.next().charAt(0);
        double fare;
        if (passengerType == 'S' || passengerType == 'C' || passengerType == 'P') {
            fare = MINIMUM_FARE * (1 - discount);
        } else {
            fare = MINIMUM_FARE;
        }
        if (passengerType == 'S') {
            System.out.println("Passenger: Student");
        }
        else if (passengerType == 'C') {
            System.out.println("Passenger: Senior Citizen");
        }
        else if (passengerType == 'P') {
            System.out.println("Passenger: PWD");
        }
        else {
            System.out.println("Passenger: Regular");
        }
        System.out.printf("Fare: P%.2f", fare);
        input.close();
    }
}
import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double FARE = 60.00;
        final double BEACH_ENTRANCE = 150.00;
        final double COTTAGE = 1500.00;
        String name = input.nextLine();
        int people = input.nextInt();
        int travelTime = input.nextInt();
        double budgetPerPerson = input.nextDouble();
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        double totalFare = people * FARE;
        double totalEntrance = people * BEACH_ENTRANCE;
        double total = COTTAGE + totalFare + totalEntrance;
        double perPerson = total / people;
        boolean isWithinBudget = budgetPerPerson >= perPerson;
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%nLeader: %s%nGroup Size: %d%n%-14s%12s%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%nTravel Time: %d hr %d min%nWithin Budget: %b", name, people, "Item", "Amount (P)", "Boat Fare", totalFare, "Entrance Fee", totalEntrance, "Cottage", COTTAGE, "Total", total, "Per Person", perPerson, hours, minutes, isWithinBudget);
    }
}
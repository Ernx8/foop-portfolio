import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final int PACK = 5;
        final double PRICE = 285.00;
        int quantity = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        char size = input.next().charAt(0);
        double amountPaid = input.nextDouble();
        int fullPacks = quantity / PACK;
        int looseShirts = quantity % PACK;
        double totalCost = quantity * PRICE;
        double balance = totalCost - amountPaid;
        int percentPaid = (int) (amountPaid / totalCost * 100);
        boolean isFullyPaid = amountPaid >= totalCost;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b", name, size, quantity, fullPacks, looseShirts, totalCost, amountPaid, balance, percentPaid, isFullyPaid);
    }
}
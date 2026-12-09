/*
Bacus, Joannie Melle M.
12 - Bobola
10/14/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double SHIRTPRICE = 285.00;
        final int PACKSIZE = 5;
        
        System.out.print("");
        int shirtsOrdered = input.nextInt();
        input.nextLine();
        System.out.print("");
        String name = input.nextLine();
        System.out.print("");
        char size = input.next().charAt(0);
        System.out.print("");
        double amountPaid = input.nextDouble();
        
        int fullPacks = shirtsOrdered / PACKSIZE;
        int looseShirts = shirtsOrdered % PACKSIZE;
        
        double total = shirtsOrdered * SHIRTPRICE;
        double balance = total - amountPaid;
        double percentPaid = (int) ((amountPaid / total) * 100);
        boolean isFullyPaid = percentPaid == 100;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirtsOrdered);
        System.out.printf("Packs of %d: %d%n", PACKSIZE, fullPacks);
        System.out.printf("Loose Shirts: %d%n", looseShirts);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", amountPaid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %.0f", percentPaid);
        System.out.println("%");
        System.out.printf("Fully Paid: %b%n", isFullyPaid);
        
        input.close();
    }
}
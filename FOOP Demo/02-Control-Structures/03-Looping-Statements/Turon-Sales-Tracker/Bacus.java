/*
Bacus, Joannie Melle M.
12 - Bobola
10/29/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        final double TURON_PRICE = 15.00;
        final int MAX_PIECES = 120;
        
        System.out.print("Number of school days? ");
        int days = sc.nextInt();
        
        int total = 0;
        int soldOut = 0;
        for (int day=1; day <= days; day++) {
            int turonPieces = sc.nextInt();
            System.out.printf("Day %d: %d pieces%n", day, turonPieces);
            total += turonPieces;
            
            if (turonPieces >= MAX_PIECES) {
                soldOut++;
            }
        }
        
        double totalSales = (double) total * TURON_PRICE;
        double average = (double) total / days;
        
        System.out.printf("Total Pieces: %d%n", total);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d%n", soldOut);
        
        sc.close();
    }
}

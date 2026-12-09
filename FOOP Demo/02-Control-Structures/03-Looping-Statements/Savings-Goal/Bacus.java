/*
Bacus, Joannie Melle M. 
12 - Bobola
11/18/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        double price = sc.nextDouble();
        double savingsPerWeek = sc.nextDouble();
        
        int weekCounter = 1;
        double currentSaved = savingsPerWeek;
        while (currentSaved < price) {
            System.out.printf("Week %d: P%.2f%n", weekCounter, currentSaved);
            currentSaved += savingsPerWeek;
            weekCounter++;
        }
        System.out.printf("Week %d: P%.2f%n", weekCounter, currentSaved);
        double extraSavings = currentSaved - price;
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f%n",
        name, weekCounter, extraSavings);
        
        sc.close();
}
}
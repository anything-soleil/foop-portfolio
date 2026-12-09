/*
Bacus, Joannie Melle M.
12 - Bobola
10/21/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("");
        double price = sc.nextDouble();
        System.out.print("");
        int quantity = sc.nextInt();
        System.out.print("");
        double cash = sc.nextDouble();
        
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        
        sc.close();
    }
}
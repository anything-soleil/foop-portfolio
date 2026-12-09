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
        String name = sc.nextLine();
        System.out.print("");
        double allowance = sc.nextDouble();
        
        double dailyAllowance = allowance / 5;
        
        System.out.println("- - - ALLOWANCE - - -");
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", allowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
        System.out.print("- - - - - - - - - - -");
        
        sc.close();
    }
}
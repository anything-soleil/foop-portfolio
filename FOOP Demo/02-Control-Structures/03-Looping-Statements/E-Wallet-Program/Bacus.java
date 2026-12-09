/*
Bacus, Joannie Melle M.
12 - Bobola
11/18/26
*/

import java.util.Scanner;

public class Bacus {
    static Scanner sc = new Scanner(System.in);
    static double startingBalance = 0;
    static double currentBalance = 0;
    public static void main(String[] args) {
        startingBalance = sc.nextDouble();
        currentBalance = startingBalance;
        
        
        int choice = 0;
        do {
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    showCashIn();
                    break;
                case 2:
                    showPay();
                    break;
                case 3:
                    showCheckBal();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f%n", currentBalance);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
            
        } while (choice != 4);
        
        
        
        
        sc.close();
    }
    
    public static void printLine() {
        System.out.println("=========================");
    }
    
    public static void printSeparator() {
        System.out.println("*************************");
    }
    
    public static void printDash() {
        System.out.println("-------------------------");
    }
    
    // public static void showMenu() {
    //     printSeparator();
    //     System.out.println("     E-WALLET PROGRAM    ");
    //     printLine();
    //     System.out.println("[1] Cash in");
    //     System.out.println("[2] Pay");
    //     System.out.println("[3] Check Balance");
    //     System.out.println("[4] Exit");
    //     printDash();
    //     System.out.print("Enter your choice: ");
    // }
    
    public static void showCashIn() {
        double depositAmount = sc.nextDouble();
        currentBalance = currentBalance + depositAmount; 
        System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", depositAmount, currentBalance);
    }
    
    public static void showPay() {
        double paymentAmount = sc.nextDouble();
        if (paymentAmount <= currentBalance) {
            currentBalance = currentBalance - paymentAmount;
            System.out.printf("Payment: P%.2f | Balance: P%.2f%n", paymentAmount, currentBalance);
        } else {
            System.out.println("Payment declined. Not enough balance.");
        }
    }
    
    public static void showCheckBal() {
        System.out.printf("Balance: P%.2f%n", currentBalance);
    }
    
}
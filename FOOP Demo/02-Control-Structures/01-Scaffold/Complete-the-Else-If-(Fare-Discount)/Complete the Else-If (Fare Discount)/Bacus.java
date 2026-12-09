/*
Bacus, Joannie Melle M.
12 - Bobola
10/21/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        final double minFare = 13.00;
        
        System.out.print("");
        char passenger = sc.next().charAt(0);
        
        double fare = 0;
        if (passenger == 'S') {
            System.out.println("Passenger: Student");
            fare = minFare - (minFare * 0.2);
        } else if (passenger == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = minFare - (minFare * 0.2);
        } else if (passenger == 'P') {
            System.out.println("Passenger: PWD");
            fare = minFare - (minFare * 0.2);
        } else if (passenger == 'R') {
            System.out.println("Passenger: Regular");
        } else {
            System.out.println("Invalid passenger type.");
        }
        
        System.out.printf("Fare: P%.2f%n", fare);
        
        sc.close();
    }
}
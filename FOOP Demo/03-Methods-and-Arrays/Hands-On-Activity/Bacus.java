/*
Bacus, Joannie Melle M.
12 - Bobola
11/17/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] favNumber = new int[5];
        
        for (int i=0; i < 5; i++) {
            favNumber[i] = sc.nextInt();
        }
        
        System.out.println("Your favorite numbers are: ");
        for (int i=0; i < 5; i++) {
            System.out.printf("Number %d: %d%n", i+1, favNumber[i]);
        }
        
        sc.close();
    }
}
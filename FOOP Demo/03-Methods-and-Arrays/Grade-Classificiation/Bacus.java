/*
Bacus, Joannie Melle M.
12 - Bobola
11/17/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int quantity = sc.nextInt();
        int[] grade = new int[quantity];
        
        int pass = 0;
        int fail = 0;
        for (int i=0; i < quantity; i++) {
            System.out.printf("Enter grade %d: ", i+1);
            grade[i] = sc.nextInt();
            
            if (grade[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.println("Results:");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
        
        // for (int i=0; i < quantity; i++) {
        //     System.out.printf("Enter grade %d: %d%n", i+1, grade);
        // }
        
        
        sc.close();
    }
}
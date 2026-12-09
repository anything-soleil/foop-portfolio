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
        int grade = sc.nextInt();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Grade: %d%n", grade);
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Remarks: Failed");
        }
        
        sc.close();
    }
}


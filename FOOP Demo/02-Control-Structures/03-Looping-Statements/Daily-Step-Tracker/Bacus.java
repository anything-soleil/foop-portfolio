/*
Bacus, Joannie Melle M.
12 - Bobola
10/29/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        final double GOAL = 10000;
        System.out.print("How many days? ");
        int days = sc.nextInt();
        
        int total = 0;
        int goalDays = 0;
        for (int day=1; day <= days; day++) {
            int steps = sc.nextInt();
            System.out.printf("Day %d: %d steps%n", day, steps);
            total += steps;
            
            if (steps >= GOAL) {
                goalDays++;
            }
        }
        
        double avgSteps = (double) total / days;
        
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", avgSteps);
        System.out.printf("Days Goal Reached: %d%n", goalDays);
        
        sc.close();
    }
}


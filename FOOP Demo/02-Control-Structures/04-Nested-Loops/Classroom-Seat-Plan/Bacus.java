/*
Bacus, Joannie Melle M.
12 - Bobola
11/06/26
*/

import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        
        int seat = 1;
        for (int row=1; row <= rows; row++) {
            System.out.print("Row " + row + ":");
            for (int col=1; col <= columns; col++) {
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        
        System.out.printf("Total Seats: %d%n", (seat - 1));
        
        sc.close();
    }
}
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
        char type = sc.next().charAt(0);
        System.out.print("");
        int days = sc.nextInt();
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", days);
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * days;
        System.out.printf("Fine: P%.2f%n", fine);
        if (fine >= 100.00) {
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }


        
        sc.close();
    }
}
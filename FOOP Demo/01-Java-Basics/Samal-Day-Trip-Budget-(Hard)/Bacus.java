/*
 Bacus, Joannie Melle M.
 12 - Bobola
 10/15/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // per person
        final double boatFare = 30.00 * 2;
        final double beachFee = 150.00;
        // whole group
        final double cottageFee = 1500.00;
        
        System.out.print("What is the group leader's name?: ");
        String leaderName = input.nextLine();
        System.out.print("How many people are travelling?: ");
        int totalPeople = input.nextInt();
        System.out.print("Total Travel Time (minutes): ");
        int travelTime = input.nextInt();
        System.out.print("What is your budget per person?: ");
        double budget = input.nextDouble();
        
        double totalboatFare = boatFare * totalPeople;
        double totalbeachFee = beachFee * totalPeople;
        double overallTotal = totalboatFare + totalbeachFee + cottageFee;
        
        double divcottageFee = cottageFee / totalPeople;
        double costperPerson = boatFare + beachFee + divcottageFee;
        
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        
        boolean withinBudget = costperPerson <= budget;
        
        System.out.println("");
        System.out.println("- - - VACATION RECEIPT - - -");
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("%s: %s%n", "Leader", leaderName);
        System.out.printf("%s: %s%n", "Group Size", totalPeople);
        System.out.printf("%-14s %12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s:%12.2f%n", "Boat Fare", totalboatFare);
        System.out.printf("%-14s:%12.2f%n", "Entrance Fee", totalbeachFee);
        System.out.printf("%-14s:%12.2f%n", "Cottage", cottageFee);
        System.out.printf("%-14s:%12.2f%n", "Total", overallTotal);
        System.out.printf("%-14s:%12.2f%n", "Per Person", costperPerson);
        System.out.printf("%-14s:%2d hr %d min%n", "Travel Time", hours, minutes);
        System.out.printf("%-14s:%12b%n", "Within Budget", withinBudget);
        System.out.println("- - - - - - - - - - - - - - ");
        
        input.close();
    }
}

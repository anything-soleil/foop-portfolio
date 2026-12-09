/*
Bacus, Joannie Melle M.
12 - Bobola
10/21/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String meal = "";
        double price;
        String error = "";
        
        System.out.print("meal number? ");
        int mealNumber = sc.nextInt();
        System.out.print("");
        int quantity = sc.nextInt();
        
        if (mealNumber < 1 || mealNumber > 4) {
            System.out.println("Invalid meal number.");
            return;
        } else {
            switch (mealNumber) {
                case 1:
                    meal = "Chicken Adobo with Rice";
                    price = 65.00;
                    break;
                case 2:
                    meal = "Pork Sinigang with Rice";
                    price = 75.00;
                    break;
                case 3:
                    meal = "Pancit Canton";
                    price = 45.00;
                    break;
                case 4:
                    meal = "Tortang Talong with Rice";
                    price = 55.00;
                    break;
                default:
                    price = 0;
            }
            
            double total = (double) price * quantity;
            
            System.out.printf("Meal: %s%n", meal);
            System.out.printf("Price: P%.2f%n", price);
            System.out.printf("Quantity: %d%n", quantity);
            System.out.printf("Total: P%.2f%n", total);
        }
        sc.close();
    }
}

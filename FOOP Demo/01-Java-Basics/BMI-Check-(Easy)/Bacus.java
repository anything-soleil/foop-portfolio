/*
Bacus, Joannie Melle M.
12 - Bobola
10/14/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double lowRange = 18.5;
        final double highRange = 25.0;
        
        System.out.print("");
        String name = input.nextLine();
        
        System.out.print("");
        double weight = input.nextDouble();
        
        System.out.print("");
        double height = input.nextDouble();
        double heightConvert = height / 100; 
        
        double bmi = weight / (heightConvert * heightConvert);
        
        boolean isNormal = bmi >= lowRange && bmi < highRange;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightConvert);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", isNormal);
        
        input.close();
    }
}
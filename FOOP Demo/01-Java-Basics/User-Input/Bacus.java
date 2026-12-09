/*
Bacus, Joannie Melle M.
12 - Bobola
10/14/26
*/

import java.util.Scanner;

public class Bacus{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double writtenWork = 0.2;
        final double performanceTask = 0.5;
        final double exam = 0.3;
        final double passingGrade = 75;
        
        System.out.print("What is your name? : ");
        String name = input.nextLine();
        System.out.print("What is your WW average? : ");
        double wwAverage = input.nextDouble();
        System.out.print("What is your PT average? : ");
        double ptAverage = input.nextDouble();
        
        double wwCalculated = writtenWork * (wwAverage / 100);
        double ptCalculated = performanceTask * (ptAverage / 100);
        
        // grade before exam
        double partialGrade = (wwCalculated + ptCalculated) * 100;
        //exam score needed
        double examscoreNeeded = (passingGrade - partialGrade) / exam;
        // perfect exam
        double examPerfect = exam * (100/100);
        double possibleHighestGrade = (wwCalculated + ptCalculated + examPerfect) * 100;
        
        System.out.println("- - - - - REPORT CARD - - - - -");
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", wwAverage);
        System.out.printf("Performance Task: %.2f%n", ptAverage);
        System.out.printf("Grade Before Exam: %.2f%n", partialGrade);
        System.out.printf("Exam Score Needed: %.2f%n", examscoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", possibleHighestGrade);
        System.out.println("- - - - - - - - - - - - - - - -");
        
        input.close();
    }
}
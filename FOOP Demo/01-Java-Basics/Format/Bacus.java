/*
Bacus, Joannie Melle M.
12 - Bobola
10/13/26
*/

public class Bacus{
    public static void main(String[] args){
        String mountainName = "Mount Apo";
        int height = 2954;
        float feetConversion = 3.28084f;
        double heightFeet = height * feetConversion;
        
        System.out.println("- - Mount Apo Details - -");
        System.out.printf("Mountain: %s%n", mountainName);
        System.out.printf("Height: %d meters %n", height);
        System.out.printf("Height in feet: %.2f%n", heightFeet);
        System.out.println("- - - - - - - - - - - - -");
    }
}
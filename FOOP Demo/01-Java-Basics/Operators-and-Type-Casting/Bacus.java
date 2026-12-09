/*
Bacus, Joannie Melle M.
12 - Bobola
10/12/26
*/

public class Bacus {
    public static void main (String[] args){
        int runtime = 4000;
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        int hours = runtime / 3600; // 60*60
        int minutes = (runtime % 3600) / 60;
        int seconds = runtime % 60;
        System.out.println(runtime + " seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        
        double average = (double) (85 + 90 + 78) / 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        System.out.println("Is 4000 even? " + (runtime%2 == 0));
        
    }
}
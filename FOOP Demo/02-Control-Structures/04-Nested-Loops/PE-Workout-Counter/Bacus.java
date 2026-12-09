import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        
        System.out.printf("Exercise: %s%n", name);
        int totalReps = 0;
        for (int set=1; set <= sets; set++) {
            System.out.printf("Set %d: ", set);
            for (int rep=1; rep <= reps; rep++) {
                System.out.printf("%d ", rep);
                totalReps++;
            }
            System.out.println();
        }
        System.out.printf("Total Reps: %d", totalReps);
        
        
        sc.close();
    }
}
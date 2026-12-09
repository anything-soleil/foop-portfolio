import java.util.Scanner;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int minFloor = sc.nextInt();
        int maxFloor = sc.nextInt();
        int units = sc.nextInt();
        
        int totalUnits = 0;
        for (int floor=minFloor; floor <= maxFloor; floor++) {
            if (floor == 13) continue;
            System.out.printf("Floor %d: ", floor);
            for (int unit=1; unit <= units; unit++){
                int unitNumber = floor * 100 + unit;
                System.out.printf("%d ", unitNumber);
                totalUnits++;
            }
            System.out.println();
        }
        System.out.printf("Total Units: %d", totalUnits);
        
        sc.close();
    }
}
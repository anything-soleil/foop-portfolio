import java.util.Scanner;
// import java.util.Student;
// import Student.java;

public class Bacus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student stude = new Student();
        stude.setName("Zus Coffee");
        stude.setAge(18);
        stude.setSection("Bobola");
        stude.setGradeLevel(12);
        stude.showProfile();
        
        // System.out.printf("Name: %s%n Age: %d%n Section: %s%n Grade Level: %d%n", 
        // stude.getName(), stude.getAge(), stude.getSection(), stude.getGradeLevel());

        // Constructor with parameters = object 2
        Student stude2 = new Student("Fria Aife Plemios Maturan", 18, "Calungsod", 12);
        stude2.showProfile();
        Student stude3 = new Student("Tanley the Tudent Aaw", 18, "Bobola", 12);
        stude3.showProfile();
        

        sc.close();
    }
}
public class Student {
    private String name;
    private int age;
    private String section;
    private int gradeLevel;

    // constructor
    public Student(String name, int age, String section, int gradeLevel) {
        this.name = name;
        this.age = age;
        this.section = section;
        this.gradeLevel = gradeLevel;
    }

    // empty parameters
    public Student() {}

    // public void/datatype (method name)

    // Setters
    // since set name lng, use void
    public void setName(String name) {
        this.name = name; // this. = always pointing to the attribute, used if parameter name is the same
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void setGradeLevel(int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }


    // Getters
    public String getName() { // no parameter
        return name; // can have this. too
    }

    public int getAge() { // no parameter
        return age;
    }

    public String getSection() { // no parameter
        return section;
    }

    public int getGradeLevel() { // no parameter
        return gradeLevel;
    }

    public void showProfile() {
        System.out.printf("%s%n%d%n%s%n%d%n", name, age, section, gradeLevel);
        System.out.println("***********************");
    }
}
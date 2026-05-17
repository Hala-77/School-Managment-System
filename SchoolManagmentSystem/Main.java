package SchoolManagmentSystem;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Stacey", 20, 12);
        Teacher t1 = new Teacher("Mr.John", 40, "Maths");

        System.out.println("---- Student ----");
        s1.display();
        s1.rules();

        System.out.println("\n---- Teacher ----");
        t1.display();

        System.out.println("\n---- Static Method Hiding ----");
        Person.type();
        Student.type();
    }
}
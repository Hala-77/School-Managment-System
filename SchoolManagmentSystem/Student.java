package SchoolManagmentSystem;


public class Student extends Person { 
    int grade;

    public Student(String name, int age, int grade) {
        super(name, age); 
        this.grade = grade;
    }

    @Override
    public void display() {
        super.display();  
        System.out.println("Grade: " + grade);
    }

    public static void type() {
        System.out.println("I am a Student");
    }
}
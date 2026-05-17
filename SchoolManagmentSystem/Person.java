package SchoolManagmentSystem;

public class Person {
    protected String name; 
    protected int age;

    public Person(String name, int age) {
        this.name = name;  
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public final void rules() {
        System.out.println("Follow school rules!");
    }

    public static void type() {
        System.out.println("I am a Person");
    }
}

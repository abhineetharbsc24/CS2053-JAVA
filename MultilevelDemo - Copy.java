// Superclass
class Person {
    String name;
    int age;

    // Constructor for Person
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to show person details
    void showPersonDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// Subclass
class Student extends Person {
    int studentId;
    String course;

    // Constructor for Student that calls the superclass constructor
    Student(String name, int age, int studentId, String course) {
        super(name, age); // Calls the Person constructor
        this.studentId = studentId;
        this.course = course;
    }

    // Method to show all student details
    void showStudentDetails() {
        super.showPersonDetails(); // Call method from Person
        System.out.println("Student ID: " + studentId + ", Course: " + course);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Creating a Student object
        Student s1 = new Student("Alice", 20, 101, "Computer Science");
        s1.showStudentDetails();
    }
}

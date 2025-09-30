class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void show() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class GraduateStudent extends Student {
    String thesis;

    GraduateStudent(String n, int a, String t) {
        super(n, a);
        thesis = t;
    }

    void show() {
        super.show();
        System.out.println("Thesis: " + thesis);
    }
}

public class Main {
    public static void main(String[] args) {
        GraduateStudent gs = new GraduateStudent("Aarav", 24, "AI in Education");
        gs.show();
    }
} 

mass SimpleInheritance {
    
}
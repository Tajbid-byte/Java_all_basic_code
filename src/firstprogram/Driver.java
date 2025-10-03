package firstprogram;
import java.util.Scanner;
class Student {
    String name, id;
    double cgpa;
    
    Student(String name, String id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("CGPA: " + cgpa);
    }
}

public class Driver {
    public static void main(String[] args) {
        Student st = new Student("Tajbid", "1352", 3.75);

        st.display();
    }
}

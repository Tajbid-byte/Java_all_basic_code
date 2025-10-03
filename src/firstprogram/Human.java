package firstprogram;
class University {
    public String name;
    public String location;
    int numberOfSecurity;

    University(String name, String location, int numberOfSecurity) {
        this.name = name;
        this.location = location;
        this.numberOfSecurity = numberOfSecurity;
    }
}

class DIU extends University {
    public String faculty;
    public String dept;
    public Employee emp;

    DIU(String name, String location, int numberOfSecurity, String faculty, String dept) {
        super(name, location, numberOfSecurity);
        this.faculty = faculty;
        this.dept = dept;
    }
}

class Employee {
    int employeeID;
    int salary;

    Employee(int employeeID, int salary) {
        this.employeeID = employeeID;
        this.salary = salary;
    }

    int getSalary() {
        return salary;
    }
}

interface Research {
    void publish();
}
class Professor extends Employee implements Research {
    int bonus;

    Professor(int employeeID, int salary, int bonus) {
        super(employeeID, salary);
        this.bonus = bonus;
    }

    void setBonus(int bonus) {
        this.bonus = bonus;
    }

    @Override
    public void publish() {
        System.out.println("Professor published a research paper.");
    }
}

public class Human {
    public static void main(String[] args) {
        University university = new University("Daffodil International University", "Dhaka, Bangladesh", 50);
        DIU diu = new DIU(university.name, university.location, university.numberOfSecurity, "Computer Science", "CSE");
        Employee employee = new Employee(1352, 50000);
        Professor professor = new Professor(1385, 60000, 10000);
        diu.emp = employee;

        System.out.println("Professor salary: " + professor.getSalary());
        professor.setBonus(20000);
        professor.publish();
    }
}

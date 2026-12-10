class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

public class Q14_EmployeeManager {
    public static void main(String[] args) {
        Manager m = new Manager("Rahul", 50000, 10000);
        m.display();
    }
}

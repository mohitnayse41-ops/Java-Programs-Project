interface Payroll {
    void calculateSalary();
}

class PermanentEmployee implements Payroll {
    public void calculateSalary() {
        System.out.println("Permanent Salary = 30000");
    }
}

class ContractEmployee implements Payroll {
    public void calculateSalary() {
        System.out.println("Contract Salary = 20000");
    }
}

class PartTimeEmployee implements Payroll {
    public void calculateSalary() {
        System.out.println("Part-Time Salary = 10000");
    }
}

public class Q22_EmployeePayroll {
    public static void main(String[] args) {
        Payroll p;

        p = new PermanentEmployee();
        p.calculateSalary();

        p = new ContractEmployee();
        p.calculateSalary();

        p = new PartTimeEmployee();
        p.calculateSalary();
    }
}

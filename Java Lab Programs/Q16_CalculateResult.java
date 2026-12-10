interface CalculateResult {
    void calculate();
}

class Student implements CalculateResult {
    int m1 = 85, m2 = 90, m3 = 80;

    public void calculate() {
        int total = m1 + m2 + m3;
        double percentage = total / 3.0;

        System.out.println("Total = " + total);
        System.out.println("Percentage = " + percentage);
    }
}

public class Q16_CalculateResult {
    public static void main(String[] args) {
        Student s = new Student();
        s.calculate();
    }
}

class Distance {
    int feet, inches;

    Distance(int f, int i) {
        feet = f;
        inches = i;
    }

    void convert() {
        double cm = (feet * 12 + inches) * 2.54;
        System.out.println("Distance in cm = " + cm);
    }
}

public class Q15_Distance {
    public static void main(String[] args) {
        Distance d = new Distance(5, 6);
        d.convert();
    }
}

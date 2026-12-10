//Design a class Sum that accepts a number and calculates the sum of its digits.
import java.util.Scanner;

class Sum {
    private int number;

    // Constructor accepts the number
    Sum(int number) {
        this.number = number;
    }

    // Calculates the sum of digits
    int calculate() {
        int n = Math.abs(number);   // handles negative numbers
        int sum = 0;

        while (n > 0) {
            sum += n % 10;   // extract last digit and add
            n /= 10;         // remove last digit
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Sum s = new Sum(num);
        System.out.println("Sum of digits = " + s.calculate());

        sc.close();
    }
}
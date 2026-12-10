//Design a class Factorial to calculate the factorial of a given number.
import java.util.Scanner;

class Factorial {
    private int number;

    // Constructor accepts the number
    Factorial(int number) {
        this.number = number;
    }

    // Calculates the factorial
    long calculate() {
        long fact = 1;

        for (int i = 1; i <= number; i++) {
            fact *= i;   // multiply fact by each number from 1 to n
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            Factorial f = new Factorial(num);
            System.out.println("Factorial of " + num + " = " + f.calculate());
        }

        sc.close();
    }
}
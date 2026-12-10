//Input a five digit number and display its last and first digits.
import java.util.Scanner;

class FirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a five digit number: ");
        int num = sc.nextInt();

        if (num < 10000 || num > 99999) {
            System.out.println("Please enter a valid five digit number.");
        } else {
            int last = num % 10;        // remainder when divided by 10
            int first = num / 10000;    // integer division by 10000

            System.out.println("First digit = " + first);
            System.out.println("Last digit = " + last);
        }

        sc.close();
    }
}
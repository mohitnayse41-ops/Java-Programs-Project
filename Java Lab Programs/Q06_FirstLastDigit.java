import java.util.Scanner;

public class Q06_FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a five-digit number: ");
        int num = sc.nextInt();

        int first = num / 10000;
        int last = num % 10;

        System.out.println("First digit = " + first);
        System.out.println("Last digit = " + last);

        sc.close();
    }
}

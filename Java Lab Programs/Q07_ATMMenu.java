import java.util.Scanner;

public class Q07_ATMMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Balance: Rs. 5000");
                break;
            case 2:
                System.out.println("Deposit selected");
                break;
            case 3:
                System.out.println("Withdraw selected");
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}

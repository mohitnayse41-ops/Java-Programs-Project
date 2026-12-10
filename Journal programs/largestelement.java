//Find the largest element in an array.
import java.util.Scanner;

class LargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = arr[0];   // assume first element is the largest

        for (int i = 1; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];   // update if a bigger element is found
            }
        }

        System.out.println("Largest element = " + largest);

        sc.close();
    }
}
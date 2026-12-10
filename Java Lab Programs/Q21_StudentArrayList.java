import java.util.ArrayList;
import java.util.Scanner;

public class Q21_StudentArrayList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        students.add("Rahul");
        students.add("Amit");
        students.add("Neha");

        System.out.println("Students: " + students);

        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        if (students.contains(name))
            System.out.println("Student found");
        else
            System.out.println("Student not found");

        students.remove("Amit");
        students.add("Rohit");

        System.out.println("Updated list: " + students);
        sc.close();
    }
}

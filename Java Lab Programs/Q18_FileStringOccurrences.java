import java.io.*;
import java.util.Scanner;

public class Q18_FileStringOccurrences {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string to search: ");
        String word = sc.nextLine();

        BufferedReader br = new BufferedReader(
            new FileReader("Myfile.txt"));

        String line;
        int count = 0;

        while ((line = br.readLine()) != null) {
            count += line.split(word, -1).length - 1;
        }

        br.close();
        System.out.println("Occurrences = " + count);
    }
}

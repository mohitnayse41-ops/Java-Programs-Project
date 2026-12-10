import java.io.*;

public class Q25_EmployeeFileManagement {
    public static void main(String[] args) throws Exception {

        FileOutputStream fout = new FileOutputStream("employee.txt");
        String data = "101 Rahul IT 30000";

        fout.write(data.getBytes());
        fout.close();

        FileInputStream fin = new FileInputStream("employee.txt");

        int ch;
        while ((ch = fin.read()) != -1) {
            System.out.print((char) ch);
        }

        fin.close();
    }
}

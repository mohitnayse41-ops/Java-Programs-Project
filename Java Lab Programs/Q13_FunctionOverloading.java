public class Q13_FunctionOverloading {
    static void swap(int a, int b) {
        System.out.println("Integer: " + b + " " + a);
    }

    static void swap(double a, double b) {
        System.out.println("Float: " + b + " " + a);
    }

    static void swap(char a, char b) {
        System.out.println("Character: " + b + " " + a);
    }

    public static void main(String[] args) {
        swap(10, 20);
        swap(1.5, 2.5);
        swap('A', 'B');
    }
}

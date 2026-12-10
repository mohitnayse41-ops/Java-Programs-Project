public class Q20_GenericMaximum {

    static <T extends Comparable<T>> T findMaximum(T a, T b, T c) {
        T max = a;

        if (b.compareTo(max) > 0)
            max = b;

        if (c.compareTo(max) > 0)
            max = c;

        return max;
    }

    public static void main(String[] args) {
        System.out.println(findMaximum(10, 50, 30));
        System.out.println(findMaximum(10.5, 25.7, 15.2));
        System.out.println(findMaximum("Apple", "Orange", "Banana"));
    }
}

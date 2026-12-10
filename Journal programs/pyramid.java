//Display the following pattern (pyramid 1 / 2 1 2 / 3 2 1 2 3 / 4 3 2 1 2 3 4).
class Pattern {
    public static void main(String[] args) {
        int rows = 4;

        for (int i = 1; i <= rows; i++) {

            // print leading spaces
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }

            // print decreasing numbers: i down to 1
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // print increasing numbers: 2 up to i
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}
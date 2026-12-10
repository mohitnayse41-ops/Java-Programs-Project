class NoBallException extends Exception {
    NoBallException(String msg) {
        super(msg);
    }
}

public class Q17_NoBallException {
    public static void main(String[] args) {
        try {
            int runs = -1;

            if (runs < 0)
                throw new NoBallException("Invalid run");

            System.out.println("Runs = " + runs);
        } catch (NoBallException e) {
            System.out.println(e.getMessage());
        }
    }
}

class InvalidLoginException extends Exception {
    InvalidLoginException(String msg) {
        super(msg);
    }
}

public class Q24_LoginException {
    public static void main(String[] args) {
        String username = "admin";
        String password = "1234";

        try {
            if (!username.equals("admin") || !password.equals("1234"))
                throw new InvalidLoginException("Invalid Login");

            System.out.println("Login Successful");
        } catch (InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
    }
}

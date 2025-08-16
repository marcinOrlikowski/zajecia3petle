import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 7
        checkPassword();
        /**
         * Output:
         * Enter password:
         * 123
         * Wrong password, try again
         * Enter password:
         * java123
         * Logged in
         */
    }

    private static void checkPassword() {
        Scanner sc = new Scanner(System.in);
        boolean isValid = false;
        String password = "java123";
        String input;
        do {
            System.out.println("Enter password:");
            input = sc.nextLine();
            if (input.equals(password)) {
                isValid = true;
                System.out.println("Logged in");
            } else {
                System.out.println("Wrong password, try again");
            }
        } while (!isValid);
    }
}
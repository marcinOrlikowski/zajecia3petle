import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 13
        login();
        /**
         * Output:
         * Enter username
         * 123
         * Enter password
         * 321
         * Try again
         * Enter username
         * marcin
         * Enter password
         * java123
         * Logged in
         */
    }

    private static void login() {
        Scanner sc = new Scanner(System.in);
        String user = "marcin";
        String password = "java123";
        boolean logged = false;
        final int MAX_LOGGING_ATTEMPTS = 3;
        int currentAttempt = 0;

        do {
            System.out.println("Enter username");
            String userInput = sc.nextLine();
            System.out.println("Enter password");
            String passwordInput = sc.nextLine();
            if (userInput.equals(user) && passwordInput.equals(password)) {
                logged = true;
            } else {
                currentAttempt++;
            }
            if (currentAttempt == MAX_LOGGING_ATTEMPTS) {
                System.out.println("Account blocked");
                break;
            }
            System.out.println((logged) ? "Logged in" : "Try again");

        } while (!logged);

    }
}
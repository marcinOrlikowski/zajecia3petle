import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 15
        factorial();
        /**
         * Output:
         * Enter factorial
         * 5
         * Factorial of 5 is: 120
         */
    }

    private static void factorial() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter factorial");
        int n = sc.nextInt();
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + n + " is: " + factorial);
        sc.close();
    }
}
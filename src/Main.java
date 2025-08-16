import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 8
        positiveNumbers();
        /**
         * Enter number greater than 0
         * -5
         * Entered: -5
         * Enter number greater than 0
         * -100
         * Entered: -100
         * Enter number greater than 0
         * 50
         * Entered: 50
         */
    }

    private static void positiveNumbers() {
        Scanner sc = new Scanner(System.in);
        int i = 5;
        do {
            System.out.println("Enter number greater than 0");
            i = sc.nextInt();
            System.out.println("Entered: " + i);
        } while (i <= 0);

    }
}
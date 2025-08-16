import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 4
        reversedPrintNumbers();
        /**
         * Output:
         * 10
         * 9
         * 8
         * 7
         * 6
         * 5
         * 4
         * 3
         * 2
         * 1
         */
    }

    private static void reversedPrintNumbers() {
        for (int i = 10; i > 0 ; i--) {
            System.out.println(i);
        }
    }
}
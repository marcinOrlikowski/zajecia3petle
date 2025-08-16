import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 1
        printNumbers();
        /**
         * Output:
         * 1
         * 2
         * 3
         * 4
         * 5
         * 6
         * 7
         * 8
         * 9
         * 10
         */
    }

    private static void printNumbers() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i + 1);
        }

    }
}
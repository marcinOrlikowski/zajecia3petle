import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 14
        dividedByThreeOrFive();
        /**
         * Output:
         * Enter start of range
         * 10
         * Enter end of range
         * 20
         * 10
         * 12
         * 15
         * 18
         */
    }

    private static void dividedByThreeOrFive() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start of range");
        int start = sc.nextInt();
        System.out.println("Enter end of range");
        int end = sc.nextInt();
        for (int i = start; i < end; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
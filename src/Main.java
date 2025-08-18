import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 17
        power();
        /**
         * Output:
         * Enter number
         * -5
         * Enter power
         * 3
         * -5 to 3 power is -125
         */
    }

    private static void power() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int x = sc.nextInt();
        System.out.println("Enter power");
        int y = sc.nextInt();
        int result = 1;
        for (int i = 0; i < y; i++) {
            result *= x;
        }
        System.out.println(x + " to " + y + " power is " + result);
        sc.close();
    }
}
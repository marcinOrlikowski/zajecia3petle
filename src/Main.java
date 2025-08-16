import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 10
        dividedBySeven();
        /**
         * Output:
         * Enter number
         * 21
         * Number greater than 21 divided by 7 is 28
         */
    }

    private static void dividedBySeven() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        for (int i = n + 1; i < (n*2); i++) {
            if (i % 7 == 0){
                System.out.println("Number greater than " + n + " divided by 7 is " + i);
                break;
            }
        }
    }
}
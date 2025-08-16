import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 3
        sum();
        /**
         * Output:
         * Up to what number should numbers be summed
         * 100
         * Sum is 5050
         */
    }

    private static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Up to what number should numbers be summed");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum is " + sum);
    }

}
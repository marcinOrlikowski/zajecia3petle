import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //zadanie 2
        evenNumbers();
        /**
         * Output:
         * Up to what number should even numbers be written?
         * 20
         * 0
         * 2
         * 4
         * 6
         * 8
         * 10
         * 12
         * 14
         * 16
         * 18
         * 20
         */
    }

    private static void evenNumbers() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Up to what number should even numbers be written?");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0){
                System.out.println(i);
            }
        }

    }
}
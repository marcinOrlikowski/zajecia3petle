import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 16
        digitsCounter();
        /**
         * Output:
         * Enter positive number
         * 100
         * Entered number has: 3 digits
         */
    }

    private static void digitsCounter() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter positive number");
        int i = sc.nextInt();
        if (i > 0) {
            int counter = 0;
            int comparator = 1;
            while (comparator <= i){
                comparator *= 10;
                counter++;
            }
            System.out.println("Entered number has: " + counter + " digits");
        } else {
            System.out.println("Entered number is not positive");
        }
        sc.close();
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 6
        printNumbersWithWhileLoop();
        /**
         * Output:
         * Enter how many numbers to print:
         * 5
         * 5
         * 4
         * 3
         * 2
         * 1
         * 0
         */
    }

    private static void printNumbersWithWhileLoop() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers to print:");
        int i = sc.nextInt();
        while (i >= 0){
            System.out.println(i);
            i--;
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 18
        biggestNumber();
        /**
         * Output:
         * Enter number (enter 0 to exit)
         * 5
         * Enter number (enter 0 to exit)
         * 15
         * Enter number (enter 0 to exit)
         * 30
         * Enter number (enter 0 to exit)
         * 0
         * Biggest number of all entered is: 30
         */
    }

    private static void biggestNumber() {
        Scanner sc = new Scanner(System.in);
        int biggest = 0;
        boolean exit = false;
        do {
            System.out.println("Enter number (enter 0 to exit)");
            int i = sc.nextInt();
            if (i == 0){
                exit = true;
            } else if (i > biggest) {
                biggest = i;
            }
        } while (!exit);
        System.out.println("Biggest number of all entered is: " + biggest);
        sc.close();
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 20
        stringReverse();
        /**
         * Output:
         * Enter sentence to reverse:
         * ala ma kota
         * Reversed sentence:
         * atok am ala
         */
    }

    private static void stringReverse() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sentence to reverse:");
        String s = sc.nextLine();
        System.out.println("Reversed sentence:");
        for (int i = 0; i < s.length(); i++) {
            System.out.print(s.charAt((s.length() - i - 1)));
        }
        sc.close();
    }
}
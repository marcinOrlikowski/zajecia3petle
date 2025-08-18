import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 11
        skipEven();
    }

    private static void skipEven() {
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0){
                continue;
            }
            else {
                System.out.println(i);
            }
        }
    }
}
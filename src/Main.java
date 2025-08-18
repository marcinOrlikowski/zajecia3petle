import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 12
        sumPositive();
    }

    private static void sumPositive() {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            System.out.println("Enter positive number or enter 0 to exit");
            n = sc.nextInt();
            if (n < 0){
                continue;
            } else if (n == 0){
                break;
            }
            sum += n;
        }
        System.out.println("Sum: " + sum);
        }

    }

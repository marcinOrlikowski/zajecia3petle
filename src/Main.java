import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task 19
        averageGrade();
    }

    private static void averageGrade() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of grades");
        int gradesNumber = sc.nextInt();
        double sum = 0;
        double result;
        for (int i = 0; i < gradesNumber; i++) {
            System.out.println("Enter grade");
            double grade = sc.nextDouble();
            if (grade < 1 || grade > 6)
            {
                System.err.println("Invalid grade! - try again");
                i--;
            } else {
                sum += grade;
            }
        }
        result = sum / gradesNumber;
        System.out.printf("Average of grades is: %.2f", result);
        sc.close();
    }
}
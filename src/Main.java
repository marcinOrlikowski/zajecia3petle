import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //task5
        firstApperanceOfLetter();
        /**
         * Output:
         * Enter sentence:
         * dfghaba
         * Letter a is at 5 place
         */
    }

    private static void firstApperanceOfLetter() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sentence:");
        String s = sc.nextLine();
        char searchedLetter = 'a';
        boolean found = false;
        int index = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == searchedLetter) {
                found = true;
                index = i;
                break;
            }
        }

        if (found) {
            System.out.println("Letter " + searchedLetter + " is at " + (index + 1) + " place");
        }
            else {
                System.out.println("In typed sentence there is no " + searchedLetter);
            }
        }
    }

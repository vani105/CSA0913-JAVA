import java.util.Scanner;

public class CharacterCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int upperCount = 0;
        int lowerCount = 0;
        int numberCount = 0;

        System.out.println("Enter * to exit...");

        while (true) {
            System.out.print("Enter any character: ");
            char ch = sc.next().charAt(0);

            // Sentinel value to stop
            if (ch == '*') {
                break;
            }

            // Classification logic
            if (Character.isUpperCase(ch)) {
                upperCount++;
            } else if (Character.isLowerCase(ch)) {
                lowerCount++;
            } else if (Character.isDigit(ch)) {
                numberCount++;
            }
        }

        // Final Output
        System.out.println("Total count of lower case: " + lowerCount);
        System.out.println("Total count of upper case: " + upperCount);
        System.out.println("Total count of numbers = " + numberCount);

        sc.close();
    }
}
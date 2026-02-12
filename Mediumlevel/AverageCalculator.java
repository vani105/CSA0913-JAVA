import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double posSum = 0, negSum = 0;
        int posCount = 0, negCount = 0;

        System.out.println("Enter -1 to exit...");

        while (true) {
            System.out.print("Enter the number: ");
            int num = sc.nextInt();

            // Sentinel value to stop the program
            if (num == -1) {
                break;
            }

            if (num > 0) {
                posSum += num;
                posCount++;
            } else if (num < 0) {
                // Note: -1 is already handled by the break, 
                // so other negatives fall here
                negSum += num;
                negCount++;
            }
        }

        // Calculate and display averages
        if (negCount > 0) {
            System.out.println("The average of negative numbers is: " + (negSum / negCount));
        } else {
            System.out.println("No negative numbers were entered.");
        }

        if (posCount > 0) {
            System.out.println("The average of positive numbers is : " + (posSum / posCount));
        } else {
            System.out.println("No positive numbers were entered.");
        }

        sc.close();
    }
}
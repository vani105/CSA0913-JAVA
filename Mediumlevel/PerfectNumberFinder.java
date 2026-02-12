import java.util.Scanner;

public class PerfectNumberFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("N = ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        
        int n = sc.nextInt();
        int count = 0;
        long number = 2; // Starting check from 2

        System.out.print("First " + n + " perfect numbers are: ");

        while (count < n) {
            if (isPerfect(number)) {
                System.out.print(number + (count < n - 1 ? " , " : ""));
                count++;
            }
            number++;
        }
        System.out.println();
        sc.close();
    }

    // Method to check if a number is perfect
    public static boolean isPerfect(long num) {
        long sum = 1; // 1 is always a proper divisor
        for (long i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                if (i * i != num) {
                    sum += i + (num / i);
                } else {
                    sum += i;
                }
            }
        }
        return sum == num && num != 1;
    }
}
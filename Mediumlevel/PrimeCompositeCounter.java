import java.util.Scanner;

public class PrimeCompositeCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int primeCount = 0;
        int compositeCount = 0;

        System.out.println("Enter the numbers (type any non-integer or a negative number to stop):");

        while (scanner.hasNextInt()) {
            int num = scanner.nextInt();
            
            if (num <= 1) {
                // 1 and below are neither prime nor composite
                continue; 
            }

            if (isPrime(num)) {
                primeCount++;
            } else {
                compositeCount++;
            }
        }

        System.out.println("Composite number: " + compositeCount);
        System.out.println("Prime number: " + primeCount);
        
        scanner.close();
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
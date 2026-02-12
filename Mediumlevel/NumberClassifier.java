import java.util.Scanner;

public class NumberClassifier {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int primes = 0, composites = 0;

        System.out.println("Enter the numbers (type any letter to finish):");
        while (input.hasNextInt()) {
            int val = input.nextInt();
            if (val > 1) {
                if (checkPrime(val)) primes++;
                else composites++;
            }
        }
        System.out.println("Composite number:" + composites);
        System.out.println("Prime number:" + primes);
    }

    static boolean checkPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
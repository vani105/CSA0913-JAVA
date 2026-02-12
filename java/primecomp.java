import java.util.Scanner;

class PrimeComp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = sc.nextInt(); // first number = how many inputs
        int primeCount = 0;
        int compositeCount = 0;

        for (int i = 0; i < count; i++) {
            int n = sc.nextInt();
            if (n > 1) {
                if (isPrime(n)) {
                    primeCount++;
                } else {
                    compositeCount++;
                }
            }
        }

        System.out.println("Composite number:" + compositeCount);
        System.out.println("Prime number:" + primeCount);
    }

    private static boolean isPrime(int n) {
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

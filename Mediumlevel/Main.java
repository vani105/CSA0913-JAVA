import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Sample Input
        int[] elements = {14, 16, 87, 36, 25, 89, 34};
        int m = 1; // Mth Maximum
        int n = 3; // Nth Minimum

        // 1. Sort the array in ascending order
        Arrays.sort(elements);
        // Sorted array: {14, 16, 25, 34, 36, 87, 89}

        int totalElements = elements.length;

        // 2. Find Mth Maximum (from the right side)
        int mthMax = elements[totalElements - m];

        // 3. Find Nth Minimum (from the left side)
        int nthMin = elements[n - 1];

        // 4. Calculate Sum and Difference
        int sum = mthMax + nthMin;
        int diff = mthMax - nthMin;

        // Output results
        System.out.println(m + "st Maximum Number = " + mthMax);
        System.out.println(n + "rd Minimum Number = " + nthMin);
        System.out.println("Sum = " + sum);
        System.out.println("Difference = " + diff);
    }
}
import java.util.*;

public class DuplicateRemover {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number of elements in array: ");
        int n = sc.nextInt();
        
        // LinkedHashSet automatically removes duplicates and keeps order
        Set<Integer> uniqueItems = new LinkedHashSet<>();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter element" + i + ": ");
            uniqueItems.add(sc.nextInt());
        }
        
        System.out.println("Non-duplicate items:");
        System.out.println(uniqueItems);
        
        sc.close();
    }
}
import java.util.Arrays;

public class Nlargest {
    public static void main(String[] args) {
        int[] list = {14, 67, 48, 23, 5, 62};
        int n = 4;

        Arrays.sort(list); // Sorts to: {5, 14, 23, 48, 62, 67}
        
        // Formula: index = length - n
        int result = list[list.length - n];

        System.out.println(n + "th Largest number: " + result);
    }
    
}

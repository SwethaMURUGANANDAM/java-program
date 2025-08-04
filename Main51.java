import java.util.ArrayList;
import java.util.Collections;

public class Main51 {
    void reverseInGroups(ArrayList<Long> arr, int k) {
        int n = arr.size();

        // Reverse elements in groups of size k
        for (int i = 0; i < n; i += k) {
            int right = Math.min(i + k, n); // Ensuring we stay within bounds

            // Reverse sublist from i to right (exclusive)
            Collections.reverse(arr.subList(i, right));
        }
    }

    public static void main(String[] args) {
        long[] arr = {1, 2, 3, 4, 5}; // Using a primitive array

        // Convert to ArrayList using for-each loop
        ArrayList<Long> number = new ArrayList<>();
        for (long num : arr) {
            number.add(num); // Using for-each loop to copy elements
        }

        int k = 3;
        Main51 obj = new Main51();
        obj.reverseInGroups(number, k);

        System.out.println(number); // Expected Output: [3, 2, 1, 5, 4]
    }
}


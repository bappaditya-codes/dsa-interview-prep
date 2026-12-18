
import java.util.*;

public class MissingDuplicate {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3, 5};

        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                System.out.println("Duplicate: " + num);
            }
        }

        for (int i = 1; i <= 5; i++) {
            if (!seen.contains(i)) {
                System.out.println("Missing: " + i);
            }
        }
    }
}


import java.util.*;

public class FirstRepeating {

    public static int findFirstRepeating(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (set.contains(arr[i])) {
                return arr[i];
            }
            set.add(arr[i]);
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        System.out.println(findFirstRepeating(arr));
    }
}

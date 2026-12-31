
import java.util.*;

public class SubarraySum {

    public static int countSubarrays(int[] arr, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : arr) {

            sum += num;

            int remaining = sum - k;

            count += map.getOrDefault(remaining, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, -2, 5};

        int k = 5;

        System.out.println(countSubarrays(arr, k));
    }
}


import java.util.*;

public class MaximumProduct {
    public static void main(String[] args) {

        int[] arr = {-10, -20, 5, 2, 8};

        Arrays.sort(arr);

        int n = arr.length;

        int product = Math.max(
            arr[0] * arr[1],
            arr[n - 1] * arr[n - 2]
        );

        System.out.println(product);
    }
}

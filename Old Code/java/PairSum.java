
import java.util.*;

public class PairSum {
    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15, 3, 6};
        int target = 9;

        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {

            int complement = target - num;

            if (seen.contains(complement)) {
                System.out.println(
                    complement + " + " + num + " = " + target
                );
            }

            seen.add(num);
        }
    }
}

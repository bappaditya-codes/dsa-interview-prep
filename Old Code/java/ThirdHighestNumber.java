import java.util.*;

public class ThirdHighestNumber {
    public static void main(String[] args) {
        int[] arr = {10, 40, 30, 50, 20, 50};

        Integer result = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElse(null);

        System.out.println("Third Highest: " + result);
    }
}

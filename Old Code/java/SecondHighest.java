
import java.util.*;
import java.util.stream.*;

public class SecondHighest {
    public static void main(String[] args) {

        List<Integer> numbers =
            Arrays.asList(10, 20, 30, 40, 50, 50);

        Integer secondHighest = numbers.stream()
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst()
            .orElse(null);

        System.out.println("Second Highest: " + secondHighest);
    }
}

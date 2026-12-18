
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopFrequentNumbers {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5
        );

        numbers.stream()
            .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            ))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Long>
                comparingByValue().reversed())
            .limit(3)
            .forEach(System.out::println);
    }
}

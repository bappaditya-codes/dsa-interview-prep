
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstUniqueWord {
    public static void main(String[] args) {

        String sentence = "java spring java docker spring aws";

        String result = Arrays.stream(sentence.split("\\s+"))
            .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
            ))
            .entrySet()
            .stream()
            .filter(e -> e.getValue() == 1)
            .map(Map.Entry::getKey)
            .findFirst()
            .orElse(null);

        System.out.println(result);
    }
}

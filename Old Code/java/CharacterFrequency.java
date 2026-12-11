
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class CharacterFrequency {
    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Long> frequency = str.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            ));

        frequency.forEach((key, value) ->
            System.out.println(key + " = " + value)
        );
    }
}

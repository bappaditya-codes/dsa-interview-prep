import java.util.*;
import java.util.stream.*;

public class DuplicateElement {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(
            1, 2, 3, 2, 4, 5, 1, 6
        );

        Set<Integer> duplicates = list.stream()
            .filter(i -> Collections.frequency(list, i) > 1)
            .collect(Collectors.toSet());

        System.out.println(duplicates);
    }
}

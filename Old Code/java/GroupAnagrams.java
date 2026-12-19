
import java.util.*;
import java.util.stream.*;

public class GroupAnagrams {
    public static void main(String[] args) {

        List<String> words = Arrays.asList(
            "eat", "tea", "tan", "ate", "nat", "bat"
        );

        Map<String, List<String>> result =
            words.stream().collect(Collectors.groupingBy(word -> {

                char[] chars = word.toCharArray();
                Arrays.sort(chars);

                return new String(chars);
            }));

        System.out.println(result.values());
    }
}

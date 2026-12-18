
import java.util.*;

public class LongestUniqueSubstr {
    public static void main(String[] args) {

        String str = "abcabcbb";

        int start = 0;
        int maxLength = 0;
        int maxStart = 0;

        Map<Character, Integer> map = new HashMap<>();

        for (int end = 0; end < str.length(); end++) {

            char ch = str.charAt(end);

            if (map.containsKey(ch) && map.get(ch) >= start) {
                start = map.get(ch) + 1;
            }

            map.put(ch, end);

            if (end - start + 1 > maxLength) {
                maxLength = end - start + 1;
                maxStart = start;
            }
        }

        System.out.println(
            str.substring(maxStart, maxStart + maxLength)
        );

        System.out.println("Length: " + maxLength);
    }
}

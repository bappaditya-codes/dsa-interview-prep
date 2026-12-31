
import java.util.*;

public class LongestSubstr {

    public static int longestUnique(String str) {
        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < str.length(); right++) {

           char ch = str.charAt(right);
            if (map.containsKey(ch)) {
                left = Math.max(left, map.get(ch) + 1);
            }

            map.put(ch, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String str = "abcabcbb";

        System.out.println(longestUnique(str));
    }
}


public class LongestPalindromeSubstring {

    public static void main(String[] args) {

        String str = "babad";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            String odd = expand(str, i, i);
            String even = expand(str, i, i + 1);

            String current =
                odd.length() > even.length() ? odd : even;

            if (current.length() > result.length()) {
                result = current;
            }
        }

        System.out.println(result);
    }

    static String expand(String s, int left, int right) {

        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return s.substring(left + 1, right);
    }
}

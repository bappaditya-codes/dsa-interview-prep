
import java.util.*;

public class LogicForge {

    // 1. Missing and Repeating Number
    static int[] missingAndRepeating(int[] arr) {
        int n = arr.length;
        int[] result = new int[2];

        for (int num : arr) {
            int index = Math.abs(num) - 1;

            if (arr[index] < 0) {
                result[1] = Math.abs(num);
            } else {
                arr[index] = -arr[index];
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                result[0] = i + 1;
            }
        }

        return result;
    }

    // 2. Longest Consecutive Sequence
    static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) set.add(num);

        int longest = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (current != Integer.MAX_VALUE
                        && set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    // 3. Trapping Rain Water
    static int trapRainWater(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }

        return water;
    }

    // 4. Minimum Window Substring
    static String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";

        Map<Character, Integer> map = new HashMap<>();

        for (char c : t.toCharArray()) {
            map.merge(c, 1, Integer::sum);
        }

        int left = 0;
        int required = t.length();
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (map.containsKey(c)) {
                if (map.get(c) > 0) required--;
                map.put(c, map.get(c) - 1);
            }

            while (required == 0) {
                int length = right - left + 1;

                if (length < minLength) {
                    minLength = length;
                    start = left;
                }

                char leftChar = s.charAt(left++);

                if (map.containsKey(leftChar)) {
                    map.put(leftChar, map.get(leftChar) + 1);

                    if (map.get(leftChar) > 0) required++;
                }
            }
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLength);
    }

    // 5. Largest Rectangle in Histogram
    static int largestRectangle(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];

            while (!stack.isEmpty()
                    && heights[stack.peek()] > current) {

                int height = heights[stack.pop()];

                int width = stack.isEmpty()
                        ? i
                        : i - stack.peek() - 1;

                maxArea = Math.max(maxArea, height * width);
            }

            if (i < heights.length) stack.push(i);
        }

        return maxArea;
    }

    // 6. Longest Increasing Subsequence
    static int longestIncreasingSubsequence(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {
            int left = 0;
            int right = size;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;

            if (left == size) size++;
        }

        return size;
    }

    // 7. Next Greater Element
    static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        Arrays.fill(result, -1);

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty()
                    && nums[i] > nums[stack.peek()]) {
                result[stack.pop()] = nums[i];
            }

            stack.push(i);
        }

        return result;
    }

    // 8. Coin Change
    static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(
                            dp[i],
                            dp[i - coin] + 1
                    );
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    // 9. Edit Distance
    static int editDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (word1.charAt(i - 1)
                        == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j], dp[i][j - 1])
                    );
                }
            }
        }

        return dp[m][n];
    }
    static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> map = new LinkedHashMap<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars);

            map.computeIfAbsent(
                    key, k -> new ArrayList<>()
            ).add(word);
        }

        return new ArrayList<>(map.values());
    }

    // Main Method
    public static void main(String[] args) {

        System.out.println("===== LOGIC FORGE | JAVA 21 DSA =====");

        int[] sequence = {100, 4, 200, 1, 3, 2};
        System.out.println(
                "Longest Consecutive: " +
                longestConsecutive(sequence)
        );

        int[] rain = {4, 2, 0, 3, 2, 5};
        System.out.println(
                "Trapped Rain Water: " +
                trapRainWater(rain)
        );

        System.out.println(
                "Minimum Window: " +
                minWindow("ADOBECODEBANC", "ABC")
        );

        int[] histogram = {2, 1, 5, 6, 2, 3};
        System.out.println(
                "Largest Rectangle: " +
                largestRectangle(histogram)
        );

        int[] lis = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(
                "Longest Increasing Subsequence: " +
                longestIncreasingSubsequence(lis)
        );

        int[] next = {4, 5, 2, 25};
        System.out.println(
                "Next Greater Elements: " +
                Arrays.toString(nextGreaterElement(next))
        );

        int[] coins = {1, 2, 5};
        System.out.println(
                "Minimum Coins: " + coinChange(coins, 11)
        );

        System.out.println(
                "Edit Distance: " + editDistance("horse", "ros")
        );

        String[] words = {
                "eat", "tea", "tan", "ate", "nat", "bat"
        };

        System.out.println(
                "Group Anagrams: " + groupAnagrams(words)
        );

        int[] missing = {1, 2, 2, 4, 5};

        // Use a copy because the algorithm modifies its input.
        int[] result = missingAndRepeating(missing.clone());

        System.out.println(
                "Missing Number: " + result[0]
                + ", Repeating Number: " + result[1]
        );
    }
}

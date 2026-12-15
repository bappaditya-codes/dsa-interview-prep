public class PrefixSumDetective {

    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        int target = 2;

        System.out.println(countSubarrays(nums, target));
    }

    static int countSubarrays(int[] nums, int k) {
        java.util.Map<Integer, Integer> map =
                new java.util.HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;

            count += map.getOrDefault(sum - k, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}

class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum  = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum < Math.abs(target)) {
            return 0;
        }
        if ((sum + target) % 2 == 1) {
            return 0;
        }
        int capacity = (sum + target) / 2;
        int n = nums.length;
        int[] dp = new int[capacity + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int i = capacity; i >= num; i--) {
                dp[i] = dp[i] + dp[i - num];
            }
        }

        return dp[capacity];
    }
}
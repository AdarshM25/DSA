import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {

                long currCost =
                    preNums[i] * (preCost[i] - preCost[j])
                    + (long) k * (preCost[n] - preCost[j]);

                dp[i] = Math.min(dp[i], dp[j] + currCost);
            }
        }

        return dp[n];
    }
}
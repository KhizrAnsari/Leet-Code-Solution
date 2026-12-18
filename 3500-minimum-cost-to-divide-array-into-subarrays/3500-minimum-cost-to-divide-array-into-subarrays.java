class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {
                long curr = preNums[i] * 
                            (preCost[i] - preCost[j]);

                long extra = (long) k * 
                             (preCost[n] - preCost[j]);

                dp[i] = Math.min(dp[i], dp[j] + curr + extra);
            }
        }

        return dp[n];
    }
}
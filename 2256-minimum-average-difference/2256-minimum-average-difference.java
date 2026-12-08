class Solution {
    public int minimumAverageDifference(int[] nums) {
        long p_cur = 0;
        int n = nums.length;
        long total = 0;
        long res = Long.MAX_VALUE;
        int idx = -1;

        for (int num : nums) {
            total += num;
        }

        for (int i = 0; i < n; i++) {
            p_cur += nums[i];

            long rest = (i == n - 1)
                ? 0
                : (total - p_cur) / (n - i - 1);

            long avg_diff = Math.abs(p_cur / (i + 1) - rest);

            if (avg_diff < res) {
                res = avg_diff;
                idx = i;
            }

            if (res == 0) {
                return idx;
            }
        }

        return idx;
    }
}
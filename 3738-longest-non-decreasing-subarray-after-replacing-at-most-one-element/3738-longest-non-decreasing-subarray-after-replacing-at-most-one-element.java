class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        if (n <= 2) return n;

        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;

        // Build non-decreasing lengths from left
        for (int i = 1; i < n; i++) {
            L[i] = nums[i] >= nums[i - 1]
                    ? L[i - 1] + 1 : 1;
        }

        R[n - 1] = 1;

        // Build non-decreasing lengths from right
        for (int i = n - 2; i >= 0; i--) {
            R[i] = nums[i] <= nums[i + 1]
                    ? R[i + 1] + 1 : 1;
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // Existing valid subarray
            ans = Math.max(ans, L[i]);

            // Extend from left
            if (i > 0)
                ans = Math.max(ans, L[i - 1] + 1);

            // Extend from right
            if (i < n - 1)
                ans = Math.max(ans, R[i + 1] + 1);

            // Connect both sides using one modification
            if (i > 0 && i < n - 1
                    && nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    L[i - 1] + 1 + R[i + 1]);
            }
        }

        return ans;
    }
}
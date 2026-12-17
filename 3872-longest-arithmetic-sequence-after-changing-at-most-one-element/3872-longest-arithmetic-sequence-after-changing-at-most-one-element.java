class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        

        // ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                L[i] = L[i - 1] + 1;
            else
                L[i] = 2; // seq breaks and the len will be always 2
        }

        //  starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) 
                R[i] = R[i + 1] + 1;
            else 
                R[i] = 2; // same : always 2 when seq breaks
        }

        // check for L and R expand
        int maxLen = 2;
        for (int i = 0; i < n; i++) {
            if (i > 0) maxLen = Math.max(maxLen, L[i - 1] + 1);
            if (i < n - 1) maxLen = Math.max(maxLen, R[i + 1] + 1);
        }

        for (int i = 1; i < n - 1; i++) {
            int len = nums[i + 1] - nums[i - 1];
            if (len % 2 != 0) continue;
            
            int d = len / 2, left = 1, right = 1;

            if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) 
                left = L[i - 1];
            
            if (i < n - 2 && nums[i + 2] - nums[i + 1] == d) 
                right = R[i + 1];

            maxLen = Math.max(maxLen, left + 1 + right);
            
        }

        return maxLen;
    }
}
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] L = new int[n];
        int[] R = new int[n];

        // 1. Longest arithmetic subarray ending at index i
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }

        // 2. Longest arithmetic subarray starting at index i
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        // 3. Evaluate modifying at most one element
        int ans = Math.max(R[1] + 1, L[n - 2] + 1); // modifying index 0 or n - 1

        for (int i = 1; i < n - 1; i++) {
            // Extend only left or only right
            ans = Math.max(ans, Math.max(L[i - 1] + 1, R[i + 1] + 1));

            // Bridge left and right through index i
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;
                int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}
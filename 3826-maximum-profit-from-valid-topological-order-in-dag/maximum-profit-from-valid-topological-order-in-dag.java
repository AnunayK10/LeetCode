class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // prereq[v] holds the bitmask of all nodes that must come before v
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            int currentProfit = dp[mask];
            if (currentProfit == -1) {
                continue; // Unreachable state (violates topological order)
            }

            // 1-based position for the next node to be added
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Check if v is not yet in mask AND all prerequisites of v are in mask
                if ((mask & (1 << v)) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    int nextProfit = currentProfit + score[v] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
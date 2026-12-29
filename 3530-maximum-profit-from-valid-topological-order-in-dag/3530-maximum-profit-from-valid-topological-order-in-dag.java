class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MIN_VALUE);

        int[] prerequisites = new int[n];

        // Store prerequisites for every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Skip already processed nodes
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & prerequisites[v]) == prerequisites[v]) {

                    int newMask = mask | (1 << v);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[v] * position
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
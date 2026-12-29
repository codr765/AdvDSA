import java.util.Arrays;

public class LC3530 {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        int[] indegree = new int[n];

        for (int[] edge : edges) {
            indegree[edge[1]] |= (1 << edge[0]);
        }

        int[] dp = new int[total];

        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((indegree[i] & mask) == indegree[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + (int) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}
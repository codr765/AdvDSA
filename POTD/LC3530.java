import java.util.Arrays;

public class LC3530 {
    public long maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        int[] indegree = new int[n];

        for (int[] edge : edges) {
            indegree[edge[1]] |= (1 << edge[0]);
        }

        long[] dp = new long[total];

        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((indegree[i] & mask) == indegree[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}
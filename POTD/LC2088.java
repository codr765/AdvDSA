public class LC2088 {
     public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                    ) ;

                    ans += dp[i][j] - 1;
                }
            }
        }

        dp = new int[m][n];

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                    );

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
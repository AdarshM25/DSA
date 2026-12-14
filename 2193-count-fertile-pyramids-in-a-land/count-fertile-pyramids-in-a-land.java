class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;

        int[][] dp = new int[m][n];

        // Count normal pyramids (bottom to top)
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];

                if (grid[i][j] == 1 && i < m - 1
                    && j > 0 && j < n - 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1],
                                 dp[i + 1][j + 1])
                    );

                    ans += dp[i][j] - 1;
                }
            }
        }

        // Count inverse pyramids (top to bottom)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];

                if (grid[i][j] == 1 && i > 0
                    && j > 0 && j < n - 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j],
                        Math.min(dp[i - 1][j - 1],
                                 dp[i - 1][j + 1])
                    );

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
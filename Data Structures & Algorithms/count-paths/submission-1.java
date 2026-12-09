class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        for (int i = 0; i < m + n; i++) {
            for (int r = 0; r <= i && r < m; r++) {
                int c = i - r;
                if (c < 0 || c >= n) {
                    continue;
                }
                if (r - 1 >= 0) {
                    dp[r][c] += dp[r - 1][c];
                }
                if (c - 1 >= 0) {
                    dp[r][c] += dp[r][c - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}

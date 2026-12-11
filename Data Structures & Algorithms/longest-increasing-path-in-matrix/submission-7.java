class Solution {
    private int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };
    private int[][] matrix;
    private int[][] dp;
    private int m;
    private int n;

    public int longestIncreasingPath(int[][] matrix) {
        this.matrix = matrix;
        m = matrix.length;
        n = matrix[0].length;
        dp = new int[m][n];

        int result = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                result = Math.max(result, dfs(r, c));
            }
        }

        return result;
    }

    private int dfs(int r, int c) {
        if (dp[r][c] != 0) {
            return dp[r][c];
        }

        int maxLength = 1;

        for (int[] dir : directions) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                continue;
            }

            if (matrix[nr][nc] <= matrix[r][c]) {
                continue;
            }

            maxLength = Math.max(maxLength, 1 + dfs(nr, nc));
        }

        dp[r][c] = maxLength;
        return maxLength;
    }
}
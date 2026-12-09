class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();

        if (m == 0 || n == 0) {
            return 0;
        }

        int[][] dp = new int[m][n];

        int first2 = text2.charAt(0);
        for (int i = 0; i < m; i++) {
            char c = text1.charAt(i);
            if (c == first2) {
                dp[i][0] = 1;
            } else if (i - 1 >= 0 && dp[i - 1][0] == 1) {
                dp[i][0] = 1;
            }
        }
        int first1 = text1.charAt(0);
        for (int i = 0; i < n; i++) {
            char c = text2.charAt(i);
            if (c == first1) {
                dp[0][i] = 1;
            } else if (i - 1 >= 0 && dp[0][i - 1] == 1) {
                dp[0][i] = 1;
            }
        }

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (text1.charAt(r) == text2.charAt(c)) {
                    dp[r][c] = dp[r - 1][c - 1] + 1;
                } else {
                    dp[r][c] = Math.max(dp[r - 1][c], dp[r][c - 1]);
                }
            }
        }

        return dp[m - 1][n - 1];
    }
}


class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        // Count normal pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    int left = (j > 0) ? dp[i + 1 < m ? i + 1 : i][j - 1] : 0;
                    int mid = (i + 1 < m) ? dp[i + 1][j] : 0;
                    int right = (j + 1 < n && i + 1 < m)
                            ? dp[i + 1][j + 1] : 0;

                    if (i == m - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(left,
                                Math.min(mid, right));
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        // Reset DP array
        dp = new int[m][n];

        // Count inverse pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    if (i == 0) {
                        dp[i][j] = 1;
                    } else {
                        int left = (j > 0) ? dp[i - 1][j - 1] : 0;
                        int mid = dp[i - 1][j];
                        int right = (j + 1 < n) ? dp[i - 1][j + 1] : 0;

                        dp[i][j] = 1 + Math.min(left,
                                Math.min(mid, right));
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}

class Solution {

    int m, n;
    int[][][] dp;
    public int cherryPickup(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        dp = new int[m][n][n];


        for (int[][] layer : dp) {
            for (int[] row : layer) {
                Arrays.fill(row, -1);
            }
        }

        return solve(0, 0, n - 1, grid);

    }

    public int solve(int row, int col1, int col2, int[][] grid){
        if (col1 < 0 || col1 >= n || col2 < 0 || col2 >= n) {
            return 0;
        }

        if (dp[row][col1][col2] != -1) {
            return dp[row][col1][col2];
        }

        int cherries = grid[row][col1];

        if (col1 != col2) {
            cherries += grid[row][col2];
        }

        if (row == m - 1) {
            return dp[row][col1][col2] = cherries;
        }


        int maxCherries = 0;

        for (int d1 = -1; d1 <= 1; d1++) {
            for (int d2 = -1; d2 <= 1; d2++) {

                int nextCol1 = col1 + d1;
                int nextCol2 = col2 + d2;

                maxCherries = Math.max(
                    maxCherries,
                    solve(row + 1, nextCol1, nextCol2, grid)
                );
            }
        }

        return dp[row][col1][col2] = cherries + maxCherries;

    }
}
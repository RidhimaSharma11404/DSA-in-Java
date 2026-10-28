class Solution {
    public boolean satisfiesConditions(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        if (chk1(grid, n, m) && chk2(grid, n, m)) {
            return true;
        }
        return false;
    }

    public boolean chk1(int[][] grid, int n, int m) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] != grid[i + 1][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean chk2(int[][] grid, int n, int m) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m - 1; j++) {
                if (grid[i][j] == grid[i][j + 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}
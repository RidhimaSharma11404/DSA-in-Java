class Solution {
    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        Queue<int[]> q = new LinkedList<>();

        int[][] directions = {
            {0, -1},
            {-1, 0},
            {0, 1},
            {1, 0}
        };

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == '1') {

                    count++;

                    grid[r][c] = '0';

                    q.offer(new int[]{r, c});

                    while (!q.isEmpty()) {

                        int[] curr = q.poll();

                        int row = curr[0];
                        int col = curr[1];

                        for (int[] dir : directions) {

                            int nr = row + dir[0];
                            int nc = col + dir[1];

                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                grid[nr][nc] == '1') {

                                grid[nr][nc] = '0';

                                q.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}
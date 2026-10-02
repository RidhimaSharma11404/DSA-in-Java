class Solution {
    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtrack(0, board, ans);

        return ans;
    }

    public void backtrack(int row, char[][] board,
                          List<List<String>> ans) {

        // all rows completed
        if (row == board.length) {

            List<String> current = new ArrayList<>();

            for (char[] r : board) {
                current.add(new String(r));
            }

            ans.add(current);
            return;
        }

        // try every column
        for (int col = 0; col < board.length; col++) {

            if (!isSafe(board, row, col)) {
                continue;
            }

            // choose
            board[row][col] = 'Q';

            // explore next row
            backtrack(row + 1, board, ans);

            // undo
            board[row][col] = '.';
        }
    }

    public boolean isSafe(char[][] board, int row, int col) {

        // column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0;
             i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < board.length;
             i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }
}
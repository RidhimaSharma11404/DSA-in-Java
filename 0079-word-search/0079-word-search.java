class Solution {
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(solve(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
        
    }
    public boolean solve(char[][] board, String word,int r,int c,int index){
        if (r < 0 || r >= board.length ||
            c < 0 || c >= board[0].length) {
            return false;
        }
        if (board[r][c] != word.charAt(index)) {
            return false;
        }

        // complete word
        if (index == word.length() - 1) {
            return true;
        }

        // mark visited
        char temp = board[r][c];
        board[r][c] = '#';

        // 4 directions
        boolean found =
            solve(board, word, r + 1, c, index + 1) ||
            solve(board, word, r - 1, c, index + 1) ||
            solve(board, word, r, c + 1, index + 1) ||
            solve(board, word, r, c - 1, index + 1);

        // undo
        board[r][c] = temp;

        return found;
    }
}
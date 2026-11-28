class Solution {
    public void solve(char[][] board) {
        boolean[][] vis = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == 'O') {
                dfs(board, vis, i, 0);
            }

            if (board[i][board[0].length - 1] == 'O') {
                dfs(board, vis, i, board[0].length - 1);
            }
        }

        for (int i = 0; i < board[0].length; i++) {
            if (board[0][i] == 'O') {
                dfs(board, vis, 0, i);
            }

            if (board[board.length - 1][i] == 'O') {
                dfs(board, vis, board.length - 1, i);
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'O' && !vis[i][j]) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    void dfs(char[][] board, boolean[][] vis, int i, int j) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] == 'X' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;
        dfs(board, vis, i + 1, j);
        dfs(board, vis, i - 1, j);
        dfs(board, vis, i, j + 1);
        dfs(board, vis, i, j - 1);
    }
}
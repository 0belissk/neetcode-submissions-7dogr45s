class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();

        char[][] board = new char[n][n];

        // Fill board with dots
        for (int row = 0; row < n; row++) {
            Arrays.fill(board[row], '.');
        }

        dfs(0, n, board, result);

        return result;
    }

    private void dfs(int row, int n, char[][] board,
                     List<List<String>> result) {

        // Base case: all queens placed
        if (row == n) {
            List<String> solution = new ArrayList<>();

            for (char[] r : board) {
                solution.add(new String(r));
            }

            result.add(solution);
            return;
        }

        // Try placing a queen in each column
        for (int col = 0; col < n; col++) {

            if (isValid(board, row, col, n)) {

                // Place queen
                board[row][col] = 'Q';

                // Move to next row
                dfs(row + 1, n, board, result);

                // Backtrack
                board[row][col] = '.';
            }
        }
    }

    private boolean isValid(char[][] board, int row, int col, int n) {

        // Check vertical (above)
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check top-left diagonal
        for (int i = 1; row - i >= 0 && col - i >= 0; i++) {
            if (board[row - i][col - i] == 'Q') {
                return false;
            }
        }

        // Check top-right diagonal
        for (int i = 1; row - i >= 0 && col + i < n; i++) {
            if (board[row - i][col + i] == 'Q') {
                return false;
            }
        }

        return true;
    }
}
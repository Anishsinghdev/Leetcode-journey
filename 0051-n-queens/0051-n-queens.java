class Solution {
    public static boolean isSafeToPlace(char[][] board, int n, int rowIndex, int colIndex) {
        // 1. Check horizontal row (left side)
        int r = rowIndex;
        int c = colIndex;
        while (c >= 0) {
            if (board[r][c] == 'Q') {
                return false;
            }
            c--;
        }

        // 2. Check upper-left diagonal
        r = rowIndex;
        c = colIndex;
        while (r >= 0 && c >= 0) {
            if (board[r][c] == 'Q') {
                return false;
            }
            r--;
            c--;
        }

        // 3. Check lower-left diagonal
        r = rowIndex;
        c = colIndex;
        while (r < n && c >= 0) {
            if (board[r][c] == 'Q') {
                return false;
            }
            r++;
            c--;
        }

        return true;
    }

    public static void solve(char[][] board, int n, int colIndex, List<List<String>> ans) {
        // Base case: all columns are filled
        if (colIndex >= n) {
            List<String> temp = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        // Try placing a queen in every row of the current column
        for (int rowIndex = 0; rowIndex < n; rowIndex++) {
            if (isSafeToPlace(board, n, rowIndex, colIndex)) {
                board[rowIndex][colIndex] = 'Q';
                solve(board, n, colIndex + 1, ans);
                // Backtracking
                board[rowIndex][colIndex] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        int colIndex = 0;
        List<List<String>> ans = new ArrayList<>();
        solve(board, n, colIndex, ans);
        return ans;
    }
}

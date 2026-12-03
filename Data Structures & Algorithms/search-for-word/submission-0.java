class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (dfs(board, row, col, 0, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, int row, int col, int index, String word) {
        if (index == word.length()) {
            return true;
        }

        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length
            || board[row][col] != word.charAt(index) || board[row][col] == '#') {
            return false;
        }

        board[row][col] = '#';
        boolean res = dfs(board, row + 1, col, index + 1, word)
            || dfs(board, row - 1, col, index + 1, word)
            || dfs(board, row, col + 1, index + 1, word)
            || dfs(board, row, col - 1, index + 1, word);
        board[row][col] = word.charAt(index);

        return res;
    }
}

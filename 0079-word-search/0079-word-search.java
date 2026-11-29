class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;

        // Pruning 1: board must contain enough of each letter
        int[] count = new int[128];
        for (char[] row : board) {
            for (char c : row) count[c]++;
        }
        for (char c : word.toCharArray()) {
            if (--count[c] < 0) return false;
        }

        // Pruning 2: start from the rarer end of the word
        // (fewer starting points means fewer DFS branches)
        int[] freq = new int[128];
        for (char[] row : board) {
            for (char c : row) freq[c]++;
        }
        if (freq[word.charAt(0)] > freq[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }

        char[] w = word.toCharArray();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, w, i, j, 0)) return true;
            }
        }
        return false;
    }
    private boolean dfs(char[][] board, char[] w, int i, int j, int k) {
        if (k == w.length) return true;

        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length
                || board[i][j] != w[k]) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#'; // mark as visited

        boolean found = dfs(board, w, i + 1, j, k + 1)
                     || dfs(board, w, i - 1, j, k + 1)
                     || dfs(board, w, i, j - 1, k + 1)
                     || dfs(board, w, i, j - 1, k + 1);

        board[i][j] = temp; // un-choose (backtrack)
        return found;
    }

}
import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        int[] queenCol = new int[n]; // queenCol[row] = column of the queen in that row

        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n + 1]; // "/" diagonals: row + col
        boolean[] diag2 = new boolean[2 * n + 1]; // "\" diagonals: row - col + (n - 1)

        backtrack(0, n, queenCol, cols, diag1, diag2, result);
        return result;
    }

    private void backtrack(int row, int n, int[] queenCol,
            boolean[] cols, boolean[] diag1, boolean[] diag2,
            List<List<String>> result) {
        if (row == n) {
            result.add(buildBoard(queenCol, n));
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row + col;
            int d2 = row - col + (n - 1);

            if (cols[col] || diag1[d1] || diag2[d2])
                continue; // attacked

            // choose
            queenCol[row] = col;
            cols[col] = diag1[d1] = diag2[d2] = true;

            // explore
            backtrack(row + 1, n, queenCol, cols, diag1, diag2, result);

            // un-choose
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }

    private List<String> buildBoard(int[] queenCol, int n) {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[queenCol[r]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }
}
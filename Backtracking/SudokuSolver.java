public class SudokuSolver {
    // Empty cells must contain 0. The input board is modified if solvable.
    public static boolean solve(int[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != 0) continue;
                for (int num = 1; num <= 9; num++) {
                    if (isSafe(board, r, c, num)) {
                        board[r][c] = num;
                        if (solve(board)) return true;
                        board[r][c] = 0; // backtrack
                    }
                }
                return false;
            }
        }
        return true;
    }

    private static boolean isSafe(int[][] b, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (b[row][i] == num || b[i][col] == num) return false;
        }
        int sr = (row / 3) * 3, sc = (col / 3) * 3;
        for (int r = sr; r < sr + 3; r++)
            for (int c = sc; c < sc + 3; c++)
                if (b[r][c] == num) return false;
        return true;
    }

    public static void main(String[] args) {
        int[][] board = {
            {3,0,6,5,0,8,4,0,0},
            {5,2,0,0,0,0,0,0,0},
            {0,8,7,0,0,0,0,3,1},
            {0,0,3,0,1,0,0,8,0},
            {9,0,0,8,6,3,0,0,5},
            {0,5,0,0,9,0,6,0,0},
            {1,3,0,0,0,0,2,5,0},
            {0,0,0,0,0,0,0,7,4},
            {0,0,5,2,0,6,3,0,0}
        };
        if (solve(board)) {
            for (int[] row : board) {
                for (int x : row) System.out.print(x + " ");
                System.out.println();
            }
        } else System.out.println("No solution");
    }
}

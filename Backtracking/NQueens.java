import java.util.ArrayList;
import java.util.List;

public class NQueens {
    private int n;
    private int[] queenCol;
    private boolean[] cols, diag1, diag2;
    private boolean[][] forbidden;
    private List<List<String>> solutions;

    public List<List<String>> solveAll(int n, boolean[][] forbiddenSquares) {
        if (n <= 0) throw new IllegalArgumentException("N must be positive");
        this.n = n;
        this.forbidden = forbiddenSquares;
        queenCol = new int[n];
        cols = new boolean[n];
        diag1 = new boolean[2 * n - 1]; // row - col + n - 1
        diag2 = new boolean[2 * n - 1]; // row + col
        solutions = new ArrayList<>();
        place(0);
        return solutions;
    }

    public List<String> solveOne(int n) {
        List<List<String>> all = solveAll(n, null);
        return all.isEmpty() ? new ArrayList<>() : all.get(0);
    }

    private void place(int row) {
        if (row == n) {
            solutions.add(buildBoard());
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1, d2 = row + col;
            if ((forbidden != null && forbidden[row][col]) ||
                cols[col] || diag1[d1] || diag2[d2]) continue;

            queenCol[row] = col;
            cols[col] = diag1[d1] = diag2[d2] = true;
            place(row + 1);
            cols[col] = diag1[d1] = diag2[d2] = false; // backtrack
        }
    }

    private List<String> buildBoard() {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] row = new char[n];
            java.util.Arrays.fill(row, '.');
            row[queenCol[r]] = 'Q';
            board.add(new String(row));
        }
        return board;
    }

    public static void main(String[] args) {
        NQueens solver = new NQueens();
        List<List<String>> answers = solver.solveAll(4, null);
        System.out.println("Number of solutions: " + answers.size()); // 2
        for (String row : answers.get(0)) System.out.println(row);

        // Forbidden-square example: true means that square cannot contain a queen.
        boolean[][] blocked = new boolean[4][4];
        blocked[0][0] = true;
        System.out.println("With forbidden square: " +
            solver.solveAll(4, blocked).size() + " solutions");
    }
}

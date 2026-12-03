import java.util.ArrayList;
import java.util.List;

public class RatInMaze {
    // 1 = open cell, 0 = blocked. Finds one path from top-left to bottom-right.
    public static boolean solve(int[][] maze) {
        int n = maze.length, m = maze[0].length;
        boolean[][] visited = new boolean[n][m];
        List<String> path = new ArrayList<>();
        if (!search(maze, 0, 0, visited, path)) {
            System.out.println("No path");
            return false;
        }
        System.out.println(path);
        return true;
    }

    private static boolean search(int[][] a, int r, int c, boolean[][] seen,
                                  List<String> path) {
        int n = a.length, m = a[0].length;
        if (r < 0 || c < 0 || r >= n || c >= m ||
            a[r][c] == 0 || seen[r][c]) return false;

        seen[r][c] = true;
        path.add("(" + r + "," + c + ")");
        if (r == n - 1 && c == m - 1) return true;

        int[] dr = {1, 0, -1, 0}, dc = {0, 1, 0, -1};
        for (int k = 0; k < 4; k++) {
            if (search(a, r + dr[k], c + dc[k], seen, path)) return true;
        }

        path.remove(path.size() - 1);
        seen[r][c] = false; // backtrack
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };
        solve(maze);
    }
}

import java.util.ArrayList;
import java.util.List;

public class WordSearch8Directions {
    private static final int[] DR = {-1,-1,-1,0,0,1,1,1};
    private static final int[] DC = {-1,0,1,-1,1,-1,0,1};

    // Finds every distinct path. A cell cannot be reused within one path.
    public static List<List<String>> findAll(char[][] grid, String word) {
        List<List<String>> result = new ArrayList<>();
        if (word == null || word.isEmpty()) return result;
        boolean[][] used = new boolean[grid.length][grid[0].length];
        List<String> path = new ArrayList<>();

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == word.charAt(0))
                    search(grid, word, 0, r, c, used, path, result);
            }
        }
        return result;
    }

    private static void search(char[][] g, String w, int index, int r, int c,
                               boolean[][] used, List<String> path,
                               List<List<String>> result) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length ||
            used[r][c] || g[r][c] != w.charAt(index)) return;

        used[r][c] = true;
        path.add("(" + r + "," + c + ")");

        if (index == w.length() - 1) {
            result.add(new ArrayList<>(path));
        } else {
            for (int k = 0; k < 8; k++)
                search(g, w, index + 1, r + DR[k], c + DC[k],
                       used, path, result);
        }

        path.remove(path.size() - 1);
        used[r][c] = false; // restore state for other paths
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'C','A','T','S'},
            {'O','R','E','A'},
            {'D','E','A','M'},
            {'E','L','L','S'}
        };
        List<List<String>> paths = findAll(grid, "DREAM");
        System.out.println("Paths found: " + paths.size());
        for (List<String> p : paths) System.out.println(p);
    }
}

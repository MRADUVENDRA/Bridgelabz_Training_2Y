import java.util.Arrays;

public class GraphColoring {
    // graph[i][j] is true when vertices i and j are adjacent.
    public static boolean colorGraph(boolean[][] graph, int colorCount) {
        int[] colors = new int[graph.length];
        if (!assign(graph, colorCount, 0, colors)) return false;
        System.out.println(Arrays.toString(colors)); // colors are numbered 1..colorCount
        return true;
    }

    private static boolean assign(boolean[][] g, int m, int vertex, int[] colors) {
        if (vertex == g.length) return true;

        for (int color = 1; color <= m; color++) {
            if (isSafe(g, vertex, color, colors)) {
                colors[vertex] = color;
                if (assign(g, m, vertex + 1, colors)) return true;
                colors[vertex] = 0; // backtrack
            }
        }
        return false;
    }

    private static boolean isSafe(boolean[][] g, int v, int color, int[] colors) {
        for (int i = 0; i < g.length; i++)
            if (g[v][i] && colors[i] == color) return false;
        return true;
    }

    public static void main(String[] args) {
        boolean[][] graph = {
            {false,true,true,true},
            {true,false,true,false},
            {true,true,false,true},
            {true,false,true,false}
        };
        System.out.println(colorGraph(graph, 3)); // true
    }
}

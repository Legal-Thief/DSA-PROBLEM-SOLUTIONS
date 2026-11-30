class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color, -1);
        for (int i = 0; i < graph.length; i++) {
            if (color[i] == -1) {
                if (!dfs(graph, color, i, 1)) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean dfs(int[][] graph, int[] color, int curr, int currColor) {
        color[curr] = currColor;

        for (int neighbour : graph[curr]) {

            if (color[neighbour] == -1) {
                if (!dfs(graph, color, neighbour, 1 - color[curr])) {
                    return false;
                }
            }

            if (color[neighbour] == color[curr]) {
                return false;
            }
        }

        return true;
    }
}
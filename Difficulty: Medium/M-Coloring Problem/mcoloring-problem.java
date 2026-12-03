class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        return colorVertex(0, adj, new int[adj.size()], m, 0);
    }

    private boolean colorVertex(int vertex, ArrayList<ArrayList<Integer>> adj,
                                int[] colors, int limit, int usedColors) {
        if (vertex == adj.size()) {
            return true;
        }

        int forbidden = 0;
        for (int neighbor : adj.get(vertex)) {
            if (neighbor == vertex) {
                return false;
            }
            if (colors[neighbor] != 0) {
                forbidden |= 1 << colors[neighbor];
            }
        }

        int lastColor = Math.min(limit, usedColors + 1);
        for (int color = 1; color <= lastColor; color++) {
            if ((forbidden & (1 << color)) != 0) {
                continue;
            }

            colors[vertex] = color;
            if (colorVertex(vertex + 1, adj, colors, limit, Math.max(usedColors, color))) {
                return true;
            }
            colors[vertex] = 0;
        }
        return false;
    }

}
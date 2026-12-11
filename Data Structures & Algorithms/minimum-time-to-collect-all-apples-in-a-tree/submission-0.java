class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        int[] order = new int[n];
        boolean[] seen = new boolean[n];
        int head = 0, tail = 0;
        order[tail++] = 0;
        seen[0] = true;
        while (head < tail) {                       // BFS from the root
            int u = order[head++];
            for (int v : g.get(u))
                if (!seen[v]) { seen[v] = true; parent[v] = u; order[tail++] = v; }
        }

        boolean[] need = new boolean[n];
        for (int i = 0; i < n; i++) need[i] = hasApple.get(i);
        int edgesUsed = 0;
        for (int i = n - 1; i > 0; i--) {           // leaves first
            int v = order[i];
            if (need[v]) { edgesUsed++; need[parent[v]] = true; }
        }
        return 2 * edgesUsed;                       // down and back
    }
}
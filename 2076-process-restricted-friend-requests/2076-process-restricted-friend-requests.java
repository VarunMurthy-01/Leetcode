class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans = new boolean[requests.length];

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int x = find(parent, r[0]);
                int y = find(parent, r[1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
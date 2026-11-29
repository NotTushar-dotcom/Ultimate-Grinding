class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int r1 = find(requests[i][0]);
            int r2 = find(requests[i][1]);

            if (r1 == r2) {
                ans[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int x = find(res[0]);
                int y = find(res[1]);

                if ((x == r1 && y == r2) || (x == r2 && y == r1)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(r1, r2);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return;

        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
    }
}
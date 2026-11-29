class Solution {
    int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int pu = find(requests[j][0]);
            int pv = find(requests[j][1]);

            // Already in the same friend group: always successful
            if (pu == pv) {
                result[j] = true;
                continue;
            }

            // Check whether merging the two groups breaks any restriction
            boolean ok = true;
            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);

                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[pu] = pv; // merge the two groups
                result[j] = true;
            }
        }

        return result;
    }
}
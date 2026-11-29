class Solution {
    
    class DSU {
    
        int[] parent;
        int[] size;

        DSU(int n) {
    
            parent = new int[n];
            size = new int[n];
    
            for (int i = 0; i < n; i++) {
    
                parent[i] = i;
                size[i] = 1;
            }
        }

        int findParent(int node) {
    
            if (parent[node] == node) {
    
                return node;
            }
    
            return parent[node] = findParent(parent[node]);
        }

        void union(int u, int v) {
    
            int pu = findParent(u);
            int pv = findParent(v);
    
            if (pu == pv) {
    
                return;
            }
    
            if (size[pu] > size[pv]) {
    
                size[pu] += size[pv];
                parent[pv] = pu;
            } else {
    
                size[pv] += size[pu];
                parent[pu] = pv;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
    
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
    
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = dsu.findParent(u);
            int pv = dsu.findParent(v);

            if (pu == pv) {
    
                ans[i] = true;
                continue;
            }

            boolean canMerge = true;
    
            for (int[] r : restrictions) {
    
                int rx = dsu.findParent(r[0]);
                int ry = dsu.findParent(r[1]);

                if ((rx == pu && ry == pv) || (rx == pv && ry == pu)) {
    
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
    
                ans[i] = true;
                dsu.union(pu, pv);
            } else {
    
                ans[i] = false;
            }
        }

        return ans;
    }
}
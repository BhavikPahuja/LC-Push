class DSU {

    int parent[];
    int size[];

    DSU(int n) {

        parent = new int[n + 1];
        size = new int[n + 1];

        for (int i=0; i<=n; i++) {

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

        if (size[pu] <= size[pv]) {

            parent[pu] = pv;
            size[pv] += size[pu];
        } else {

            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        DSU dsu = new DSU(n);

        for (List<Integer> p : pairs) {

            dsu.union(p.get(0), p.get(1));
        }

        Map<Integer, PriorityQueue<Character>> mpp = new HashMap<>();

        for (int i=0; i<n; i++) {

            int pi = dsu.findParent(i);

            if (!mpp.containsKey(pi)) {

                mpp.put(pi, new PriorityQueue<Character>());
            }

            mpp.get(pi).offer(s.charAt(i));
        }

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<n; i++) {

            int pi = dsu.findParent(i);

            char ch = mpp.get(pi).poll();

            sb.append(ch);
        }

        return sb.toString();
    }
}
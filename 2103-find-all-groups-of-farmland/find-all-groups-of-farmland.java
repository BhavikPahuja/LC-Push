class Solution {

    public int[][] findFarmland(int[][] land) {

        boolean visited[][] = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();
        
        for(int i=0; i<land.length; i++) {
        
            for(int j=0; j<land[0].length; j++) {
        
                if(!visited[i][j] && land[i][j] == 1) {
        
                    int ii = i;
                    int jj = j;
        
                    while(ii < land.length && land[ii][j] == 1) {
        
                        ii++;
                    }
        
                    while(jj < land[0].length && land[i][jj] == 1) {
        
                        jj++;
                    }
        
                    for(int v1=i; v1 < ii; v1++) {
        
                        for(int v2=j; v2 < jj; v2++) {
        
                            visited[v1][v2] = true;
                        }
                    }
        
                    ans.add(new int[]{i, j, ii-1, jj-1});
                }
            }
        }
        
        return ans.toArray(new int[ans.size()][]);
    }
}
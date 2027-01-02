class Solution {
    public void dfs(int[][] isConnected, boolean[] vis, int n, int i){
        vis[i] = true;
        for(int j=0; j<n; j++){
            if(isConnected[i][j]==1 && !vis[j]){
                dfs(isConnected, vis, n, j);
            }
        }
        return;
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int ans = 0;
        boolean[] vis = new boolean[n];
        for(int i=0; i<n; i++){
            if(!vis[i]){
                dfs(isConnected, vis, n, i);
                ans++;
            }
        }
        return ans;
    }
}
class Solution {
    static int a = -1;
    static int b = -1;
    public void dfs(int[][] land, boolean[][] vis, int i, int j){
        int n = land.length;
        int m = land[0].length;
        vis[i][j] = true;
        if(i>a || j>b){
            a = i;
            b = j;
        }
        if(j+1<m && land[i][j+1]==1 && !vis[i][j+1]) dfs(land,vis,i,j+1);
        if(i+1<n && land[i+1][j]==1 && !vis[i+1][j]) dfs(land,vis,i+1,j);
    }
    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = land.length;
        int m = land[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(land[i][j]==1 && !vis[i][j]){
                    a = i;
                    b = j;
                    dfs(land,vis,i,j);
                    List<Integer> res = new ArrayList<>();
                    res.add(i);
                    res.add(j);
                    res.add(a);
                    res.add(b);
                    ans.add(res);
                }
            }
        }
        int x = ans.size();
        int[][] answer = new int[x][4];
        for(int i=0; i<x; i++){
            answer[i][0] = ans.get(i).get(0);
            answer[i][1] = ans.get(i).get(1);
            answer[i][2] = ans.get(i).get(2);
            answer[i][3] = ans.get(i).get(3);
        }
        return answer;
    }
}
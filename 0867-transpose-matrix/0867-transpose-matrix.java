class Solution {
    public int[][] transpose(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] ans = new int[m][n];
        int x = 0;
        int y = 0;
        for(int i=0; i<m; i++){
            x = 0;
            for(int j=0; j<n; j++){
                ans[i][j] = matrix[x][y];
                x++;
            }
            y++;
        }
        return ans;
    }
}
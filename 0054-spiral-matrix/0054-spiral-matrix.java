class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        List<Integer> ans = new ArrayList<>();
        int i = 0;
        int j = 0;
        int row = 0;
        int col = 0;
        int count = 1;
        while(ans.size() < (n*m)){
            if(count==1){
                for(int x=col; x<m-j; x++){
                    ans.add(matrix[row][x]);
                }
                count++;
                col = m - j - 1;
            }else if(count==2){
                for(int x=row+1; x<n-i; x++){
                    ans.add(matrix[x][col]);
                }
                count++;
                row = n-i-1;
            }else if(count==3){
                for(int x=col-1; x>=j; x--){
                    ans.add(matrix[row][x]);
                }
                count++;
                col = j;
            }else if(count==4){
                for(int x=row-1; x>i; x--){
                    ans.add(matrix[x][col]);
                }
                count++;
                row = i;
            }else{
                i++;
                j++;
                row = i;
                col = j;
                count = 1;
            }
        }
        return ans;
    }
}
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = n-1;
        int in = n-1;
        int[] ans = new int[n];
        while(l<=r){
            int ls = nums[l]*nums[l];
            int rs = nums[r]*nums[r];
            if(ls>rs){
                ans[in] = ls;
                l++;
            }else{
                ans[in] = rs;
                r--;
            }
            in--;
        }
        return ans;
    }
}
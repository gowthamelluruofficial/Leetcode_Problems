class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int mx1 = Integer.MIN_VALUE;
        int mx2 = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            int val = Math.abs(nums[i]);
            if(val>mx1){
                mx2 = mx1;
                mx1 = val;
            }else if(val>mx2){
                mx2 = val;
            }
        }
        long ans = (long)mx1*mx2*100000;
        return ans;
    }
}
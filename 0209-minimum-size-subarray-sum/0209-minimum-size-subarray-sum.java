class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ans = Integer.MAX_VALUE;
        int n = nums.length;
        int l = 0;
        int sum = 0;
        for(int r=0; r<n; r++){
            sum += nums[r];
            while(sum >= target){
                ans = Math.min(ans,r-l+1);
                sum -= nums[l];
                l++;
            }
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
}
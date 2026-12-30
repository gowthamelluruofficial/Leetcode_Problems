class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        if(n==1) return dp[0];
        dp[1] = Math.max(nums[0],nums[1]);
        if(n==2) return dp[1];
        dp[2] = Math.max(nums[1],nums[0]+nums[2]);
        if(n==3) return dp[2];
        for(int i=3; i<n; i++){
            dp[i] = Math.max(nums[i]+dp[i-2],Math.max(dp[i-1],nums[i]+dp[i-3]));
        }
        return dp[n-1];
    }
}
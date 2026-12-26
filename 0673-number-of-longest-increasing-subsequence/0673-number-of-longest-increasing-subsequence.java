class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int[] cnt = new int[n];
        dp[0] = 1;
        int ans = 0;
        int mx = 1;
        cnt[0] = 1;
        for(int i=1; i<n; i++){
            ans = 0;
            for(int j=i-1; j>=0; j--){
                if(nums[i]>nums[j]){
                    ans = Math.max(ans,dp[j]);
                }
            }
            dp[i] = ans+1;
            int c = 0;
            for(int j=i-1; j>=0; j--){
                if(nums[i]>nums[j] && dp[i]==dp[j]+1){
                    c += cnt[j];
                }
            }
            cnt[i] = dp[i]==1?1:c;
            mx = Math.max(mx,dp[i]);
        }
        int count = 0;
        for(int i=0; i<n; i++){
            if(dp[i]==mx){
                count += cnt[i];
            }
        }
        return count;
    }
}
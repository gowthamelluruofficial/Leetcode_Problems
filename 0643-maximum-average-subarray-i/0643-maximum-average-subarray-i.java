class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double ans = Integer.MIN_VALUE;
        int n = nums.length;
        int l = 0;
        double sum = 0;
        for(int i=0; i<n; i++){
            sum += nums[i];
            if(i-l+1==k){
                ans = Math.max(ans,sum/k);
                sum -= nums[l];
                l++;
            }
        }
        return ans;
    }
}
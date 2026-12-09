class Solution {
    public int gcd(int a, int b){
        if(a==0) return b;
        return gcd(b%a,a);
    }
    public int findGCD(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int n = nums.length;
        for(int i=1; i<n; i++){
            max = Math.max(max,nums[i]);
            min = Math.min(min,nums[i]);
        }
        return gcd(min,max);
    }
}
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i:nums) sum += i;
        int og_sum = n*(n+1)/2;
        return og_sum-sum;
    }
}
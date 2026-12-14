class Solution {
    public void sortColors(int[] nums) {
        int c0 = 0;
        int c1 = 0;
        int n = nums.length;
        for(int i:nums){
            if(i==0) c0++;
            else if(i==1) c1++;
        }
        int i=0;
        for(i=0; i<c0; i++) nums[i] = 0;
        for(; i<c0+c1; i++) nums[i] = 1;
        for(; i<n; i++) nums[i] = 2;
    }
}
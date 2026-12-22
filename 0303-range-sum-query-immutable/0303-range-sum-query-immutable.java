class NumArray {
    int[] ans;
    public NumArray(int[] nums) {
        int n = nums.length;
        ans = new int[n];
        int val = 0;
        for(int i=0; i<n; i++){
            ans[i] = nums[i] + val;
            val = ans[i];
        }    
    }
    
    public int sumRange(int left, int right) {
        if(left==0) return ans[right];
        return ans[right] - ans[left-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
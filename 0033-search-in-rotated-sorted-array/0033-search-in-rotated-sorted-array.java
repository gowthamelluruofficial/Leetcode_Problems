class Solution {
    public int binarySearch(int[] nums, int l, int r, int t){
        while(l<=r){
            int m = l+(r-l)/2;
            if(nums[m]==t) return m;
            else if(nums[m]>t) r = m-1;
            else l = m+1;
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        int n = nums.length;
        int l = 0;
        int r = n-1;
        while(l<r){
            int m = l+(r-l)/2;
            if(nums[m]>nums[r]) l = m+1;
            else r = m;
        }
        int search1 = binarySearch(nums,0,l-1,target);
        int search2 = binarySearch(nums,l,n-1,target);
        if(search1 != -1) return search1;
        if(search2 != -1) return search2;
        return -1;
    }
}
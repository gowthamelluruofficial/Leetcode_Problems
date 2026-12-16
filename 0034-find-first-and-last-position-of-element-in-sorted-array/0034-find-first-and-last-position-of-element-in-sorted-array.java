class Solution {
    public int leftBS(int[] arr, int l, int r, int t){
        int ans = -1;
        while(l<=r){
            int m = l+(r-l)/2;
            if(arr[m]==t){
                ans = m;
                r = m - 1;
            }else if(arr[m]>t) r = m - 1;
            else l = m + 1;
        }
        return ans;
    }
    public int rightBS(int[] arr, int l, int r, int t){
        int ans = -1;
        while(l<=r){
            int m = l+(r-l)/2;
            if(arr[m]==t){
                ans = m;
                l = m + 1;
            }else if(arr[m]>t) r = m - 1;
            else l = m + 1;
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int v1 = leftBS(nums,0,n-1,target);
        int v2 = rightBS(nums,0,n-1,target);
        return new int[]{v1,v2};
    }
}
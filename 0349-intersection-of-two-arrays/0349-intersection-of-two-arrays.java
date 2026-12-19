class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        HashSet<Integer> hs = new HashSet<>();
        for(int i:nums1) hs.add(i);
        HashSet<Integer> arr = new HashSet<>();
        for(int i:nums2){
            if(hs.contains(i)) arr.add(i);
        }
        int g = arr.size();
        int[] ans = new int[g];
        int in = 0;
        for(int i:arr){
            ans[in++] = i;
        }
        return ans;
    }
}
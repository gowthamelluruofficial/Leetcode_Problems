class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        HashMap<Integer,Integer> hm = new HashMap<>();
        int m = nums2.length;
        for(int i=0; i<m; i++){
            while(!st.isEmpty() && st.peek()<nums2[i]){
                hm.put(st.pop(),nums2[i]);
            }
            st.push(nums2[i]);
        }
        for(int i=0; i<n; i++){
            if(hm.containsKey(nums1[i])){
                ans[i] = hm.get(nums1[i]);
            }else{
                ans[i] = -1;
            }
        }
        return ans;
    }
}
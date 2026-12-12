class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        List<Integer> res = new ArrayList<>();
        Arrays.fill(ans,-1);
        for(int i:nums) ans[i-1]++;
        for(int i=0; i<n; i++){
            if(ans[i]==-1) res.add(i+1);
        }
        return res;
    }
}
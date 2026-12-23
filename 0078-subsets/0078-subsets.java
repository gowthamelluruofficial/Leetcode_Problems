class Solution {
    public void helper(int[] nums, int n, List<List<Integer>> ans, List<Integer> res, int i){
        if(i==n){
            ans.add(new ArrayList<>(res));
            return;
        }
        res.add(nums[i]);
        helper(nums, n, ans, res, i+1);
        res.remove(res.size()-1);
        helper(nums, n, ans, res, i+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        helper(nums,n,ans,res,0);
        return ans;
    }
}
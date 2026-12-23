class Solution {
    public void helper(int[] nums, List<List<Integer>> ans, List<Integer> res, boolean[] vis){
        if(res.size()==nums.length){
            ans.add(new ArrayList<>(res));
        }
        for(int i=0; i<nums.length; i++){
            if(!vis[i]){
                vis[i] = true;
                res.add(nums[i]);
                helper(nums, ans, res, vis);
                vis[i] = false;
                res.remove(res.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        boolean[] vis = new boolean[n];
        helper(nums,ans,res,vis);
        return ans;
    }
}
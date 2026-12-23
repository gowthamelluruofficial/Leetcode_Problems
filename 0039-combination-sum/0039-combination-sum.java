class Solution {
    public void helper(int[] c, int t, List<List<Integer>> ans, List<Integer> res, int n, int i, int s){
        if(s==t){
            ans.add(new ArrayList<>(res));
            return;
        }
        if(i>=n || s>t) return;
        res.add(c[i]);
        helper(c,t,ans,res,n,i,s+c[i]);
        res.remove(res.size()-1);
        helper(c,t,ans,res,n,i+1,s);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        helper(candidates, target, ans, res, n, 0, 0);
        return ans;
    }
}
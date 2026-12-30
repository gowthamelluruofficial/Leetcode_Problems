class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        if(n==1) return cost[0];
        int a = cost[0];
        int b = cost[1];
        if(n==2) return Math.min(a,b);
        int c = Integer.MAX_VALUE;
        for(int i=2; i<n; i++){
            c = cost[i] + Math.min(a,b);
            a = b;
            b = c;
        }
        return Math.min(c,a);
    }
}
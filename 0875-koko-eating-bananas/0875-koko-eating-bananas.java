class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int ans = -1;
        int l = 1;
        int r = Integer.MIN_VALUE;
        for(int i:piles){
            r = Math.max(r,i);
        }
        while(l<=r){
            int m = l+(r-l)/2;
            long val = 0;
            for(int i:piles){
                int a = i/m;
                if(i%m!=0) a++;
                val += a;
            }
            if(val<=h){
                ans = m;
                r = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }
}
class Solution {
    public boolean isHappy(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        int sum = n;
        while(n>0){
            sum = n;
            n = 0;
            while(sum>0){
                n += (sum%10)*(sum%10);
                sum/=10;
            }
            if(n==1) return true;
            if(ans.contains(n)) return false;
            else ans.add(n);
        }
        return false;
    }
}
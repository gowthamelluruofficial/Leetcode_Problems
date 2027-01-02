class Solution {
    public int secondHighest(String s) {
        int mx1 = Integer.MIN_VALUE;
        int mx2 = Integer.MIN_VALUE;
        int n = s.length();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int val = ch-'0';
                if(val>mx1){
                    mx2 = mx1;
                    mx1 = val;
                }else if(val>mx2 && val<mx1){
                    mx2 = val;
                } 
            }
        }
        return mx2==Integer.MIN_VALUE?-1:mx2;
    }
}
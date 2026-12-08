class Solution {
    public int reverse(int x) {
        //if(!(x>=(-Math.pow(2,31)) && x<=(Math.pow(2,31)-1))) return 0;
        boolean neg = false;
        if(x<0) neg = true;
        x = Math.abs(x);
        int rev = 0;
        while(x>0){
            if (rev > (Integer.MAX_VALUE - x%10) / 10) {
                return 0;
            }
            rev = rev*10 + x%10;
            x/=10;
        }
        if(neg) return -rev;
        return rev;
    }
}
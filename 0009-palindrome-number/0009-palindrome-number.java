class Solution {
    public int reverse(int n){
        int rev = 0;
        while(n>0){
            if(rev > (Integer.MAX_VALUE - n%10)/10) return 0;
            rev = rev*10 + n%10;
            n/=10;
        }
        return rev;
    }
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int val = reverse(x);
        if(val==0 && x!=0) return false;
        while(x>0 && val>0){
            int d1 = x%10;
            int d2 = val%10;
            if(d1!=d2) return false;
            x/=10;
            val/=10;
        }
        return true;
    }
}
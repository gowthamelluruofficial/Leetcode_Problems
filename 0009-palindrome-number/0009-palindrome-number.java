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
        return x==val;
    }
}
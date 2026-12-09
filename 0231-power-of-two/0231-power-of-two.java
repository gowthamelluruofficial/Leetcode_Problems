class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==0 || n==Integer.MIN_VALUE || n==Integer.MAX_VALUE) return false;
        String str = Integer.toBinaryString(n);
        int m = str.length();
        int ones = 0;
        for(int i=0; i<m; i++){
            char ch = str.charAt(i);
            if(ch=='1') ones++;
            if(ones>1) return false;
        }
        return true;
    }
}
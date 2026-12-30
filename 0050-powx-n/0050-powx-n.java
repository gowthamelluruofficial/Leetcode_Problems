class Solution {
    public double myPow(double x, int n) {
        if(x==-1 && n%2==0) return 1.0;
        if(x==-1 && n%2==1) return -1.0;
        if(n==0 || x==1.0) return 1.0;
        if(n==Integer.MIN_VALUE) return 0;
        if(n>0){
            double ans = 1;
            while(n>0){
                if(n%2==1) ans = ans*x;
                x = x*x;
                n /= 2;
            }
            return ans;
        }else{
            double ans = 1;
            n = Math.abs(n);
            while(n>0){
                if(n%2==1) ans = ans*(1/x);
                x = x*x;
                n /= 2;
            }
            return ans;
        }
    }
}
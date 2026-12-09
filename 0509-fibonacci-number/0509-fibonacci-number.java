class Solution {
    public int fib(int n) {
        if(n==0 || n==1) return n;
        int a = 0;
        int b = 1;
        int c = 0;
        n = n - 1;
        while(n>=0){
            c = a+b;
            b = a;
            a = c;
            n--;
        }
        return c;
    }
}
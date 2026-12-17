class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if((ch>='a' && ch<='z') ||(ch>='A' && ch<='Z') || (ch >= '0' && ch <= '9')){
                sb.append(ch);
            }
        }
        String str = sb.toString().toLowerCase();
        int l = 0;
        int r = str.length() - 1;
        while(l<=r){
            char ch1 = str.charAt(l);
            char ch2 = str.charAt(r);
            if(ch1 != ch2) return false;
            l++;
            r--;
        }
        return true;
    }
}
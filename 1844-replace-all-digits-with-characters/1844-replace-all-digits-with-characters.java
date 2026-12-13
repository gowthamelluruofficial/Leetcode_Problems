class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z') sb.append(ch);
            else{
                int val = ch-'0';
                char c = (char)(s.charAt(i-1)+val);
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
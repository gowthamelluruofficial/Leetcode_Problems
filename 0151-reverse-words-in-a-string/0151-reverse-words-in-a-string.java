class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        StringBuilder res = new StringBuilder();
        res.append(s.charAt(n-1));
        for(int i=n-2; i>=0; i--){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i+1);
            if(ch1==' ' && ch2==' '){
                continue;
            }else if(ch1==' '){
                res.reverse();
                ans.append(res);
                ans.append(" ");
                res = new StringBuilder();
            }else{
                res.append(ch1);
            }
        }
        res.reverse();
        ans.append(res);
        return ans.toString();
    }
}
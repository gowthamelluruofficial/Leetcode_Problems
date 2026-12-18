class Solution {
    public String longestCommonPrefix(String[] strs) {
        int m = Integer.MAX_VALUE;
        int n = strs.length;
        String min = "";
        for(int i=0; i<n; i++){
            int len = strs[i].length();
            if(len<m){
                m = len;
                min = strs[i];
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<m; i++){
            boolean done = true;
            for(int j=0; j<n; j++){
                if(min.charAt(i) != strs[j].charAt(i)) done = false;
            }
            if(done) ans.append(min.charAt(i));
            else break;
        }
        return ans.toString();
    }
}
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int ans = 0;
        HashSet<Character> hs = new HashSet<>();
        int l = 0;
        for(int r=0; r<n; r++){
            char ch = s.charAt(r);
            while(hs.contains(ch)){
                char c = s.charAt(l);
                hs.remove(c);
                l++;
            }
            hs.add(ch);
            ans = Math.max(ans,r-l+1);
        }
        return ans;
    }
}
class Solution {
    public boolean isAnagram(String s, String t) {
        int[] freq = new int[26];
        int n = s.length();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            int num = ch-'a';
            freq[num] = freq[num] + 1;
        }
        int m = t.length();
        for(int i=0; i<m; i++){
            char ch = t.charAt(i);
            int num = ch-'a';
            freq[num] = freq[num] - 1;
            if(freq[num]<0) return false;
        }
        for(int i=0; i<26; i++){
            if(freq[i]!=0) return false;
        }
        return true;
    }
}
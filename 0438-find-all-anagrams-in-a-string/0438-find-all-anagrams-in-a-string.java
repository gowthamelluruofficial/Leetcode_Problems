class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        int n = p.length();
        for(int i=0; i<n; i++){
            char ch = p.charAt(i);
            freq1[ch-'a']++;
        }
        List<Integer> ans = new ArrayList<>();
        int m = s.length();
        int l = 0;
        for(int i=0; i<m; i++){
            char ch = s.charAt(i);
            freq2[ch-'a']++;
            if(i-l+1==n){
                if(Arrays.equals(freq1,freq2)){
                    ans.add(i-n+1);
                }
                freq2[s.charAt(l)-'a']--;
                l++;
            }
        }
        return ans;
    }
}
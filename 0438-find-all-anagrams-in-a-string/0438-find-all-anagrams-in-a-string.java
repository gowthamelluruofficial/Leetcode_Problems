class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Character> a = new ArrayList<>();
        int n = p.length();
        for(int i=0; i<n; i++){
            char ch = p.charAt(i);
            a.add(ch);
        }
        Collections.sort(a);
        List<Character> b = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int m = s.length();
        int l = 0;
        for(int i=0; i<m; i++){
            char ch = s.charAt(i);
            b.add(ch);
            if(i-l+1==n){
                Collections.sort(b);
                if(a.equals(b)){
                    ans.add(i-n+1);
                }
                b.remove(Character.valueOf(s.charAt(l)));
                l++;
            }
        }
        return ans;
    }
}
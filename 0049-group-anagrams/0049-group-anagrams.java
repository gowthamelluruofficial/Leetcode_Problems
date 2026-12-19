class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        HashMap<String,Integer> hm = new HashMap<>();
        int n = strs.length;
        int in = 0;
        for(int i=0; i<n; i++){
            String s = strs[i];
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String t = new String(ch);
            if(hm.containsKey(t)){
                int val = hm.get(t);
                ans.get(val).add(s);
            }else{
                List<String> res = new ArrayList<>();
                hm.put(t,in);
                in++;
                res.add(s);
                ans.add(res);
            }
        }
        return ans;
    }
}
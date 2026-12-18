class Solution {
    public int romanToInt(String s) {
        int ans = 0;
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        hm.put('I',1);
        hm.put('V',5);
        hm.put('X',10);
        hm.put('L',50);
        hm.put('C',100);
        hm.put('D',500);
        hm.put('M',1000);
        for(int i=0; i<n-1; i++){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i+1);
            if(hm.get(ch1)<hm.get(ch2)){
                ans -= hm.get(ch1);
            }else{
                ans += hm.get(ch1);
            }
        }
        ans += hm.get(s.charAt(n-1));
        return ans;
    }
}
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> hs = new HashSet<>();
        for(int bulb:bulbs){
            if(hs.contains(bulb)) hs.remove(bulb);
            else hs.add(bulb);
        }
        List<Integer> ans = new ArrayList<>(hs);
        Collections.sort(ans);
        return ans;
    }
}
class Pair implements Comparable<Pair>{
    int val;
    int f;
    Pair(int val, int f){
        this.val = val;
        this.f = f;
    }
    public int compareTo(Pair p){
        return this.f - p.f;
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0; i<n; i++){
            hm.put(nums[i], hm.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i:hm.keySet()){
            pq.add(new Pair(i,hm.get(i)));
            if(pq.size()>k) pq.poll();
        }
        int[] ans = new int[k];
        int in = 0;
        while(!pq.isEmpty()){
            ans[in++] = pq.poll().val;
        }
        return ans;
    }
}
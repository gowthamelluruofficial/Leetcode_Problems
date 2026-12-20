class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i=0; i<n; i++){
            PriorityQueue<Long> mx = new PriorityQueue<>(Collections.reverseOrder());
            PriorityQueue<Long> mn = new PriorityQueue<>();
            for(int j=i; j<n; j++){
                mx.add((long)nums[j]);
                mn.add((long)nums[j]);
                ans += (mx.peek() - mn.peek());
            }
        }
        return ans;
    }
}
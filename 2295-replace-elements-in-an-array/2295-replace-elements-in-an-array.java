class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        ArrayList<Integer> arr = new ArrayList<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            hm.put(nums[i],i);
            arr.add(nums[i]);
        }
        int m = operations.length;
        for(int i=0; i<m; i++){
            int a = operations[i][0];
            int b = operations[i][1];
            int v = hm.get(a);
            arr.set(v,b);
            hm.put(b,v);
        }
        for(int i=0; i<n; i++){
            nums[i] = arr.get(i);
        }
        return nums;
    }
}
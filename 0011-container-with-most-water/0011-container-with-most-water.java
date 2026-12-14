class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int l = 0;
        int r = n-1;
        int maxArea = 0;
        while(l<r){
            int width = r-l;
            int heights = Math.min(height[l],height[r]);
            int area = width*heights;
            maxArea = Math.max(area,maxArea);
            if(height[l]>height[r]) r--;
            else l++;
        }
        return maxArea;
    }
}
class Solution {
    public int maxArea(int[] heights) {
        // area = min-height * width ie (r-l);
        // fin the least height
        int n = heights.length;
        int maxarea = 0, l = 0, r = n - 1;

        while (l < r) {
            int area = Math.min(heights[l],heights[r]) * (r-l);
            maxarea = Math.max(area, maxarea);
            if(heights[l] <= heights[r]){
                l++;
            }else{
                r--;
            }

        }
        return maxarea;
    }
}

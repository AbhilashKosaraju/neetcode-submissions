class Solution {
    public int maxArea(int[] heights) {
        if(heights == null) 
            return 0;
        int low = 0;
        int high = heights.length -1;
        int area=0;
        while (low <= high) { 
            area = Math.max(area,(high -low)*(Math.min(heights[high],heights[low])));
            if(heights[low]> heights[high]) 
                high--;
            else 
                low++;
        }
        return area;
    }
}

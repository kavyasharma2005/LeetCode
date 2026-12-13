class Solution {
    public int largestRectangleArea(int[] heights) 
    {
        int max=0;
        Stack <Integer> st =new Stack <>();
        for(int i=0;i<=heights.length;i++)
        {
            int curr = (i == heights.length) ? 0 : heights[i];
            while(!st.isEmpty() && heights[st.peek()]>=curr)
            {
                int height=heights[st.pop()];
                int nse=i;
                int pse=st.isEmpty() ? -1 : st.peek();
                int width=nse-pse-1;
                int area=width*height;
                max=Math.max(area,max);
            }
            st.push(i);
        }
        return max;
    }
}
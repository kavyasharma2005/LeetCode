class Solution {
    public int[] nextGreaterElements(int[] nums) 
    {
        Stack<Integer> st =new Stack<> ();
        int [] ans=new int[nums.length];
        for(int i=2*nums.length-1;i>=0;i--)
        {
            int index = i % nums.length;
            while(!st.isEmpty() && st.peek()<=nums[index])
            {
                st.pop();
            }
            if(i<nums.length)
            {
                ans[index]=(!st.isEmpty())?st.peek():-1;
            }
            st.push(nums[index]);
        }
        return ans;
    }
}
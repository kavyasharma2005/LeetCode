class Solution {
    public List<String> generateParenthesis(int n) 
    {
        List<String> ans =new ArrayList<>();
        paranthesisSolve(n,0,0,"",ans);
        return ans;
    }
    void paranthesisSolve(int n,int open,int close,String current,List<String> ans)
    {
        if(current.length()==n*2)
        {
            ans.add(current);
            return;
        }
        //add open brakcet
        if(open<n)
        {
            paranthesisSolve(n,open+1,close,current+"(",ans);
        }
        //add close brakcet
        if(close<open)
        {
            paranthesisSolve(n,open,close+1,current+")",ans);
        }
    }
}
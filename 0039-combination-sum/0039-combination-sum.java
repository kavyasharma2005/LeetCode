class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) 
    {
        List<List<Integer>>  ans =new ArrayList<>();
        solve(0,candidates,target, new ArrayList<>(),ans);
        return ans;
    }
    void solve(int index,int[]arr,int target,List<Integer> current,List<List<Integer>> ans)
    {
        if(index==arr.length)
        {
            if(target==0)
            ans.add(new ArrayList(current));
            return;
        }
         // Pick current element
        if(arr[index] <= target) 
        {
            current.add(arr[index]);
            solve(index, arr, target - arr[index], current, ans);
            // Backtracking
            current.remove(current.size() - 1);
        }
        // Do not pick current element
        solve(index + 1, arr, target, current, ans);
    }
}
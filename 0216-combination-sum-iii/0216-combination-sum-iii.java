class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();

        solve(1, k, n, new ArrayList<>(), ans);

        return ans;
    }

    void solve(int index, int k, int target,
               List<Integer> current, List<List<Integer>> ans) {

        if(k == 0) {
            if(target == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }

        if(index > 9 || target < 0) {
            return;
        }

        // PICK
        current.add(index);

        solve(index + 1, k - 1, target - index, current, ans);

        // Backtracking
        current.remove(current.size() - 1);

        // NOT PICK
        solve(index + 1, k, target, current, ans);
    }
}
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        solve(0, nums, new ArrayList<>(), ans);

        return ans;
    }

    void solve(int index, int[] nums,
               List<Integer> current,
               List<List<Integer>> ans) {

        // Base case
        if(index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // PICK
        current.add(nums[index]);

        solve(index + 1, nums, current, ans);

        // Backtrack
        current.remove(current.size() - 1);

        // NOT PICK: skip duplicate occurrences
        int next = index + 1;

        while(next < nums.length && nums[next] == nums[index]) {
            next++;
        }
        solve(next, nums, current, ans);
    }
}
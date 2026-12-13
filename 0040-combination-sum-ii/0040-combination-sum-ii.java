class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();
        solve(0, candidates, target, new ArrayList<>(), ans);

        return ans;
    }

    void solve(int index, int[] arr, int target,
               List<Integer> current, List<List<Integer>> ans) {

        if(target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        int i = index;

        while(i < arr.length) {

            // Skip duplicates at the same recursion level
            if(i > index && arr[i] == arr[i-1]) {
                i++;
                continue;
            }

            // Since array is sorted
            if(arr[i] > target) {
                break;
            }

            // Pick current element
            current.add(arr[i]);

            solve(i+1, arr, target-arr[i], current, ans);

            // Backtracking
            current.remove(current.size()-1);

            i++;
        }
    }
}
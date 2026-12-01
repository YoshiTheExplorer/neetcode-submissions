class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> sol = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(nums, 0, sol, subset, target);
        return sol;
    }

    private void dfs(
        int[] nums, int index, List<List<Integer>> sol, List<Integer> subset, int target) {
        if (target == 0) {
            sol.add(new ArrayList<>(subset));
            return;
        }
        if (index >= nums.length || target < 0) {
            return;
        }

        subset.add(nums[index]);
        target -= nums[index];

        dfs(nums, index, sol, subset, target);
        subset.remove(subset.size() - 1);
        target += nums[index];
        dfs(nums, index + 1, sol, subset, target);
    }
}
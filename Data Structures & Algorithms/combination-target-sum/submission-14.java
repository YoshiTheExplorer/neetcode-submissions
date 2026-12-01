class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> sol = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(nums, 0, sol, subset, target);
        return sol;
    }

    private void dfs(
        int[] nums, int index, List<List<Integer>> sol, List<Integer> subset, int target) {
        if(target <= 0){
            if(target == 0){
                sol.add(new ArrayList<>(subset));
            }
            return;
        }
        if(index >= nums.length){
            return;
        }

        subset.add(nums[index]);
        dfs(nums, index, sol, subset, target - nums[index]);
        subset.remove(subset.size()-1);
        dfs(nums, index + 1, sol, subset, target);
    }
}
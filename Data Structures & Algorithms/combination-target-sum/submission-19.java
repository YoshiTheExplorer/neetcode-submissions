class Solution {
    private List<List<Integer>> sol;
    private List<Integer> subset;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        sol = new ArrayList<>();
        subset = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, 0, target);
        return sol;
    }

    private void dfs(int[] nums, int index, int target){
        if(index >= nums.length || target <= 0){
            if(target == 0){
                sol.add(new ArrayList<>(subset));
            }
            return;
        }

        subset.add(nums[index]);
        dfs(nums, index, target - nums[index]);
        subset.remove(subset.size() - 1);
        dfs(nums, index + 1, target);
    }
}

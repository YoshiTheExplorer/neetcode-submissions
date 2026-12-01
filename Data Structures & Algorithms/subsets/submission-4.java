class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> sol = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(nums, 0, sol, subset);
        return sol;
    }

    private void dfs(int[] nums, int index, List<List<Integer>> sol, List<Integer> subset){
        if(index >= nums.length){
            sol.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[index]);
        dfs(nums, index + 1, sol, subset);
        subset.remove(subset.size() - 1);
        dfs(nums, index + 1, sol, subset);
    }
}

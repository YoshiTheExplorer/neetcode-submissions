class Solution {
    List<List<Integer>> sol;
    List<Integer> subset;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        sol = new ArrayList<>();
        subset = new ArrayList<>();
        dfs(nums, 0);
        return sol;
    }
    private void dfs(int[] nums, int index) {
        if (index >= nums.length) {
            sol.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[index]);
        dfs(nums, index + 1);
        subset.remove(subset.size() - 1);
        while(index + 1 < nums.length && nums[index] == nums[index + 1]){
            index++;
        }
        dfs(nums, index + 1);
    }
}

class Solution {
    private List<List<Integer>> res;
    private List<Integer> subset;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        res = new ArrayList<>();
        subset = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, 0);
        return res;
    }
    private void dfs(int[] nums, int index) {
        if(index >= nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[index]);
        dfs(nums, index + 1);

        while(index + 1 < nums.length && nums[index] == nums[index + 1]){
            index++;
        }
        
        subset.remove(subset.size()-1);
        dfs(nums, index + 1);
    }
}

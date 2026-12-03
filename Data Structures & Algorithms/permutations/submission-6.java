class Solution {
    List<List<Integer>> sol;
    public List<List<Integer>> permute(int[] nums) {
        sol = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(nums, subset);
        return sol;
    }

    private void dfs(int[] nums, List<Integer> res){
        if(res.size() == nums.length){
            sol.add(new ArrayList<>(res));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(res.contains(nums[i])) continue;
            res.add(nums[i]);
            dfs(nums, res);
            res.remove(res.size()-1);
        }
    }
}

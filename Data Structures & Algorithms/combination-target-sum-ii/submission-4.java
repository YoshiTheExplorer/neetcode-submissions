class Solution {
    List<List<Integer>> sol;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        sol = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(candidates, 0, res, target);
        return sol;
    }

    private void dfs(int[] candidates, int index, List<Integer> res, int target){
        if(target == 0){
            sol.add(new ArrayList<>(res));
            return;
        }
        if(index >= candidates.length || target < 0){
            return;
        }
        res.add(candidates[index]);
        dfs(candidates, index+1, res, target - candidates[index]);
        res.remove(res.size()-1);
        while(index + 1 < candidates.length && candidates[index] == candidates[index+1]){
            index++;
        }
        dfs(candidates, index+1, res, target);
    }
}

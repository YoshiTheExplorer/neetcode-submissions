class Solution {
    List<List<Integer>> sol;
    List<Integer> subset;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        sol = new ArrayList<>();
        subset = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(candidates, 0, target);
        return sol;
    }
    private void dfs(int[] candidates, int index, int target){
        if(target == 0){
            sol.add(new ArrayList<>(subset));
            return;
        }

        for(int i = index; i < candidates.length; i++){
            if(i > index && candidates[i] == candidates[i - 1]) continue;
            if(candidates[i] > target) break;
            subset.add(candidates[i]);
            dfs(candidates, i + 1, target - candidates[i]);
            subset.remove(subset.size() - 1);
        }

    }
}

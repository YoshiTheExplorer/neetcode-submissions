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

    private void dfs(int[] candidates, int index, int target) {
        if (target == 0) {
            sol.add(new ArrayList<>(subset));
            return;
        }
        if (index >= candidates.length || target < 0) {
            return;
        }

        subset.add(candidates[index]);
        dfs(candidates, index + 1, target - candidates[index]);
        subset.remove(subset.size() - 1);

        while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
            index++;
        }
        dfs(candidates, index + 1, target);
    }
}

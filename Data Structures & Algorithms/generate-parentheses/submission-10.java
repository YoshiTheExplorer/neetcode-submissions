class Solution {
    List<String> sol;
    public List<String> generateParenthesis(int n) {
        sol = new ArrayList<>();
        dfs(0, 0, n, "");
        return sol;
    }
    private void dfs(int left, int right, int n, String str) {
        if (left == right && left == n) {
            sol.add(str);
            return;
        }

        if (left < n) {
            str += "(";
            dfs(left + 1, right, n, str);
            str = str.substring(0, str.length() - 1);
        }

        if (right < left) {
            str += ")";
            dfs(left, right + 1, n, str);
            str = str.substring(0, str.length() - 1);
        }
    }
}

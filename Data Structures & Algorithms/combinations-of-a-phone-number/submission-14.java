class Solution {
    private int START = 97;
    List<String> sol;
    private String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if(digits.length() < 1){
            return new ArrayList<>();
        }
        sol = new ArrayList<>();
        dfs(digits.toCharArray(), 0, new ArrayList<>());
        return sol;
    }

    private void dfs(char[] arr, int index, List<Character> words) {
        if (index >= arr.length) {
            StringBuilder sb = new StringBuilder(words.size());
            for (char c : words) {
                sb.append(c);
            }
            String result = sb.toString();
            sol.add(result);
            return;
        }

        int num = Integer.parseInt(String.valueOf(arr[index]));

        for (int i = 0; i < map[num].length(); i++) {
            words.add(map[num].toCharArray()[i]);
            dfs(arr, index + 1, words);
            words.remove(words.size() - 1);
        }
    }
}
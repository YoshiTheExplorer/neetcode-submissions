class Solution {
    private int ROW;
    private int COL;
    private boolean[][] visited;
    
    public boolean exist(char[][] board, String word) {
        ROW = board.length;
        COL = board[0].length;
        visited = new boolean[ROW][COL];
        boolean sol;
        for(int x = 0; x < ROW; x++){
            for(int y = 0; y < COL; y++){
                sol = dfs(board, word, x, y, 0);
                if(sol){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int x, int y, int index){
        if(x >= ROW || y >= COL || x < 0 || y < 0 || board[x][y] != word.charAt(index) || visited[x][y]){
            return false;
        }
        if(index == word.length()-1){
            return true;
        }

        visited[x][y] = true;

        boolean found = dfs(board, word, x + 1, y, index + 1) || dfs(board, word, x - 1, y, index + 1) || dfs(board, word, x, y + 1, index + 1) || dfs(board, word, x, y - 1, index + 1);

        visited[x][y] = false;

        return found;
    }
}

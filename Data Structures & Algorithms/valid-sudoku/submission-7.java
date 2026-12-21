class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Map<Integer, Boolean>> map = new HashMap<>();
        Map<Integer, Boolean> row;
        Map<Integer, Map<Integer, Boolean>> col = new HashMap<>();
        int box = -3;
        for (int i = 0; i < board.length; i++) {
            if (i % 3 == 0) {
                box += 3;
            }
            row = new HashMap<>();
            for (int j = 0; j < board[0].length; j++) {
                if (j % 3 == 0) {
                    box += 1;
                }

                if (board[i][j] == '.') {
                    continue;
                }

                int num = board[i][j] - '0';

                // check box
                map.putIfAbsent(box, new HashMap<>());

                if (map.get(box).get(num) == null) {
                    map.get(box).put(num, true);
                } else {
                    return false;
                }

                // check row
                if (row.get(num) == null) {
                    row.put(num, true);
                } else {
                    return false;
                }

                // check col
                col.putIfAbsent(j, new HashMap<>());

                if (col.get(j).get(num) == null) {
                    col.get(j).put(num, true);
                } else {
                    return false;
                }
            }
            box -= 3;
        }
        return true;
    }
}

// (0,0) (0,1) (0,2) (1,0) (1,1) (1,2) (2,0) (2,1) (2,2) //// (0,4) (0,5) (0,6) (1,4) (1,5) (1,6)
// (2,4) (2,5) (2,6)

// (3,0) (3,1) (3,2) (4,0) (4,1) (4,2) (5,0) (5,1) (5,2) ////
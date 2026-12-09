class Solution {
    private boolean canPlace(int[][] board, int i, int j, int n) {
        if(i < 0 || i >= n || j < 0 || j >= n) return false;
        for(int x = 0; x < n; x++) if(board[x][j] == 1)return false;
        for(int x = 0; x < n; x++) if(board[i][x] == 1)return false;
        for(int x = i-1, y = j-1; x >= 0 && y >= 0; x--, y--) {
            if(board[x][y] == 1) return false;
        }
        for(int x = i-1, y = j+1; x >= 0 && y < n; x--, y++) {
            if(board[x][y] == 1) return false;
        }
        return true;
    }

    public void solveIt(int q, int row, int[][] board, int n, List<List<String>> result) {
        if(q == 0) {
            List<String> ans = new ArrayList<>();
            for(int x = 0; x < n; x++) {
                StringBuilder sb = new StringBuilder();
                for(int y = 0; y < n; y++) {
                    if(board[x][y] == 0) {
                        sb.append('.');
                    }else {
                        sb.append('Q');
                    }
                }
                ans.add(sb.toString());
            }
            result.add(new ArrayList<>(ans));
            return;
        }
        if(row >= n)return;
        for(int j = 0; j < n; j++) {
            if(canPlace(board, row, j, n)) {
                    board[row][j] = 1;
                    solveIt(q-1, row + 1, board, n, result);
                    board[row][j] = 0;
            }
        }

    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        int[][] board = new int[n][n];
        solveIt(n, 0, board, n, result);
        return result;
    }
}
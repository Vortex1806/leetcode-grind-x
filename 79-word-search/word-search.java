class Solution {
    private boolean backtrack(int ind, int i, int j,char[][] board, int[][] visited, String word) {
        int n = board.length;
        int m = board[0].length;

        if(ind == word.length()) return true;
        if(i < 0 || i >= n || j < 0 || j >= m)return false;
        if(visited[i][j] == 1) return false;
        if(board[i][j] != word.charAt(ind))return false;
        visited[i][j] = 1;
        boolean found =  backtrack(ind+1, i-1, j, board, visited, word) ||
               backtrack(ind+1, i+1, j, board, visited, word) ||
               backtrack(ind+1, i, j-1, board, visited, word) ||
               backtrack(ind+1, i, j+1, board, visited, word);
        if(found)return true;
        visited[i][j] = 0;
        return false;
    }

    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        int[][] visited = new int[n][m];
        boolean flag = false;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(backtrack(0, i, j, board, visited, word)) {
                        flag = true;
                    }
                }
            }
        }
        return flag;
    }
}
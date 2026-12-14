class Solution {
    public boolean dfs(char[][] board, String word, int i, int j, boolean[][] visited, int pos) {
        // 1. Base case: matched all characters
        if (pos == word.length()) {
            return true;
        }

        // constraints 
        if (i >= board.length || j >= board[0].length || i < 0 || j < 0 || visited[i][j]
            || pos >= word.length() || word.charAt(pos) != board[i][j]) {
            return false;
        }
        
        // choosen 
        visited[i][j] = true;
        boolean isFound =  dfs(board, word, i + 1, j, visited, pos + 1)
            || dfs(board, word, i - 1, j, visited, pos + 1)
            || dfs(board, word, i, j + 1, visited, pos + 1)
            || dfs(board, word, i, j - 1, visited, pos + 1);

        // unchoosen
        visited[i][j] = false;

        return isFound;
    }
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (word.charAt(0) == board[i][j]) {
                    // DFS;
                    if (dfs(board, word, i, j, visited, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

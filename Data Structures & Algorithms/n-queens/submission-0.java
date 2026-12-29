class Solution {
    List<List<String>> res = new ArrayList<>();
    HashSet<Integer> col = new HashSet<>();
    HashSet<Integer> posD = new HashSet<>();
    HashSet<Integer> negD = new HashSet<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        backtrack(board, 0, n);
        return res;
    }

    public void backtrack(char[][] board, int r, int n){
        if(r == n){
            List<String> temp = new ArrayList<>();
            for(char[] row: board){
                temp.add(String.valueOf(row));
            }
            res.add(temp);
            return;
        }

        for(int c=0; c<n; c++){
            if(col.contains(c)|| posD.contains(r+c) || negD.contains(r-c)){
                continue;
            }
            col.add(c);
            posD.add(r + c);
            negD.add(r - c);
            board[r][c] = 'Q';

            backtrack(board, r + 1, n);

            col.remove(c);
            posD.remove(r + c);
            negD.remove(r - c);
            board[r][c] = '.';
        }
    }
}

class Solution {

    public void backtrack(int n, int open, int close, List<String> res, StringBuilder sb){
        if(open == close && open == n){
            res.add(sb.toString());
            return ;
        }

        if(open < n){
            sb.append('(');
            backtrack(n, open+1, close, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }

        if(close < open){
            sb.append(')');
            backtrack(n, open, close+1, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(n, 0, 0, res, new StringBuilder());
        return res;
    }
}

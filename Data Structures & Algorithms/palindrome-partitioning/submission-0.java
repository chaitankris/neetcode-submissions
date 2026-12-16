class Solution {
    public void backtrack(String s,List<List<String>> res, int pos, List<String> temp ){
        if(s.length() == pos){
            res.add(new ArrayList<>(temp));
            return;
        }

        for(int i= pos; i<s.length(); i++){
            if(isPalindrome(s, pos, i)){
                temp.add(s.substring(pos,i+1));
                backtrack(s, res, i+1, temp);
                temp.removeLast();
            }
        }
    }

    public boolean isPalindrome(String s, int i, int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtrack(s, res,0, new ArrayList<>());
        return res;
    }
}

class Solution {
    public void backtrack(
        String digits, List<String> res, HashMap<Integer, String> mp, StringBuilder sb, int pos) {
        if (pos == digits.length()) {
            res.add(sb.toString());
            return;
        }
        int digit = Integer.parseInt(digits.charAt(pos)+"");
        String s = mp.get(digit);
        for(int i=0; i<s.length(); i++){
            sb.append(s.charAt(i));
            backtrack(digits, res, mp, sb, pos+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        
        if(digits == null || digits.isEmpty() || digits.isBlank()){
            return new ArrayList<>();
        }

        List<String> res = new ArrayList<>();
        HashMap<Integer, String> mp = new HashMap<>();
        mp.put(2, "abc");
        mp.put(3, "def");
        mp.put(4, "ghi");
        mp.put(5, "jkl");
        mp.put(6, "mno");
        mp.put(7, "pqrs");
        mp.put(8, "tuv");
        mp.put(9, "wxyz");
        backtrack(digits, res, mp, new StringBuilder(), 0);
        return res;
    }
}

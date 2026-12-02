class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> state = new HashMap<>();
        int start = 0;
        int maxFreq = 0;
        int best = 0;

        for (int end = 0; end < s.length(); end++) {
            char c = s.charAt(end);
            int freq = state.getOrDefault(c, 0) + 1;
            state.put(c, freq);
            maxFreq = Math.max(freq, maxFreq);

            while (end - start + 1 - maxFreq > k) {
                char left = s.charAt(start++);
                state.put(left, state.get(left) - 1);
            }

            best = Math.max(best, end - start + 1);
        }

        return best;
    }
}

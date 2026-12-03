class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1map = new int[26];
        int[] s2map = new int[26];

        int k = s1.length();
        for (int i = 0; i < k; i++) {
            s1map[s1.charAt(i) - 'a']++;
            s2map[s2.charAt(i) - 'a']++;
        }

        // compute matches
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1map[i] == s2map[i]) {
                matches++;
            }
        }

        int start = 0;
        // Slide the window starting from index k
        for (int end = k; end < s2.length(); end++) {
            if (matches == 26) {
                return true;
            }

            // 1. Add the new right character
            int rightIdx = s2.charAt(end) - 'a';
            s2map[rightIdx]++;
            if (s1map[rightIdx] == s2map[rightIdx]) {
                matches++;
            } else if (s1map[rightIdx] + 1 == s2map[rightIdx]) {
                // Only decrement if they were equal right before incrementing
                matches--;
            }

            // 2. Remove the left Character
            int leftIdx = s2.charAt(start) - 'a';
            s2map[leftIdx]--;
            if (s1map[leftIdx] == s2map[leftIdx]) {
                matches++;
            } else if (s1map[leftIdx] - 1  == s2map[leftIdx]) {
                // Only decrement if they were equal right before decrementing
                matches--;
            }
            start++;
        }

        return matches == 26;
    }
}

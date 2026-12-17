class Solution {
    public boolean isAdj(String x, String y) {
        int diff = 0;
        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i) != y.charAt(i)) {
                diff++;
                if (diff > 1)
                    return false; // Early exit optimization
            }
        }
        return diff == 1;
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }
        HashMap<String, List<String>> adj = new HashMap<>();

        // for the begin word
        for (int i = 0; i < wordList.size(); i++) {
            if (isAdj(beginWord, wordList.get(i))) {
                adj.computeIfAbsent(beginWord, k -> new ArrayList<>()).add(wordList.get(i));
            }
        }

        for (int i = 0; i < wordList.size(); i++) {
            for (int j = i+1; j < wordList.size(); j++) {
                String w1 = wordList.get(i);
                String w2 = wordList.get(j);
                if (isAdj(w1, w2)) {
                    adj.computeIfAbsent(w1, k -> new ArrayList<>()).add(w2);
                    adj.computeIfAbsent(w2, k -> new ArrayList<>()).add(w1); 
                }
            }
        }

        int count = 1; // Include beginWord in the total length
        Queue<String> q = new LinkedList<>();
                Set<String> visited = new HashSet<>(); // Track visited words

        q.add(beginWord);
        visited.add(beginWord);

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String cur = q.poll();
                for (String neighbor : adj.getOrDefault(cur, Collections.emptyList())) {
                    if (neighbor.equals(endWord)) {
                        return count + 1;
                    }
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        q.add(neighbor);
                    }
                }
            }
            count++;
        }

        return 0;
    }
}

class Twitter {
    Map<Integer, Set<Integer>> followersMap;
    // maps userId -> list of [tweetId, timeStamp] (oldest to newest)
    Map<Integer, List<int[]>> posts;
    int timeStamp;

    public Twitter() {
        followersMap = new HashMap<>();
        posts = new HashMap<>();
        timeStamp = 0;
    }

    public void postTweet(int userId, int tweetId) {
        posts.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {tweetId, timeStamp++});
    }

    private void addRecentTweets(List<int[]> userPosts, PriorityQueue<int[]> pq) {
        if (userPosts == null) {
            return;
        }
        for (int i = userPosts.size() - 1; i >= 0; i--) {
            int[] post = userPosts.get(i);
            if (pq.size() == 10 && post[1] <= pq.peek()[1]) {
                break;
            }
            pq.add(post);
            if (pq.size() > 10) {
                pq.poll();
            }
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        // min heap
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> Integer.compare(x[1], y[1]));

        addRecentTweets(posts.get(userId), pq);

        Set<Integer> follows = followersMap.get(userId);
        if (follows != null) {
            for (int followeeId : follows) {
                addRecentTweets(posts.get(followeeId), pq);
            }
        }

        LinkedList<Integer> ans = new LinkedList<>();
        while (!pq.isEmpty()) {
            ans.addFirst(pq.poll()[0]);
        }
        return ans;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        followersMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        followersMap.computeIfPresent(followerId, (k, v) -> {
            v.remove(followeeId);
            return v.isEmpty() ? null : v;
        });
    }
}

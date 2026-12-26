// 355. Design Twitter (Medium)
// Pattern: design (hashmap + heap merge) — each tweet gets a global
//          increasing timestamp and is appended to its author's list, so
//          every user's list is already time-sorted. getNewsFeed k-way
//          merges the tails of the user's and followees' lists with a
//          max-heap by timestamp, stopping after 10 tweets.
// Time: O(1) post/follow/unfollow, O((f + 10) log f) getNewsFeed
//       for f followed users   Space: O(users + tweets + follows)
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

class Twitter {
    private static class Tweet {
        int id;
        int time;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    private int time;
    private final Map<Integer, List<Tweet>> tweetsByUser;
    private final Map<Integer, Set<Integer>> following;

    public Twitter() {
        this.time = 0;
        this.tweetsByUser = new HashMap<>();
        this.following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweetsByUser.computeIfAbsent(userId, id -> new ArrayList<>())
                .add(new Tweet(tweetId, time++));
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> authors = new HashSet<>();
        authors.add(userId);
        authors.addAll(following.getOrDefault(userId, Set.of()));

        // Heap entries: {timestamp, authorId, index into author's list}
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[0], a[0]));
        for (int author : authors) {
            List<Tweet> tweets = tweetsByUser.get(author);
            if (tweets != null && !tweets.isEmpty()) {
                int index = tweets.size() - 1;
                heap.offer(new int[] {tweets.get(index).time, author, index});
            }
        }

        List<Integer> feed = new ArrayList<>();
        while (!heap.isEmpty() && feed.size() < 10) {
            int[] top = heap.poll();
            List<Tweet> tweets = tweetsByUser.get(top[1]);
            feed.add(tweets.get(top[2]).id);
            if (top[2] > 0) {
                int index = top[2] - 1;
                heap.offer(new int[] {tweets.get(index).time, top[1], index});
            }
        }
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        following.computeIfAbsent(followerId, id -> new HashSet<>())
                .add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = following.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */

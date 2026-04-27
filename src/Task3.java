import java.util.*;

class Twitter {
    Map<Integer, Set<Integer>> followMap = new HashMap<>();
    Map<Integer, List<int[]>> tweetMap = new HashMap<>();
    int time = 0;

    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new int[]{time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> b[0]-a[0]);

        followMap.putIfAbsent(userId, new HashSet<>());
        followMap.get(userId).add(userId);

        for (int user : followMap.get(userId)) {
            if (tweetMap.containsKey(user)) {
                for (int[] tweet : tweetMap.get(user)) {
                    pq.add(tweet);
                }
            }
        }

        List<Integer> res = new ArrayList<>();
        int count = 0;

        while (!pq.isEmpty() && count < 10) {
            res.add(pq.poll()[1]);
            count++;
        }
        return res;
    }

    public void follow(int a, int b) {
        followMap.putIfAbsent(a, new HashSet<>());
        followMap.get(a).add(b);
    }

    public void unfollow(int a, int b) {
        if (followMap.containsKey(a))
            followMap.get(a).remove(b);
    }
}

public class Task3 {
    public static void main(String[] args) {
        Twitter t = new Twitter();

        t.postTweet(1, 5);
        t.postTweet(1, 3);
        t.postTweet(2, 6);

        t.follow(1, 2);

        System.out.println(t.getNewsFeed(1));

        t.unfollow(1, 2);

        System.out.println(t.getNewsFeed(1));
    }
}
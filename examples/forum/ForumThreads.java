// java examples.forum.ForumThreads YOUR_TOKEN

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class ForumThreads {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumThreads <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- threads ---");
        ThreadsListResponse threadsResp = forum.threadsList(null, null, null, null, null, null, null, null, null, null, null, null, 5L, null, null, null, null, null);
        System.out.println("threads: " + threadsResp.getThreads());

        System.out.println("\n--- thread #1 ---");
        try {
            ThreadsGetResponse resp = forum.threadsGet(1L, null);
            System.out.println("thread: " + resp.getThread());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- navigation for #1 ---");
        try {
            ThreadsNavigationResponse resp = forum.threadsNavigation(1L);
            System.out.println("navigation: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- thread #1 followers ---");
        try {
            ThreadsFollowersResponse resp = forum.threadsFollowers(1L);
            System.out.println("followers: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- recent (7d) ---");
        try {
            ThreadsRecentResponse resp = forum.threadsRecent(7L, 3L, null, null);
            System.out.println("recent: " + resp.getThreads());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followed threads ---");
        try {
            ThreadsFollowedResponse resp = forum.threadsFollowed(null, null);
            System.out.println("followed: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- posts in thread #1 ---");
        try {
            PostsListResponse resp = forum.postsList(1L, null, null, 3L, null);
            System.out.println("posts: " + resp.getPosts());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.ForumThreads YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class ForumThreads {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumThreads <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- threads ---");
        Map<String, Object> listParams = new HashMap<>();
        listParams.put("limit", 5);
        JsonNode threads = forum.threadsList(listParams);
        JsonNode threadsList = threads.path("threads");
        System.out.println(threadsList.size() + " threads");

        for (int i = 0; i < Math.min(5, threadsList.size()); i++) {
            JsonNode t = threadsList.get(i);
            System.out.printf("  [%d] %s (views: %d)%n",
                    t.path("thread_id").asLong(),
                    t.path("thread_title").asText(),
                    t.path("thread_view_count").asInt());
        }

        long threadId = threadsList.size() > 0
                ? threadsList.get(0).path("thread_id").asLong() : 1L;

        System.out.println("\n--- thread #" + threadId + " ---");
        try {
            JsonNode resp = forum.threadsGet(threadId, null);
            JsonNode thread = resp.path("thread");
            System.out.println("title: " + thread.path("thread_title").asText());
            System.out.println("author: " + thread.path("creator_username").asText());
            System.out.println("posts: " + thread.path("thread_post_count").asInt());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- navigation for #" + threadId + " ---");
        try {
            JsonNode resp = forum.threadsNavigation(threadId);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- thread #" + threadId + " followers ---");
        try {
            JsonNode resp = forum.threadsFollowers(threadId);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- recent (7d) ---");
        try {
            Map<String, Object> recentParams = new HashMap<>();
            recentParams.put("days", 7);
            recentParams.put("limit", 3);
            JsonNode resp = forum.threadsRecent(recentParams);
            System.out.println(resp.path("threads").size() + " threads");
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followed threads ---");
        try {
            JsonNode resp = forum.threadsFollowed(null, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- posts in #" + threadId + " ---");
        try {
            Map<String, Object> postsParams = new HashMap<>();
            postsParams.put("thread_id", threadId);
            postsParams.put("limit", 3);
            JsonNode resp = forum.postsList(postsParams);
            JsonNode posts = resp.path("posts");
            System.out.println(posts.size() + " posts");
            for (int i = 0; i < Math.min(3, posts.size()); i++) {
                JsonNode p = posts.get(i);
                System.out.printf("  post #%d by %s%n",
                        p.path("post_id").asLong(), p.path("poster_username").asText());
            }
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

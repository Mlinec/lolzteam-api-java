// java examples.forum.Posts YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class Posts {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Posts <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- последние посты ---");
        Map<String, Object> params = new HashMap<>();
        params.put("limit", 5);
        JsonNode postsResp = forum.postsList(params);
        JsonNode posts = postsResp.path("posts");
        System.out.println(posts.size() + " постов");

        for (int i = 0; i < Math.min(5, posts.size()); i++) {
            JsonNode post = posts.get(i);
            System.out.printf("  [пост #%d] от %s%n",
                    post.path("post_id").asLong(), post.path("poster_username").asText());
        }

        if (posts.size() > 0) {
            long threadId = postsResp.path("thread").path("thread_id").asLong();

            System.out.println("\n--- посты в треде #" + threadId + " ---");
            try {
                Map<String, Object> threadParams = new HashMap<>();
                threadParams.put("thread_id", threadId);
                threadParams.put("limit", 3);
                JsonNode resp = forum.postsList(threadParams);
                JsonNode thread = resp.path("thread");
                System.out.println("тред: " + thread.path("thread_title").asText());
                System.out.println("автор: " + thread.path("creator_username").asText());
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }

            System.out.println("\n--- инфо о треде #" + threadId + " ---");
            try {
                JsonNode resp = forum.threadsGet(threadId, null);
                JsonNode thread = resp.path("thread");
                System.out.println("просмотров: " + thread.path("thread_view_count").asInt());
                System.out.println("постов: " + thread.path("thread_post_count").asInt());
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.ProfilePosts YOUR_TOKEN [USER_ID]

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class ProfilePosts {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ProfilePosts <TOKEN> [USER_ID]");
            System.exit(1);
        }
        long userId = args.length > 1 ? Long.parseLong(args[1]) : 1L;

        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- посты на стене пользователя #" + userId + " ---");
        Map<String, Object> params = new HashMap<>();
        params.put("limit", 10);
        JsonNode postsResp = forum.profilePostsList(userId, params);
        JsonNode posts = postsResp.path("profile_posts");
        System.out.println(posts.size() + " постов");

        for (int i = 0; i < posts.size(); i++) {
            JsonNode post = posts.get(i);
            String text = post.path("post_body_plain_text").asText("");
            String preview = text.length() > 50 ? text.substring(0, 50) : text;
            System.out.printf("  [%d] от %s - %s%n",
                    post.path("profile_post_id").asLong(),
                    post.path("poster_username").asText(),
                    preview);
        }

        if (posts.size() > 0) {
            long postId = posts.get(0).path("profile_post_id").asLong();

            System.out.println("\n--- пост #" + postId + " ---");
            try {
                JsonNode resp = forum.profilePostsGet(postId);
                JsonNode pp = resp.path("profile_post");
                System.out.println("автор: " + pp.path("poster_username").asText());
                System.out.println("timeline: " + pp.path("timeline_username").asText());
                System.out.println("лайков: " + pp.path("post_like_count").asInt());
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }

            System.out.println("\n--- комментарии к #" + postId + " ---");
            try {
                JsonNode resp = forum.profilePostsCommentsList(postId, null, 5L);
                JsonNode comments = resp.path("comments");
                System.out.println(comments.size() + " комментариев");
                for (int i = 0; i < Math.min(5, comments.size()); i++) {
                    JsonNode c = comments.get(i);
                    System.out.printf("  [%d] от %s%n",
                            c.path("comment_id").asLong(), c.path("comment_username").asText());
                }
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }
        }

        System.out.println("\ndone");
    }
}

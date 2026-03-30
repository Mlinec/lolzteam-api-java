// java examples.forum.Activity YOUR_TOKEN [USER_ID]
//
// Активность пользователя (посты, треды, репутация).

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class Activity {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Activity <TOKEN> [USER_ID]");
            System.exit(1);
        }
        String token = args[0];
        long userId = args.length > 1 ? Long.parseLong(args[1]) : 1L;

        LolzteamClient client = LolzteamClient.create(token);
        var forum = client.forum();

        System.out.println("📊 Активность пользователя #" + userId + "\n");

        System.out.println("--- профиль ---");
        try {
            JsonNode resp = forum.usersGet(userId, null);
            JsonNode user = resp.path("user");
            System.out.println("username: " + user.path("username").asText());
            System.out.println("регистрация: " + user.path("user_register_date").asText());
            System.out.println("сообщений: " + user.path("user_message_count").asInt());
            System.out.println("лайков: " + user.path("user_like_count").asInt());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- последние посты ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("user_id", String.valueOf(userId));
            params.put("limit", 5);
            JsonNode resp = forum.searchPosts(params);
            JsonNode data = resp.path("data");
            System.out.println(data.size() + " постов");
            for (int i = 0; i < Math.min(5, data.size()); i++) {
                JsonNode post = data.get(i);
                System.out.printf("  [%d] в треде #%d - %d лайков%n",
                        post.path("post_id").asLong(),
                        post.path("thread_id").asLong(),
                        post.path("post_like_count").asInt());
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- созданные треды ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("creator_user_id", userId);
            params.put("limit", 5);
            JsonNode resp = forum.threadsList(params);
            JsonNode threads = resp.path("threads");
            System.out.println(threads.size() + " тредов");
            for (int i = 0; i < Math.min(5, threads.size()); i++) {
                JsonNode t = threads.get(i);
                System.out.printf("  [%d] %s - %d просмотров%n",
                        t.path("thread_id").asLong(),
                        t.path("thread_title").asText(),
                        t.path("thread_view_count").asInt());
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- посты на стене ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("limit", 5);
            JsonNode resp = forum.profilePostsList(userId, params);
            System.out.println(resp.path("profile_posts").size() + " постов на стене");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- подписчики ---");
        try {
            JsonNode resp = forum.usersFollowers(userId, null, null, null);
            System.out.println(resp.path("users").size() + " подписчиков");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- подписки ---");
        try {
            JsonNode resp = forum.usersFollowings(userId, null, null, null);
            System.out.println(resp.path("users").size() + " подписок");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.ForumSearch YOUR_TOKEN
//
// Поиск по форуму: темы, посты, теги, пользователи.

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class ForumSearch {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumSearch <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        // Поиск тем
        System.out.println("--- search threads: 'steam' ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("q", "steam");
            params.put("limit", 5);
            JsonNode resp = forum.searchThreads(params);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Поиск постов
        System.out.println("\n--- search posts: 'гарант' ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("q", "гарант");
            params.put("limit", 5);
            JsonNode resp = forum.searchPosts(params);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Поиск по тегам
        System.out.println("\n--- search tagged: 'steam' ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("tag", "steam");
            params.put("limit", 5);
            JsonNode resp = forum.searchTagged(params);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Поиск по всему
        System.out.println("\n--- search all: 'аккаунт' ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("q", "аккаунт");
            params.put("limit", 5);
            JsonNode resp = forum.searchAll(params);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Поиск пользователей
        System.out.println("\n--- search users: 'AS7' ---");
        try {
            JsonNode resp = forum.searchUsers("AS7");
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Поиск постов профиля
        System.out.println("\n--- search profile posts ---");
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("q", "привет");
            params.put("limit", 5);
            JsonNode resp = forum.searchProfilePosts(params);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.Chatbox YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

public class Chatbox {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Chatbox <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- chatbox index ---");
        try {
            JsonNode resp = forum.chatboxIndex(null);
            JsonNode rooms = resp.path("rooms");
            System.out.println("комнат: " + rooms.size());
            for (int i = 0; i < Math.min(3, rooms.size()); i++) {
                System.out.println("  комната: " + rooms.get(i).path("room_name").asText());
            }
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- chatbox messages ---");
        try {
            JsonNode resp = forum.chatboxGetMessages("general", null);
            System.out.println(resp.path("messages").size() + " сообщений");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox online ---");
        try {
            JsonNode resp = forum.chatboxOnline(null);
            JsonNode users = resp.path("users");
            System.out.println(users.size() + " онлайн");
            for (int i = 0; i < Math.min(10, users.size()); i++) {
                JsonNode u = users.get(i);
                System.out.printf("  %s (id: %d)%n",
                        u.path("username").asText(), u.path("user_id").asLong());
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox leaderboard ---");
        try {
            JsonNode resp = forum.chatboxGetLeaderboard(null);
            JsonNode lb = resp.path("leaderboard");
            System.out.println(lb.size() + " пользователей в топе");
            for (int i = 0; i < Math.min(5, lb.size()); i++) {
                JsonNode u = lb.get(i);
                System.out.printf("  %s - %d сообщений%n",
                        u.path("username").asText(), u.path("message_count").asInt());
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- ignore list ---");
        try {
            JsonNode resp = forum.chatboxGetIgnore();
            System.out.println(resp.path("ignored").size() + " в игноре");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

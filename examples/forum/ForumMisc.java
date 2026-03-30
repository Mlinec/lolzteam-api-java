// java examples.forum.ForumMisc YOUR_TOKEN
//
// Уведомления, переписки, чатбокс, теги и т.д.

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class ForumMisc {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumMisc <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- notifications ---");
        try {
            JsonNode resp = forum.notificationsList(null, null, 5L);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- conversations ---");
        try {
            JsonNode resp = forum.conversationsList(null, null, 5L);
            JsonNode convs = resp.path("conversations");
            System.out.println(convs.size() + " conversations");

            if (convs.size() > 0) {
                long convId = convs.get(0).path("conversation_id").asLong();

                System.out.println("\n--- conversation #" + convId + " ---");
                try {
                    JsonNode conv = forum.conversationsGet(convId);
                    System.out.println(conv.toPrettyString());
                } catch (Exception e2) {
                    System.err.println("  skip: " + e2.getMessage());
                }

                System.out.println("\n--- messages in #" + convId + " ---");
                try {
                    JsonNode msgs = forum.conversationsMessagesList(convId, null);
                    System.out.println(msgs.path("messages").size() + " msgs");
                } catch (Exception e2) {
                    System.err.println("  skip: " + e2.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("  skip (может быть 403): " + e.getMessage());
        }

        System.out.println("\n--- chatbox ---");
        try {
            JsonNode resp = forum.chatboxIndex(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox leaderboard ---");
        try {
            JsonNode resp = forum.chatboxGetLeaderboard(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- popular tags ---");
        try {
            JsonNode resp = forum.tagsPopular();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- tags search: cs ---");
        try {
            JsonNode resp = forum.tagsFind("cs");
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- forms ---");
        try {
            JsonNode resp = forum.formsList(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- feed options ---");
        try {
            JsonNode resp = forum.forumsGetFeedOptions();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- ignored users ---");
        try {
            JsonNode resp = forum.usersIgnored(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- my likes ---");
        try {
            JsonNode resp = forum.usersLikes(1L, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

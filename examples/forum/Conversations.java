// java examples.forum.Conversations YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.util.HashMap;
import java.util.Map;

public class Conversations {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Conversations <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- список диалогов ---");
        JsonNode convList;
        try {
            JsonNode conversations = forum.conversationsList(null, null, 5L);
            convList = conversations.path("conversations");
            System.out.println(convList.size() + " диалогов");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
            System.out.println("\ndone");
            return;
        }

        for (int i = 0; i < Math.min(5, convList.size()); i++) {
            JsonNode conv = convList.get(i);
            System.out.printf("  [%d] %s (сообщений: %d)%n",
                    conv.path("conversation_id").asLong(),
                    conv.path("conversation_title").asText(),
                    conv.path("conversation_message_count").asInt());
        }

        if (convList.size() > 0) {
            long convId = convList.get(0).path("conversation_id").asLong();

            System.out.println("\n--- диалог #" + convId + " ---");
            try {
                JsonNode resp = forum.conversationsGet(convId);
                JsonNode conv = resp.path("conversation");
                System.out.println("title: " + conv.path("conversation_title").asText());
                System.out.println("участников: " + conv.path("recipients").size());
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }

            System.out.println("\n--- сообщения в #" + convId + " ---");
            try {
                Map<String, Object> params = new HashMap<>();
                params.put("limit", 3);
                JsonNode resp = forum.conversationsMessagesList(convId, params);
                JsonNode msgs = resp.path("messages");
                System.out.println(msgs.size() + " сообщений");
                for (int i = 0; i < Math.min(3, msgs.size()); i++) {
                    JsonNode msg = msgs.get(i);
                    System.out.printf("  [%d] от %s%n",
                            msg.path("message_id").asLong(),
                            msg.path("creator_username").asText());
                }
            } catch (Exception e) {
                System.err.println("  skip: " + e.getMessage());
            }
        }

        System.out.println("\ndone");
    }
}

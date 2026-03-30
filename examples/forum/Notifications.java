// java examples.forum.Notifications YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

public class Notifications {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Notifications <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- уведомления ---");
        try {
            JsonNode resp = forum.notificationsList(null, null, 10L);
            JsonNode notifs = resp.path("notifications");
            System.out.println(notifs.size() + " уведомлений");
            for (int i = 0; i < Math.min(10, notifs.size()); i++) {
                JsonNode n = notifs.get(i);
                String status = n.path("notification_is_unread").asBoolean() ? "NEW" : "read";
                System.out.printf("  [%d] %s - %s (%s)%n",
                        n.path("notification_id").asLong(),
                        status,
                        n.path("notification_type").asText(),
                        n.path("notification_create_date").asText());
            }
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

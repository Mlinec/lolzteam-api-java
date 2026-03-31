// java examples.forum.Notifications YOUR_TOKEN

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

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
            NotificationsListResponse resp = forum.notificationsList(null, null, 10L);
            System.out.println("notifications: " + resp.getNotifications());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

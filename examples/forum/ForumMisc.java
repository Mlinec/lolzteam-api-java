// java examples.forum.ForumMisc YOUR_TOKEN
//
// Уведомления, переписки, чатбокс, теги и т.д.

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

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
            NotificationsListResponse resp = forum.notificationsList(null, null, 5L);
            System.out.println("notifications: " + resp.getNotifications());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- conversations ---");
        try {
            ConversationsListResponse resp = forum.conversationsList(null, null, 5L);
            System.out.println("conversations: " + resp.getConversations());
        } catch (Exception e) {
            System.err.println("  skip (может быть 403): " + e.getMessage());
        }

        System.out.println("\n--- chatbox ---");
        try {
            ChatboxIndexResponse resp = forum.chatboxIndex(null);
            System.out.println("chatbox: " + resp.getRooms());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox leaderboard ---");
        try {
            ChatboxGetLeaderboardResponse resp = forum.chatboxGetLeaderboard(null);
            System.out.println("leaderboard: " + resp.getLeaderboard());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- popular tags ---");
        try {
            TagsPopularResponse resp = forum.tagsPopular();
            System.out.println("tags: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- tags search: cs ---");
        try {
            TagsFindResponse resp = forum.tagsFind("cs");
            System.out.println("found: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- forms ---");
        try {
            FormsListResponse resp = forum.formsList(null);
            System.out.println("forms: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- feed options ---");
        try {
            ForumsGetFeedOptionsResponse resp = forum.forumsGetFeedOptions();
            System.out.println("feed options: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- ignored users ---");
        try {
            UsersIgnoredResponse resp = forum.usersIgnored(null);
            System.out.println("ignored: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- my likes ---");
        try {
            UsersLikesResponse resp = forum.usersLikes(1L, null, null, null, null, null, null, null);
            System.out.println("likes: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.Chatbox YOUR_TOKEN

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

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
            ChatboxIndexResponse resp = forum.chatboxIndex(null);
            System.out.println("rooms: " + resp.getRooms());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- chatbox messages ---");
        try {
            ChatboxGetMessagesResponse resp = forum.chatboxGetMessages("general", null);
            System.out.println("messages: " + resp.getMessages());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox online ---");
        try {
            ChatboxOnlineResponse resp = forum.chatboxOnline(null);
            System.out.println("online: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- chatbox leaderboard ---");
        try {
            ChatboxGetLeaderboardResponse resp = forum.chatboxGetLeaderboard(null);
            System.out.println("leaderboard: " + resp.getLeaderboard());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- ignore list ---");
        try {
            ChatboxGetIgnoreResponse resp = forum.chatboxGetIgnore();
            System.out.println("ignored: " + resp.getIgnored());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

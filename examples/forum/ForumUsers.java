// java examples.forum.ForumUsers YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

public class ForumUsers {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumUsers <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- user #1 ---");
        try {
            JsonNode resp = forum.usersGet(1L, null);
            JsonNode user = resp.path("user");
            System.out.println("username: " + user.path("username").asText());
            System.out.println("registered: " + user.path("user_register_date").asText());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- find AS7RIDENIED ---");
        try {
            JsonNode resp = forum.usersFind("AS7RIDENIED", null, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- users list ---");
        try {
            JsonNode resp = forum.usersList(1L, 5L, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip (нужны права): " + e.getMessage());
        }

        System.out.println("\n--- followers user #1 ---");
        try {
            JsonNode resp = forum.usersFollowers(1L, null, null, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followings user #1 ---");
        try {
            JsonNode resp = forum.usersFollowings(1L, null, null, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- trophies ---");
        try {
            JsonNode resp = forum.usersTrophies(1L);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- user #1 timeline ---");
        try {
            JsonNode resp = forum.usersContents(1L, null, null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- custom fields ---");
        try {
            JsonNode resp = forum.usersFields();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.ForumUsers YOUR_TOKEN

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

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
            UsersGetResponse resp = forum.usersGet(1L, null);
            User user = resp.getUser();
            System.out.println("username: " + user.getUsername());
            System.out.println("registered: " + user.getUserRegisterDate());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- find AS7RIDENIED ---");
        try {
            UsersFindResponse resp = forum.usersFind("AS7RIDENIED", null, null);
            System.out.println("found users: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- users list ---");
        try {
            UsersListResponse resp = forum.usersList(1L, 5L, null);
            System.out.println("users: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("  skip (нужны права): " + e.getMessage());
        }

        System.out.println("\n--- followers user #1 ---");
        try {
            UsersFollowersResponse resp = forum.usersFollowers(1L, null, null, null);
            System.out.println("followers: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followings user #1 ---");
        try {
            UsersFollowingsResponse resp = forum.usersFollowings(1L, null, null, null);
            System.out.println("followings: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- trophies ---");
        try {
            UsersTrophiesResponse resp = forum.usersTrophies(1L);
            System.out.println("trophies: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- user #1 timeline ---");
        try {
            UsersContentsResponse resp = forum.usersContents(1L, null, null);
            System.out.println("contents: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- custom fields ---");
        try {
            UsersFieldsResponse resp = forum.usersFields();
            System.out.println("fields: " + resp);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.Activity YOUR_TOKEN [USER_ID]
//
// Активность пользователя (посты, треды, репутация).

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class Activity {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Activity <TOKEN> [USER_ID]");
            System.exit(1);
        }
        String token = args[0];
        long userId = args.length > 1 ? Long.parseLong(args[1]) : 1L;

        LolzteamClient client = LolzteamClient.create(token);
        var forum = client.forum();

        System.out.println("📊 Активность пользователя #" + userId + "\n");

        System.out.println("--- профиль ---");
        try {
            UsersGetResponse resp = forum.usersGet(userId, null);
            User user = resp.getUser();
            System.out.println("username: " + user.getUsername());
            System.out.println("регистрация: " + user.getUserRegisterDate());
            System.out.println("сообщений: " + user.getUserMessageCount());
            System.out.println("лайков: " + user.getUserLikeCount());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- последние посты ---");
        try {
            SearchPostsResponse resp = forum.searchPosts(null, null, null, userId, null, 5L, null);
            System.out.println("posts: " + resp.getData());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- созданные треды ---");
        try {
            ThreadsListResponse resp = forum.threadsList(null, null, null, null, null, null, userId, null, null, null, null, null, 5L, null, null, null, null, null);
            System.out.println("threads: " + resp.getThreads());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- посты на стене ---");
        try {
            ProfilePostsListResponse resp = forum.profilePostsList(userId, null, null, 5L, null);
            System.out.println("profile posts: " + resp.getProfilePosts());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- подписчики ---");
        try {
            UsersFollowersResponse resp = forum.usersFollowers(userId, null, null, null);
            System.out.println("followers: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- подписки ---");
        try {
            UsersFollowingsResponse resp = forum.usersFollowings(userId, null, null, null);
            System.out.println("followings: " + resp.getUsers());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

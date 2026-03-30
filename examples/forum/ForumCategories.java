// java examples.forum.ForumCategories YOUR_TOKEN

package examples.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

public class ForumCategories {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumCategories <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- categories ---");
        JsonNode cats = forum.categoriesList(null, null, null);
        System.out.println("total: " + cats.path("categories").size());

        System.out.println("\n--- category #1 ---");
        try {
            JsonNode cat = forum.categoriesGet(1L);
            System.out.println(cat.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- forums ---");
        JsonNode forums = forum.forumsList(null, null, null);
        JsonNode forumsList = forums.path("forums");
        System.out.println("total: " + forumsList.size());

        long forumId = forumsList.size() > 0 ? forumsList.get(0).path("forum_id").asLong() : 1L;

        System.out.println("\n--- forum #" + forumId + " ---");
        try {
            JsonNode f = forum.forumsGet(forumId);
            System.out.println(f.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- grouped forums ---");
        try {
            JsonNode grouped = forum.forumsGrouped();
            System.out.println(grouped.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- navigation ---");
        try {
            JsonNode nav = forum.navigationList(null);
            System.out.println(nav.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- pages ---");
        try {
            JsonNode pages = forum.pagesList(null, null);
            System.out.println(pages.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followed forums ---");
        try {
            JsonNode followed = forum.forumsFollowed(null);
            System.out.println(followed.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- link forums ---");
        try {
            JsonNode links = forum.linksList();
            System.out.println(links.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

// java examples.forum.ForumCategories YOUR_TOKEN

package examples.forum;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class ForumCategories {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ForumCategories <TOKEN>");
            System.exit(1);
        }
        LolzteamClient client = LolzteamClient.create(args[0]);
        var forum = client.forum();

        System.out.println("--- categories ---");
        CategoriesListResponse cats = forum.categoriesList(null, null, null);
        System.out.println("categories: " + cats.getCategories());

        System.out.println("\n--- category #1 ---");
        try {
            CategoriesGetResponse cat = forum.categoriesGet(1L);
            System.out.println("category: " + cat.getCategory());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- forums ---");
        ForumsListResponse forums = forum.forumsList(null, null, null);
        System.out.println("forums: " + forums.getForums());

        long forumId = 1L;

        System.out.println("\n--- forum #" + forumId + " ---");
        try {
            ForumsGetResponse f = forum.forumsGet(forumId);
            System.out.println("forum: " + f.getForum());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- grouped forums ---");
        try {
            ForumsGroupedResponse grouped = forum.forumsGrouped();
            System.out.println("grouped: " + grouped);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- navigation ---");
        try {
            NavigationListResponse nav = forum.navigationList(null);
            System.out.println("navigation: " + nav);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- pages ---");
        try {
            PagesListResponse pages = forum.pagesList(null, null);
            System.out.println("pages: " + pages);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- followed forums ---");
        try {
            ForumsFollowedResponse followed = forum.forumsFollowed(null);
            System.out.println("followed: " + followed);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\n--- link forums ---");
        try {
            LinksListResponse links = forum.linksList();
            System.out.println("links: " + links);
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

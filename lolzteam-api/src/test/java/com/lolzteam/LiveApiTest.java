package com.lolzteam;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.LongNode;
import com.lolzteam.models.*;
import org.junit.jupiter.api.*;

import java.time.Duration;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Live API tests — safe GET-only endpoints.
 * No profile changes, no spending, no posting.
 * <p>
 * Run: LOLZTEAM_TOKEN=xxx mvn test -pl lolzteam-api -Dtest=LiveApiTest
 */
class LiveApiTest {

    private static LolzteamClient client;

    @BeforeAll
    static void setup() throws Exception {
        String token = System.getenv("LOLZTEAM_TOKEN");
        assumeTrue(token != null && !token.isEmpty(), "LOLZTEAM_TOKEN not set — skipping live tests");
        client = LolzteamClient.builder(token)
                .timeout(Duration.ofSeconds(30))
                .build();
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Users
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumUsersGetById() throws LolzteamException {
        UsersGetResponse resp = client.forum().usersGet(new IntNode(1), null);
        assertNotNull(resp);
        assertNotNull(resp.getUser());
        assertTrue(resp.getUser().getUserId() > 0);
    }

    @Test
    void forumUsersGetWithFields() throws LolzteamException {
        UsersGetResponse resp = client.forum().usersGet(new IntNode(1), Arrays.asList("user_id", "username"));
        assertNotNull(resp);
        assertNotNull(resp.getUser());
    }

    @Test
    void forumUsersFind() throws LolzteamException {
        UsersFindResponse resp = client.forum().usersFind("AS7RIDENIED", null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersFollowers() throws LolzteamException {
        UsersFollowersResponse resp = client.forum().usersFollowers(new IntNode(1), null, null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersFollowings() throws LolzteamException {
        UsersFollowingsResponse resp = client.forum().usersFollowings(new IntNode(1), null, null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersTrophies() throws LolzteamException {
        UsersTrophiesResponse resp = client.forum().usersTrophies(new IntNode(1));
        assertNotNull(resp);
    }

    @Test
    void forumUsersFields() throws LolzteamException {
        UsersFieldsResponse resp = client.forum().usersFields();
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Categories, Forums, Navigation
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumCategoriesListAll() throws LolzteamException {
        CategoriesListResponse resp = client.forum().categoriesList(null, null, null);
        assertNotNull(resp);
        assertNotNull(resp.getCategories());
        assertTrue(resp.getCategories().size() > 0);
    }

    @Test
    void forumCategoriesGetById() {
        try {
            CategoriesGetResponse resp = client.forum().categoriesGet(1L);
            assertNotNull(resp.getCategory());
        } catch (LolzteamException.NotFoundException e) {
            // OK — category may not exist
        } catch (LolzteamException e) {
            fail("unexpected error: " + e.getMessage());
        }
    }

    @Test
    void forumForumsListAll() throws LolzteamException {
        ForumsListResponse resp = client.forum().forumsList(null, null, null);
        assertNotNull(resp);
        assertNotNull(resp.getForums());
        assertTrue(resp.getForums().size() > 0);
    }

    @Test
    void forumForumsGrouped() throws LolzteamException {
        ForumsGroupedResponse resp = client.forum().forumsGrouped();
        assertNotNull(resp);
    }

    @Test
    void forumForumsGetById() throws LolzteamException {
        ForumsListResponse list = client.forum().forumsList(null, null, null);
        if (list.getForums() != null && list.getForums().size() > 0) {
            // Get forum_id from the first forum via toString/parse or getter
            Forum firstForum = list.getForums().get(0);
            long fid = firstForum.getForumId();
            ForumsGetResponse resp = client.forum().forumsGet(fid);
            assertNotNull(resp.getForum());
        }
    }

    @Test
    void forumFeedOptions() throws LolzteamException {
        ForumsGetFeedOptionsResponse resp = client.forum().forumsGetFeedOptions();
        assertNotNull(resp);
    }

    @Test
    void forumNavigationList() {
        try {
            client.forum().navigationList(null);
        } catch (LolzteamException.ForbiddenException e) {
            // OK — may be forbidden
        } catch (LolzteamException e) {
            // API or server errors are acceptable
        }
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Threads
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumThreadsListWithLimit() throws LolzteamException {
        ThreadsListResponse resp = client.forum().threadsList(
                null, null, null, null, null, null, null, null,
                null, null, null, null, 5L, null, null, null, null, null);
        assertNotNull(resp);
        assertNotNull(resp.getThreads());
        assertTrue(resp.getThreads().size() <= 5);
    }

    @Test
    void forumThreadsGetById() throws LolzteamException {
        ThreadsListResponse list = client.forum().threadsList(
                null, null, null, null, null, null, null, null,
                null, null, null, null, 1L, null, null, null, null, null);
        if (list.getThreads() != null && list.getThreads().size() > 0) {
            long tid = list.getThreads().get(0).getThreadId();
            ThreadsGetResponse resp = client.forum().threadsGet(tid, null);
            assertNotNull(resp.getThread());
        }
    }

    @Test
    void forumThreadsRecent() throws LolzteamException {
        ThreadsRecentResponse resp = client.forum().threadsRecent(7L, 5L, null, null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Posts
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumPostsListInThread() throws LolzteamException {
        ThreadsListResponse threads = client.forum().threadsList(
                null, null, null, null, null, null, null, null,
                null, null, null, null, 1L, null, null, null, null, null);
        if (threads.getThreads() != null && threads.getThreads().size() > 0) {
            long tid = threads.getThreads().get(0).getThreadId();
            PostsListResponse resp = client.forum().postsList(tid, null, null, 3L, null);
            assertNotNull(resp);
            assertNotNull(resp.getPosts());
            assertTrue(resp.getPosts().size() > 0);
        }
    }

    @Test
    void forumPostsGetById() throws LolzteamException {
        ThreadsListResponse threads = client.forum().threadsList(
                null, null, null, null, null, null, null, null,
                null, null, null, null, 1L, null, null, null, null, null);
        if (threads.getThreads() != null && threads.getThreads().size() > 0) {
            long tid = threads.getThreads().get(0).getThreadId();
            PostsListResponse posts = client.forum().postsList(tid, null, null, 1L, null);
            if (posts.getPosts() != null && posts.getPosts().size() > 0) {
                long pid = posts.getPosts().get(0).getPostId();
                PostsGetResponse resp = client.forum().postsGet(pid);
                assertNotNull(resp.getPost());
            }
        }
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Tags
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumTagsPopular() throws LolzteamException {
        TagsPopularResponse resp = client.forum().tagsPopular();
        assertNotNull(resp);
    }

    @Test
    void forumTagsFind() throws LolzteamException {
        TagsFindResponse resp = client.forum().tagsFind("rust");
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Chatbox
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumChatboxIndex() throws LolzteamException {
        ChatboxIndexResponse resp = client.forum().chatboxIndex(null);
        assertNotNull(resp);
    }

    @Test
    void forumChatboxOnline() {
        try {
            client.forum().chatboxOnline(new IntNode(0));
        } catch (LolzteamException.ForbiddenException e) {
            // OK
        } catch (LolzteamException e) {
            // Other errors OK
        }
    }

    @Test
    void forumChatboxLeaderboard() throws LolzteamException {
        ChatboxGetLeaderboardResponse resp = client.forum().chatboxGetLeaderboard(null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Notifications
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumNotificationsList() throws LolzteamException {
        NotificationsListResponse resp = client.forum().notificationsList(null, null, 3L);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Conversations (read-only)
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumConversationsList() {
        try {
            client.forum().conversationsList(null, null, 3L);
        } catch (LolzteamException.ForbiddenException e) {
            // OK
        } catch (LolzteamException e) {
            // Other errors acceptable
        }
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Profile
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketProfileGet() throws LolzteamException {
        ProfileGetResponse resp = client.market().profileGet(null);
        assertNotNull(resp);
        assertNotNull(resp.getUser());
        assertTrue(resp.getUser().getUserId() > 0);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Categories
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketCategoryList() throws LolzteamException {
        CategoryListResponse resp = client.market().categoryList(null);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryParamsSteam() throws LolzteamException {
        CategoryParamsResponse resp = client.market().categoryParams("steam");
        assertNotNull(resp);
    }

    @Test
    void marketCategoryGamesSteam() throws LolzteamException {
        CategoryGamesResponse resp = client.market().categoryGames("steam");
        assertNotNull(resp);
    }

    @Test
    void marketCategorySteamSearch() throws LolzteamException {
        CategorySteamResponse resp = client.market().categorySteam(
                1L, // page
                null, null, null, null, null, null, null, null, null, // 9
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null); // 9 = 9+10*10+9 = 118 nulls + 1L = 119
        assertNotNull(resp);
    }

    @Test
    void marketCategoryTelegramSearch() throws LolzteamException {
        CategoryTelegramResponse resp = client.market().categoryTelegram(
                1L, // page
                null, null, null, null, null, null, null, null, null, null, // 10: pmin..sbByMe
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null); // 6 = total 66 nulls + 1L = 67
        assertNotNull(resp);
    }

    @Test
    void marketCategoryDiscordSearch() throws LolzteamException {
        CategoryDiscordResponse resp = client.market().categoryDiscord(
                1L, // page
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null); // 10 = total 60 nulls + 1L = 61
        assertNotNull(resp);
    }

    @Test
    void marketCategoryFortniteSearch() throws LolzteamException {
        CategoryFortniteResponse resp = client.market().categoryFortnite(
                1L, // page
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null, null, null, null, null, null, null, // 10
                null, null, null, null); // 4 = total 74 nulls + 1L = 75
        assertNotNull(resp);
    }

    @Test
    void marketCategoryAllSearch() throws LolzteamException {
        JsonNode resp = client.market().categoryAll(
                1L, null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null, null,
                null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Payments & Balance
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketPaymentsCurrency() throws LolzteamException {
        PaymentsCurrencyResponse resp = client.market().paymentsCurrency();
        assertNotNull(resp);
    }

    @Test
    void marketPaymentsHistory() throws LolzteamException {
        PaymentsHistoryResponse resp = client.market().paymentsHistory(
                null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketPaymentsBalanceList() throws LolzteamException {
        JsonNode resp = client.market().paymentsBalanceList();
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Lists
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketListFavorites() throws LolzteamException {
        ItemList resp = client.market().listFavorites(
                null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketListOrders() throws LolzteamException {
        ItemList resp = client.market().listOrders(
                null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketListUserItems() throws LolzteamException {
        ItemList resp = client.market().listUser(
                null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketListViewed() throws LolzteamException {
        ItemList resp = client.market().listViewed(
                null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketListStates() throws LolzteamException {
        ListStatesResponse resp = client.market().listStates(null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Cart, Proxy, Auto-payments, Discounts
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketCartGet() throws LolzteamException {
        JsonNode resp = client.market().cartGet(
                null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void marketProxyGet() throws LolzteamException {
        ProxyGetResponse resp = client.market().proxyGet();
        assertNotNull(resp);
    }

    @Test
    void marketAutoPayments() throws LolzteamException {
        AutoPaymentsListResponse resp = client.market().autoPaymentsList();
        assertNotNull(resp);
    }

    @Test
    void marketCustomDiscounts() throws LolzteamException {
        CustomDiscountsGetResponse resp = client.market().customDiscountsGet();
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Error handling: bad token
    // ════════════════════════════════════════════════════════════════

    @Test
    void badTokenReturnsAuthError() throws Exception {
        LolzteamClient bad = LolzteamClient.builder("invalid-token-12345")
                .noRateLimit()
                .maxRetries(0)
                .timeout(Duration.ofSeconds(10))
                .build();
        try {
            bad.forum().usersGet(new IntNode(1), null);
            fail("should have thrown an exception");
        } catch (LolzteamException.AuthException e) {
            assertEquals(401, e.getStatusCode());
        } catch (LolzteamException e) {
            // Could be API error with 401 status
            assertTrue(e.getStatusCode() != null && e.getStatusCode() == 401,
                    "expected 401 but got: " + e);
        }
    }

    // ════════════════════════════════════════════════════════════════
    // Rate limiter: verify we don't get 429 with default config
    // ════════════════════════════════════════════════════════════════

    @Test
    void rateLimiterPrevents429() throws LolzteamException {
        for (int i = 0; i < 10; i++) {
            try {
                client.forum().categoriesList(null, null, null);
            } catch (LolzteamException.RateLimitedException e) {
                fail("got 429 on request " + i + ", rate limiter should prevent this");
            } catch (LolzteamException e) {
                // Other errors are OK (network, etc.)
                System.err.println("request " + i + " error (not 429): " + e.getMessage());
                break;
            }
        }
    }
}

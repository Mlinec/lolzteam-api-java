package com.lolzteam;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.*;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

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
        JsonNode resp = client.forum().usersGet(1, null);
        assertNotNull(resp);
        assertTrue(resp.has("user"));
        assertTrue(resp.get("user").get("user_id").asInt() > 0);
    }

    @Test
    void forumUsersGetWithFields() throws LolzteamException {
        JsonNode resp = client.forum().usersGet(1, java.util.Arrays.asList("user_id", "username"));
        assertNotNull(resp);
        assertEquals(1, resp.get("user").get("user_id").asInt());
    }

    @Test
    void forumUsersFind() throws LolzteamException {
        JsonNode resp = client.forum().usersFind("AS7RIDENIED", null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersFollowers() throws LolzteamException {
        JsonNode resp = client.forum().usersFollowers(1, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersFollowings() throws LolzteamException {
        JsonNode resp = client.forum().usersFollowings(1, null, null, null);
        assertNotNull(resp);
    }

    @Test
    void forumUsersTrophies() throws LolzteamException {
        JsonNode resp = client.forum().usersTrophies(1);
        assertNotNull(resp);
    }

    @Test
    void forumUsersFields() throws LolzteamException {
        JsonNode resp = client.forum().usersFields();
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Categories, Forums, Navigation
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumCategoriesListAll() throws LolzteamException {
        JsonNode resp = client.forum().categoriesList(null, null, null);
        assertNotNull(resp);
        assertTrue(resp.has("categories"));
        assertTrue(resp.get("categories").size() > 0);
    }

    @Test
    void forumCategoriesGetById() {
        try {
            JsonNode resp = client.forum().categoriesGet(1L);
            assertTrue(resp.get("category").get("category_id").asInt() > 0);
        } catch (LolzteamException.NotFoundException e) {
            // OK — category may not exist
        } catch (LolzteamException e) {
            fail("unexpected error: " + e.getMessage());
        }
    }

    @Test
    void forumForumsListAll() throws LolzteamException {
        JsonNode resp = client.forum().forumsList(null, null, null);
        assertNotNull(resp);
        assertTrue(resp.has("forums"));
        assertTrue(resp.get("forums").size() > 0);
    }

    @Test
    void forumForumsGrouped() throws LolzteamException {
        JsonNode resp = client.forum().forumsGrouped();
        assertNotNull(resp);
    }

    @Test
    void forumForumsGetById() throws LolzteamException {
        JsonNode list = client.forum().forumsList(null, null, null);
        JsonNode forums = list.get("forums");
        if (forums != null && forums.size() > 0) {
            long fid = forums.get(0).get("forum_id").asLong();
            JsonNode resp = client.forum().forumsGet(fid);
            assertTrue(resp.get("forum").get("forum_id").asLong() > 0);
        }
    }

    @Test
    void forumFeedOptions() throws LolzteamException {
        JsonNode resp = client.forum().forumsGetFeedOptions();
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
        Map<String, Object> params = new HashMap<>();
        params.put("limit", 5);
        JsonNode resp = client.forum().threadsList(params);
        assertNotNull(resp);
        assertTrue(resp.has("threads"));
        assertTrue(resp.get("threads").size() <= 5);
    }

    @Test
    void forumThreadsGetById() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        JsonNode list = client.forum().threadsList(params);
        JsonNode threads = list.get("threads");
        if (threads != null && threads.size() > 0) {
            long tid = threads.get(0).get("thread_id").asLong();
            JsonNode resp = client.forum().threadsGet(tid, null);
            assertEquals(tid, resp.get("thread").get("thread_id").asLong());
        }
    }

    @Test
    void forumThreadsRecent() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("days", 7);
        params.put("limit", 5);
        JsonNode resp = client.forum().threadsRecent(params);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Posts
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumPostsListInThread() throws LolzteamException {
        Map<String, Object> tparams = new HashMap<>();
        tparams.put("limit", 1);
        JsonNode threads = client.forum().threadsList(tparams);
        JsonNode tlist = threads.get("threads");
        if (tlist != null && tlist.size() > 0) {
            long tid = tlist.get(0).get("thread_id").asLong();
            Map<String, Object> pparams = new HashMap<>();
            pparams.put("thread_id", tid);
            pparams.put("limit", 3);
            JsonNode resp = client.forum().postsList(pparams);
            assertTrue(resp.has("posts"));
            assertTrue(resp.get("posts").size() > 0);
        }
    }

    @Test
    void forumPostsGetById() throws LolzteamException {
        Map<String, Object> tparams = new HashMap<>();
        tparams.put("limit", 1);
        JsonNode threads = client.forum().threadsList(tparams);
        JsonNode tlist = threads.get("threads");
        if (tlist != null && tlist.size() > 0) {
            long tid = tlist.get(0).get("thread_id").asLong();
            Map<String, Object> pparams = new HashMap<>();
            pparams.put("thread_id", tid);
            pparams.put("limit", 1);
            JsonNode posts = client.forum().postsList(pparams);
            JsonNode plist = posts.get("posts");
            if (plist != null && plist.size() > 0) {
                long pid = plist.get(0).get("post_id").asLong();
                JsonNode resp = client.forum().postsGet(pid);
                assertEquals(pid, resp.get("post").get("post_id").asLong());
            }
        }
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Tags
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumTagsPopular() throws LolzteamException {
        JsonNode resp = client.forum().tagsPopular();
        assertNotNull(resp);
    }

    @Test
    void forumTagsFind() throws LolzteamException {
        JsonNode resp = client.forum().tagsFind("rust");
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Chatbox
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumChatboxIndex() throws LolzteamException {
        JsonNode resp = client.forum().chatboxIndex(null);
        assertNotNull(resp);
    }

    @Test
    void forumChatboxOnline() {
        try {
            client.forum().chatboxOnline(0);
        } catch (LolzteamException.ForbiddenException e) {
            // OK
        } catch (LolzteamException e) {
            // Other errors OK
        }
    }

    @Test
    void forumChatboxLeaderboard() throws LolzteamException {
        JsonNode resp = client.forum().chatboxGetLeaderboard(null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Forum: Notifications
    // ════════════════════════════════════════════════════════════════

    @Test
    void forumNotificationsList() throws LolzteamException {
        JsonNode resp = client.forum().notificationsList(null, null, 3L);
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
        JsonNode resp = client.market().profileGet(null);
        assertNotNull(resp);
        assertTrue(resp.has("user"));
        assertTrue(resp.get("user").get("user_id").asInt() > 0);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Categories
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketCategoryList() throws LolzteamException {
        JsonNode resp = client.market().categoryList(null);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryParamsSteam() throws LolzteamException {
        JsonNode resp = client.market().categoryParams("steam");
        assertNotNull(resp);
    }

    @Test
    void marketCategoryGamesSteam() throws LolzteamException {
        JsonNode resp = client.market().categoryGames("steam");
        assertNotNull(resp);
    }

    @Test
    void marketCategorySteamSearch() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        JsonNode resp = client.market().categorySteam(params);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryTelegramSearch() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        JsonNode resp = client.market().categoryTelegram(params);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryDiscordSearch() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        JsonNode resp = client.market().categoryDiscord(params);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryFortniteSearch() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        JsonNode resp = client.market().categoryFortnite(params);
        assertNotNull(resp);
    }

    @Test
    void marketCategoryAllSearch() throws LolzteamException {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        JsonNode resp = client.market().categoryAll(params);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Payments & Balance
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketPaymentsCurrency() throws LolzteamException {
        JsonNode resp = client.market().paymentsCurrency();
        assertNotNull(resp);
    }

    @Test
    void marketPaymentsHistory() throws LolzteamException {
        JsonNode resp = client.market().paymentsHistory(Collections.emptyMap());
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
        JsonNode resp = client.market().listFavorites(Collections.emptyMap());
        assertNotNull(resp);
    }

    @Test
    void marketListOrders() throws LolzteamException {
        JsonNode resp = client.market().listOrders(Collections.emptyMap());
        assertNotNull(resp);
    }

    @Test
    void marketListUserItems() throws LolzteamException {
        JsonNode resp = client.market().listUser(Collections.emptyMap());
        assertNotNull(resp);
    }

    @Test
    void marketListViewed() throws LolzteamException {
        JsonNode resp = client.market().listViewed(Collections.emptyMap());
        assertNotNull(resp);
    }

    @Test
    void marketListStates() throws LolzteamException {
        JsonNode resp = client.market().listStates(null);
        assertNotNull(resp);
    }

    // ════════════════════════════════════════════════════════════════
    // Market: Cart, Proxy, Auto-payments, Discounts
    // ════════════════════════════════════════════════════════════════

    @Test
    void marketCartGet() throws LolzteamException {
        JsonNode resp = client.market().cartGet(Collections.emptyMap());
        assertNotNull(resp);
    }

    @Test
    void marketProxyGet() throws LolzteamException {
        JsonNode resp = client.market().proxyGet();
        assertNotNull(resp);
    }

    @Test
    void marketAutoPayments() throws LolzteamException {
        JsonNode resp = client.market().autoPaymentsList();
        assertNotNull(resp);
    }

    @Test
    void marketCustomDiscounts() throws LolzteamException {
        JsonNode resp = client.market().customDiscountsGet();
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
            bad.forum().usersGet(1, null);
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

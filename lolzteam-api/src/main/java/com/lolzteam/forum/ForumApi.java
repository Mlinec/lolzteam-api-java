package com.lolzteam.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.ApiClient;
import com.lolzteam.LolzteamException;
import com.lolzteam.models.*;
import okhttp3.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Auto-generated forum API methods.
 * DO NOT EDIT — regenerate with codegen.
 */
public class ForumApi {
    private final ApiClient client;

    public ForumApi(ApiClient client) {
        this.client = client;
    }

    public ApiClient getClient() {
        return client;
    }

    // ── Assets ──

    /**
     * Get CSS
     * <p>{@code GET /css}</p>
     * @param css The names or identifiers of the CSS selectors to retrieve. (optional)
     * @return API response as AssetsCssResponse
     * @throws LolzteamException on API errors
     */
    public AssetsCssResponse assetsCss(java.util.List<String> css) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (css != null) {
            for (Object item : css) {
                query.add(new String[]{"css", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/css",
            query,
            null,
            AssetsCssResponse.class);
    }

    // ── Batch requests ──

    /**
     * Batch
     * <p>{@code POST /batch}</p>
     * @return API response as BatchExecuteResponse
     * @throws LolzteamException on API errors
     */
    public BatchExecuteResponse batchExecute() throws LolzteamException {
        return client.request(
            "post",
            "/batch",
            null,
            null,
            BatchExecuteResponse.class);
    }

    // ── Categories ──

    /**
     * Get Category
     * <p>{@code GET /categories/{category_id}}</p>
     * @param categoryId Id of category.
     * @return API response as CategoriesGetResponse
     * @throws LolzteamException on API errors
     */
    public CategoriesGetResponse categoriesGet(Long categoryId) throws LolzteamException {
        return client.request(
            "get",
            "/categories/" + categoryId + "",
            null,
            null,
            CategoriesGetResponse.class);
    }

    /**
     * Get Categories
     * <p>{@code GET /categories}</p>
     * @param parentCategoryId Id of parent category. If exists, filter categories that are direct children of that category. (optional)
     * @param parentForumId Id of parent forum. If exists, filter categories that are direct children of that forum. (optional)
     * @param order Ordering of categories. (optional)
     * @return API response as CategoriesListResponse
     * @throws LolzteamException on API errors
     */
    public CategoriesListResponse categoriesList(Long parentCategoryId, Long parentForumId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentCategoryId != null) {
            query.add(new String[]{"parent_category_id", String.valueOf(parentCategoryId)});
        }
        if (parentForumId != null) {
            query.add(new String[]{"parent_forum_id", String.valueOf(parentForumId)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        return client.request(
            "get",
            "/categories",
            query,
            null,
            CategoriesListResponse.class);
    }

    // ── Chatbox ──

    /**
     * Unignore Chat User
     * <p>{@code DELETE /chatbox/ignore}</p>
     * @param userId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxDeleteIgnore(JsonNode userId) throws LolzteamException {
        return client.request(
            "delete",
            "/chatbox/ignore",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Delete Chat Message
     * <p>{@code DELETE /chatbox/messages}</p>
     * @param messageId Message id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxDeleteMessage(Long messageId) throws LolzteamException {
        return client.request(
            "delete",
            "/chatbox/messages",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Chat Message
     * <p>{@code PUT /chatbox/messages}</p>
     * @param messageId Message id.
     * @param message New content of the chat message.
     * @return API response as ChatboxEditMessageResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxEditMessageResponse chatboxEditMessage(Long messageId, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message_id", messageId);
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/chatbox/messages",
            null,
            body,
            ChatboxEditMessageResponse.class);
    }

    /**
     * Get Ignored Chat Users
     * <p>{@code GET /chatbox/ignore}</p>
     * @return API response as ChatboxGetIgnoreResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxGetIgnoreResponse chatboxGetIgnore() throws LolzteamException {
        return client.request(
            "get",
            "/chatbox/ignore",
            null,
            null,
            ChatboxGetIgnoreResponse.class);
    }

    /**
     * Get Chat Leaderboard
     * <p>{@code GET /chatbox/messages/leaderboard}</p>
     * @param duration Duration. (optional)
     * @return API response as ChatboxGetLeaderboardResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxGetLeaderboardResponse chatboxGetLeaderboard(String duration) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (duration != null) {
            query.add(new String[]{"duration", String.valueOf(duration)});
        }
        return client.request(
            "get",
            "/chatbox/messages/leaderboard",
            query,
            null,
            ChatboxGetLeaderboardResponse.class);
    }

    /**
     * Get Chat Messages
     * <p>{@code GET /chatbox/messages}</p>
     * @param roomId Room id.
     * @param beforeMessageId Message id to get older chat messages. (optional)
     * @return API response as ChatboxGetMessagesResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxGetMessagesResponse chatboxGetMessages(JsonNode roomId, Long beforeMessageId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"room_id", String.valueOf(roomId)});
        if (beforeMessageId != null) {
            query.add(new String[]{"before_message_id", String.valueOf(beforeMessageId)});
        }
        return client.request(
            "get",
            "/chatbox/messages",
            query,
            null,
            ChatboxGetMessagesResponse.class);
    }

    /**
     * Get Chats
     * <p>{@code GET /chatbox}</p>
     * @param roomId Room id. (optional)
     * @return API response as ChatboxIndexResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxIndexResponse chatboxIndex(JsonNode roomId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (roomId != null) {
            query.add(new String[]{"room_id", String.valueOf(roomId)});
        }
        return client.request(
            "get",
            "/chatbox",
            query,
            null,
            ChatboxIndexResponse.class);
    }

    /**
     * Get Chat Online
     * <p>{@code GET /chatbox/messages/online}</p>
     * @param roomId Room id.
     * @return API response as ChatboxOnlineResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxOnlineResponse chatboxOnline(JsonNode roomId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"room_id", String.valueOf(roomId)});
        return client.request(
            "get",
            "/chatbox/messages/online",
            query,
            null,
            ChatboxOnlineResponse.class);
    }

    /**
     * Ignore Chat User
     * <p>{@code POST /chatbox/ignore}</p>
     * @param userId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxPostIgnore(JsonNode userId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("user_id", userId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/chatbox/ignore",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Create Chat Message
     * <p>{@code POST /chatbox/messages}</p>
     * @param roomId
     * @param message Content of the chat message.
     * @param replyMessageId ID of the message being replied to. (optional)
     * @return API response as ChatboxPostMessageResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxPostMessageResponse chatboxPostMessage(JsonNode roomId, String message, Long replyMessageId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("room_id", roomId);
        if (replyMessageId != null) {
            bodyMap.put("reply_message_id", replyMessageId);
        }
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/chatbox/messages",
            null,
            body,
            ChatboxPostMessageResponse.class);
    }

    /**
     * Report Chat Message
     * <p>{@code POST /chatbox/messages/report}</p>
     * @param messageId Message id.
     * @param reason Report reason.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxReport(Long messageId, String reason) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message_id", messageId);
        bodyMap.put("reason", reason);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/chatbox/messages/report",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Chat Message Report Reasons
     * <p>{@code GET /chatbox/messages/report}</p>
     * @param messageId Message id.
     * @return API response as ChatboxReportReasonsResponse
     * @throws LolzteamException on API errors
     */
    public ChatboxReportReasonsResponse chatboxReportReasons(Long messageId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"message_id", String.valueOf(messageId)});
        return client.request(
            "get",
            "/chatbox/messages/report",
            query,
            null,
            ChatboxReportReasonsResponse.class);
    }

    // ── Conversations ──

    /**
     * Disable Conversation Alerts
     * <p>{@code DELETE /conversations/{conversation_id}/alerts}</p>
     * @param conversationId Id of conversation.
     * @return API response as ConversationsAlertsDisableResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsAlertsDisableResponse conversationsAlertsDisable(Long conversationId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/alerts",
            null,
            null,
            ConversationsAlertsDisableResponse.class);
    }

    /**
     * Enable Conversation Alerts
     * <p>{@code POST /conversations/{conversation_id}/alerts}</p>
     * @param conversationId Id of conversation.
     * @return API response as ConversationsAlertsEnableResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsAlertsEnableResponse conversationsAlertsEnable(Long conversationId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/alerts",
            null,
            null,
            ConversationsAlertsEnableResponse.class);
    }

    /**
     * Create Conversation
     * <p>{@code POST /conversations}</p>
     * @param recipientId Id of recipient. Required if **is_group=false**. (optional)
     * @param recipients List of recipients username's. Max recipients count is 10. Required if **is_group=true**. (optional)
     * @param isGroup Is group. Set **false** if personal conversation, or set **true** if group. (optional)
     * @param title The title of new conversation. Required if **is_group=1**. (optional)
     * @param openInvite Open invite. (optional)
     * @param allowEditMessages Allow edit messages. (optional)
     * @param allowStickyMessages Allow members to stick messages. (optional)
     * @param allowDeleteOwnMessages Allow members to delete their own messages. (optional)
     * @param messageBody First message. Required if **is_group**=false (optional)
     * @return API response as ConversationsCreateResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsCreateResponse conversationsCreate(Long recipientId, java.util.List<String> recipients, Boolean isGroup, String title, Boolean openInvite, Boolean allowEditMessages, Boolean allowStickyMessages, Boolean allowDeleteOwnMessages, String messageBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (recipientId != null) {
            bodyMap.put("recipient_id", recipientId);
        }
        if (recipients != null) {
            bodyMap.put("recipients", recipients);
        }
        if (isGroup != null) {
            bodyMap.put("is_group", isGroup);
        }
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (openInvite != null) {
            bodyMap.put("open_invite", openInvite);
        }
        if (allowEditMessages != null) {
            bodyMap.put("allow_edit_messages", allowEditMessages);
        }
        if (allowStickyMessages != null) {
            bodyMap.put("allow_sticky_messages", allowStickyMessages);
        }
        if (allowDeleteOwnMessages != null) {
            bodyMap.put("allow_delete_own_messages", allowDeleteOwnMessages);
        }
        if (messageBody != null) {
            bodyMap.put("message_body", messageBody);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations",
            null,
            body,
            ConversationsCreateResponse.class);
    }

    /**
     * Leave Conversation
     * <p>{@code DELETE /conversations}</p>
     * @param conversationId Id of conversation.
     * @param deleteType Deletion type.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsDelete(Long conversationId, String deleteType) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Conversation
     * <p>{@code GET /conversations/{conversation_id}}</p>
     * @param conversationId Id of conversation.
     * @return API response as ConversationsGetResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsGetResponse conversationsGet(Long conversationId) throws LolzteamException {
        return client.request(
            "get",
            "/conversations/" + conversationId + "",
            null,
            null,
            ConversationsGetResponse.class);
    }

    /**
     * Invite Users to Conversation
     * <p>{@code POST /conversations/{conversation_id}/invite}</p>
     * @param conversationId Id of conversation.
     * @param recipients List of recipients username's.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsInvite(Long conversationId, java.util.List<String> recipients) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("recipients", recipients);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/" + conversationId + "/invite",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Kick User from Conversation
     * <p>{@code POST /conversations/{conversation_id}/kick}</p>
     * @param conversationId Id of conversation.
     * @param userId Id of user to kick from conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsKick(Long conversationId, Long userId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("user_id", userId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/" + conversationId + "/kick",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Conversations
     * <p>{@code GET /conversations}</p>
     * @param folder Filter conversations by folder. (optional)
     * @param page Page number of conversations. (optional)
     * @param limit Number of conversations in a page. (optional)
     * @return API response as ConversationsListResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsListResponse conversationsList(String folder, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (folder != null) {
            query.add(new String[]{"folder", String.valueOf(folder)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/conversations",
            query,
            null,
            ConversationsListResponse.class);
    }

    /**
     * Create Conversation Message
     * <p>{@code POST /conversations/{conversation_id}/messages}</p>
     * @param conversationId Id of conversation.
     * @param messageBody Content of the new message.
     * @param replyMessageId ID of the message being replied to. (optional)
     * @return API response as ConversationsMessagesCreateResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsMessagesCreateResponse conversationsMessagesCreate(Long conversationId, String messageBody, Long replyMessageId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (replyMessageId != null) {
            bodyMap.put("reply_message_id", replyMessageId);
        }
        bodyMap.put("message_body", messageBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/" + conversationId + "/messages",
            null,
            body,
            ConversationsMessagesCreateResponse.class);
    }

    /**
     * Delete Conversation Message
     * <p>{@code DELETE /conversations/{conversation_id}/messages/{message_id}}</p>
     * @param conversationId Id of conversation.
     * @param messageId Id of message.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesDelete(Long conversationId, Long messageId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/messages/" + messageId + "",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Conversation Message
     * <p>{@code PUT /conversations/{conversation_id}/messages/{message_id}}</p>
     * @param conversationId Id of conversation.
     * @param messageId Id of message.
     * @param messageBody New content of the message.
     * @return API response as ConversationsMessagesEditResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsMessagesEditResponse conversationsMessagesEdit(Long conversationId, Long messageId, String messageBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message_body", messageBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/conversations/" + conversationId + "/messages/" + messageId + "",
            null,
            body,
            ConversationsMessagesEditResponse.class);
    }

    /**
     * Get Conversation Message
     * <p>{@code GET /conversations/messages/{message_id}}</p>
     * @param messageId Id of message.
     * @return API response as ConversationsMessagesGetResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsMessagesGetResponse conversationsMessagesGet(Long messageId) throws LolzteamException {
        return client.request(
            "get",
            "/conversations/messages/" + messageId + "",
            null,
            null,
            ConversationsMessagesGetResponse.class);
    }

    /**
     * Get Conversation Messages
     * <p>{@code GET /conversations/{conversation_id}/messages}</p>
     * @param conversationId Id of conversation.
     * @param page Page number of messages. (optional)
     * @param limit Number of messages in a page. (optional)
     * @param order Ordering of messages. (optional)
     * @param before Date to get older messages. (optional)
     * @param after Date to get newer messages. (optional)
     * @return API response as ConversationsMessagesListResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsMessagesListResponse conversationsMessagesList(Long conversationId, Long page, Long limit, String order, Long before, Long after) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        if (before != null) {
            query.add(new String[]{"before", String.valueOf(before)});
        }
        if (after != null) {
            query.add(new String[]{"after", String.valueOf(after)});
        }
        return client.request(
            "get",
            "/conversations/" + conversationId + "/messages",
            query,
            null,
            ConversationsMessagesListResponse.class);
    }

    /**
     * Stick Conversation Message
     * <p>{@code POST /conversations/{conversation_id}/messages/{message_id}/stick}</p>
     * @param conversationId Id of conversation.
     * @param messageId Id of message.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesStick(Long conversationId, Long messageId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/messages/" + messageId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unstick Conversation Message
     * <p>{@code DELETE /conversations/{conversation_id}/messages/{message_id}/stick}</p>
     * @param conversationId Id of conversation.
     * @param messageId Id of message.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesUnstick(Long conversationId, Long messageId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/messages/" + messageId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Read a Conversation
     * <p>{@code POST /conversations/{conversation_id}/read}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsRead(Long conversationId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/read",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Read All Conversations
     * <p>{@code POST /conversations/read-all}</p>
     * @return API response as ConversationsReadAllResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsReadAllResponse conversationsReadAll() throws LolzteamException {
        return client.request(
            "post",
            "/conversations/read-all",
            null,
            null,
            ConversationsReadAllResponse.class);
    }

    /**
     * Send Content To Saved Messages
     * <p>{@code POST /conversations/save}</p>
     * @param link Content url.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsSave(String link) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("link", link);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/save",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Search Conversations Messages
     * <p>{@code POST /conversations/search}</p>
     * @param q Search query string. (optional)
     * @param conversationId Id of conversation. (optional)
     * @param searchRecipients Search for recipients. (optional)
     * @return API response as ConversationsSearchResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsSearchResponse conversationsSearch(String q, Long conversationId, Boolean searchRecipients) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        if (conversationId != null) {
            bodyMap.put("conversation_id", conversationId);
        }
        if (searchRecipients != null) {
            bodyMap.put("search_recipients", searchRecipients);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/search",
            null,
            body,
            ConversationsSearchResponse.class);
    }

    /**
     * Star Conversation
     * <p>{@code POST /conversations/{conversation_id}/star}</p>
     * @param conversationId Id of conversation.
     * @return API response as ConversationsStarResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsStarResponse conversationsStar(Long conversationId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/star",
            null,
            null,
            ConversationsStarResponse.class);
    }

    /**
     * Start Conversation
     * <p>{@code POST /conversations/start}</p>
     * @param userId
     * @return API response as ConversationsStartResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsStartResponse conversationsStart(JsonNode userId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("user_id", userId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/start",
            null,
            body,
            ConversationsStartResponse.class);
    }

    /**
     * Unstar Conversation
     * <p>{@code DELETE /conversations/{conversation_id}/star}</p>
     * @param conversationId Id of conversation.
     * @return API response as ConversationsUnstarResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsUnstarResponse conversationsUnstar(Long conversationId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/star",
            null,
            null,
            ConversationsUnstarResponse.class);
    }

    /**
     * Edit Conversation
     * <p>{@code PUT /conversations}</p>
     * @param conversationId Id of conversation.
     * @param title New conversation title. (optional)
     * @param openInvite Allow members to invite others. (optional)
     * @param historyOpen Make conversation history visible to new members. (optional)
     * @param allowEditMessages Allow members to edit their own messages. (optional)
     * @param allowStickyMessages Allow members to stick messages. (optional)
     * @param allowDeleteOwnMessages Allow members to delete their own messages. (optional)
     * @return API response as ConversationsUpdateResponse
     * @throws LolzteamException on API errors
     */
    public ConversationsUpdateResponse conversationsUpdate(Long conversationId, String title, Boolean openInvite, Boolean historyOpen, Boolean allowEditMessages, Boolean allowStickyMessages, Boolean allowDeleteOwnMessages) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("conversation_id", conversationId);
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (openInvite != null) {
            bodyMap.put("open_invite", openInvite);
        }
        if (historyOpen != null) {
            bodyMap.put("history_open", historyOpen);
        }
        if (allowEditMessages != null) {
            bodyMap.put("allow_edit_messages", allowEditMessages);
        }
        if (allowStickyMessages != null) {
            bodyMap.put("allow_sticky_messages", allowStickyMessages);
        }
        if (allowDeleteOwnMessages != null) {
            bodyMap.put("allow_delete_own_messages", allowDeleteOwnMessages);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/conversations",
            null,
            body,
            ConversationsUpdateResponse.class);
    }

    // ── Forms ──

    /**
     * Create Form
     * <p>{@code POST /forms/save}</p>
     * @param formId Form ID
     * @param fields
     * @return API response as FormsCreateResponse
     * @throws LolzteamException on API errors
     */
    public FormsCreateResponse formsCreate(Long formId, JsonNode fields) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("form_id", formId);
        bodyMap.put("fields", fields);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/forms/save",
            null,
            body,
            FormsCreateResponse.class);
    }

    /**
     * Get Forms List
     * <p>{@code GET /forms}</p>
     * @param page Page number of forms. (optional)
     * @return API response as FormsListResponse
     * @throws LolzteamException on API errors
     */
    public FormsListResponse formsList(Long page) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        return client.request(
            "get",
            "/forms",
            query,
            null,
            FormsListResponse.class);
    }

    // ── Forums ──

    /**
     * Edit Feed Options
     * <p>{@code PUT /forums/feed/options}</p>
     * @param nodeIds Array of forum ids to exclude from the feed. (optional)
     * @param keywords List of keywords to exclude specific threads from the feed. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsEditFeedOptions(java.util.List<Long> nodeIds, java.util.List<String> keywords) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (nodeIds != null) {
            bodyMap.put("node_ids", nodeIds);
        }
        if (keywords != null) {
            bodyMap.put("keywords", keywords);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/forums/feed/options",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Follow Forum
     * <p>{@code POST /forums/{forum_id}/followers}</p>
     * @param forumId Id of forum.
     * @param post Whether to receive notification for post. (optional)
     * @param alert Whether to receive notification as alert. (optional)
     * @param email Whether to receive notification as email. (optional)
     * @param prefixIds Prefix ids. (optional)
     * @param minimalContestAmount Minimal contest amount. (Only for 766 forumId) (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsFollow(Long forumId, Boolean post, Boolean alert, Boolean email, java.util.List<Long> prefixIds, Long minimalContestAmount) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (post != null) {
            bodyMap.put("post", post);
        }
        if (alert != null) {
            bodyMap.put("alert", alert);
        }
        if (email != null) {
            bodyMap.put("email", email);
        }
        if (prefixIds != null) {
            bodyMap.put("prefix_ids", prefixIds);
        }
        if (minimalContestAmount != null) {
            bodyMap.put("minimal_contest_amount", minimalContestAmount);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/forums/" + forumId + "/followers",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Followed Forums
     * <p>{@code GET /forums/followed}</p>
     * @param total If included in the request, only the forum count is returned as **forums_total**. (optional)
     * @return API response as ForumsFollowedResponse
     * @throws LolzteamException on API errors
     */
    public ForumsFollowedResponse forumsFollowed(Boolean total) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) {
            query.add(new String[]{"total", String.valueOf(total)});
        }
        return client.request(
            "get",
            "/forums/followed",
            query,
            null,
            ForumsFollowedResponse.class);
    }

    /**
     * Get Followers
     * <p>{@code GET /forums/{forum_id}/followers}</p>
     * @param forumId Id of forum.
     * @return API response as ForumsFollowersResponse
     * @throws LolzteamException on API errors
     */
    public ForumsFollowersResponse forumsFollowers(Long forumId) throws LolzteamException {
        return client.request(
            "get",
            "/forums/" + forumId + "/followers",
            null,
            null,
            ForumsFollowersResponse.class);
    }

    /**
     * Get Forum
     * <p>{@code GET /forums/{forum_id}}</p>
     * @param forumId Id of forum.
     * @return API response as ForumsGetResponse
     * @throws LolzteamException on API errors
     */
    public ForumsGetResponse forumsGet(Long forumId) throws LolzteamException {
        return client.request(
            "get",
            "/forums/" + forumId + "",
            null,
            null,
            ForumsGetResponse.class);
    }

    /**
     * Get Feed Options
     * <p>{@code GET /forums/feed/options}</p>
     * @return API response as ForumsGetFeedOptionsResponse
     * @throws LolzteamException on API errors
     */
    public ForumsGetFeedOptionsResponse forumsGetFeedOptions() throws LolzteamException {
        return client.request(
            "get",
            "/forums/feed/options",
            null,
            null,
            ForumsGetFeedOptionsResponse.class);
    }

    /**
     * Get Forums Tree
     * <p>{@code GET /forums/grouped}</p>
     * @return API response as ForumsGroupedResponse
     * @throws LolzteamException on API errors
     */
    public ForumsGroupedResponse forumsGrouped() throws LolzteamException {
        return client.request(
            "get",
            "/forums/grouped",
            null,
            null,
            ForumsGroupedResponse.class);
    }

    /**
     * Get Forums
     * <p>{@code GET /forums}</p>
     * @param parentCategoryId Id of parent category. If exists, filter forums that are direct children of that category. (optional)
     * @param parentForumId Id of parent forum. If exists, filter forums that are direct children of that forum. (optional)
     * @param order Ordering of forums. (optional)
     * @return API response as ForumsListResponse
     * @throws LolzteamException on API errors
     */
    public ForumsListResponse forumsList(Long parentCategoryId, Long parentForumId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentCategoryId != null) {
            query.add(new String[]{"parent_category_id", String.valueOf(parentCategoryId)});
        }
        if (parentForumId != null) {
            query.add(new String[]{"parent_forum_id", String.valueOf(parentForumId)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        return client.request(
            "get",
            "/forums",
            query,
            null,
            ForumsListResponse.class);
    }

    /**
     * Unfollow Forum
     * <p>{@code DELETE /forums/{forum_id}/followers}</p>
     * @param forumId Id of forum.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsUnfollow(Long forumId) throws LolzteamException {
        return client.request(
            "delete",
            "/forums/" + forumId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    // ── Link Forums ──

    /**
     * Get Link Forum
     * <p>{@code GET /link-forums/{link_id}}</p>
     * @param linkId Id of link forum.
     * @return API response as LinksGetResponse
     * @throws LolzteamException on API errors
     */
    public LinksGetResponse linksGet(Long linkId) throws LolzteamException {
        return client.request(
            "get",
            "/link-forums/" + linkId + "",
            null,
            null,
            LinksGetResponse.class);
    }

    /**
     * Get Links Forum
     * <p>{@code GET /link-forums}</p>
     * @return API response as LinksListResponse
     * @throws LolzteamException on API errors
     */
    public LinksListResponse linksList() throws LolzteamException {
        return client.request(
            "get",
            "/link-forums",
            null,
            null,
            LinksListResponse.class);
    }

    // ── Navigation ──

    /**
     * Get Navigation
     * <p>{@code GET /navigation}</p>
     * @param parent Id of parent element. If exists, filter elements that are direct children of that element. (optional)
     * @return API response as NavigationListResponse
     * @throws LolzteamException on API errors
     */
    public NavigationListResponse navigationList(Long parent) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parent != null) {
            query.add(new String[]{"parent", String.valueOf(parent)});
        }
        return client.request(
            "get",
            "/navigation",
            query,
            null,
            NavigationListResponse.class);
    }

    // ── Notifications ──

    /**
     * Get Notification
     * <p>{@code GET /notifications/{notification_id}/content}</p>
     * @param notificationId Id of notification.
     * @return API response as NotificationsGetResponse
     * @throws LolzteamException on API errors
     */
    public NotificationsGetResponse notificationsGet(Long notificationId) throws LolzteamException {
        return client.request(
            "get",
            "/notifications/" + notificationId + "/content",
            null,
            null,
            NotificationsGetResponse.class);
    }

    /**
     * Get Notifications
     * <p>{@code GET /notifications}</p>
     * @param type Filter notifications by their type. (optional)
     * @param page Page number of notifications. (optional)
     * @param limit Number of notifications in a page. (optional)
     * @return API response as NotificationsListResponse
     * @throws LolzteamException on API errors
     */
    public NotificationsListResponse notificationsList(String type, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/notifications",
            query,
            null,
            NotificationsListResponse.class);
    }

    /**
     * Mark Notification Read
     * <p>{@code POST /notifications/read}</p>
     * @param notificationId If notification_id is omitted, it's mark all existing notifications as read. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode notificationsRead(Long notificationId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (notificationId != null) {
            bodyMap.put("notification_id", notificationId);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/notifications/read",
            null,
            body,
            JsonNode.class);
    }

    // ── Authentication ──

    /**
     * Get Access Token
     * <p>{@code POST /oauth/token}</p>
     * @param grantType Grant type.
     * @param clientId Client ID.
     * @param clientSecret Client secret.
     * @param scope Scope. (optional)
     * @param code Authorization code. (optional)
     * @param redirectUri Redirect URI. (optional)
     * @param refreshToken Refresh token. (optional)
     * @param username Account username/email. (optional)
     * @param password Account password. (optional)
     * @return API response as OAuthTokenResponse
     * @throws LolzteamException on API errors
     */
    public OAuthTokenResponse oAuthToken(String grantType, String clientId, String clientSecret, java.util.List<String> scope, String code, String redirectUri, String refreshToken, String username, String password) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder()
            .setType(MultipartBody.FORM);
        bodyBuilder.addFormDataPart("grant_type", String.valueOf(grantType));
        bodyBuilder.addFormDataPart("client_id", String.valueOf(clientId));
        bodyBuilder.addFormDataPart("client_secret", String.valueOf(clientSecret));
        if (scope != null) {
            for (Object item : scope) {
                bodyBuilder.addFormDataPart("scope", String.valueOf(item));
            }
        }
        if (code != null) {
            bodyBuilder.addFormDataPart("code", String.valueOf(code));
        }
        if (redirectUri != null) {
            bodyBuilder.addFormDataPart("redirect_uri", String.valueOf(redirectUri));
        }
        if (refreshToken != null) {
            bodyBuilder.addFormDataPart("refresh_token", String.valueOf(refreshToken));
        }
        if (username != null) {
            bodyBuilder.addFormDataPart("username", String.valueOf(username));
        }
        if (password != null) {
            bodyBuilder.addFormDataPart("password", String.valueOf(password));
        }
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/oauth/token",
            null,
            body,
            OAuthTokenResponse.class);
    }

    // ── Pages ──

    /**
     * Get Page
     * <p>{@code GET /pages/{page_id}}</p>
     * @param pageId Id of page.
     * @return API response as PagesGetResponse
     * @throws LolzteamException on API errors
     */
    public PagesGetResponse pagesGet(Long pageId) throws LolzteamException {
        return client.request(
            "get",
            "/pages/" + pageId + "",
            null,
            null,
            PagesGetResponse.class);
    }

    /**
     * Get Pages
     * <p>{@code GET /pages}</p>
     * @param parentPageId Id of parent page. If exists, filter pages that are direct children of that page. (optional)
     * @param order Ordering of pages. (optional)
     * @return API response as PagesListResponse
     * @throws LolzteamException on API errors
     */
    public PagesListResponse pagesList(Long parentPageId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentPageId != null) {
            query.add(new String[]{"parent_page_id", String.valueOf(parentPageId)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        return client.request(
            "get",
            "/pages",
            query,
            null,
            PagesListResponse.class);
    }

    // ── Post comments ──

    /**
     * Create Post Comment
     * <p>{@code POST /posts/comments}</p>
     * @param postId Id of post.
     * @param commentBody Content of the a post comment.
     * @return API response as PostsCommentsCreateResponse
     * @throws LolzteamException on API errors
     */
    public PostsCommentsCreateResponse postsCommentsCreate(Long postId, String commentBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_id", postId);
        bodyMap.put("comment_body", commentBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts/comments",
            null,
            body,
            PostsCommentsCreateResponse.class);
    }

    /**
     * Delete Post Comment
     * <p>{@code DELETE /posts/comments}</p>
     * @param postCommentId Id of post comment.
     * @param reason Reason of a post comment removal. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCommentsDelete(Long postCommentId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/posts/comments",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Post Comment
     * <p>{@code PUT /posts/comments}</p>
     * @param postCommentId Id of post.
     * @param commentBody Content of the new post comment.
     * @return API response as PostsCommentsEditResponse
     * @throws LolzteamException on API errors
     */
    public PostsCommentsEditResponse postsCommentsEdit(Long postCommentId, String commentBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_comment_id", postCommentId);
        bodyMap.put("comment_body", commentBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/posts/comments",
            null,
            body,
            PostsCommentsEditResponse.class);
    }

    /**
     * Get Post Comments
     * <p>{@code GET /posts/comments}</p>
     * @param postId Id of post.
     * @param before The time in milliseconds (e.g. 1652177794083) before last comment date. (optional)
     * @param beforeComment Comment id to get older comments. (optional)
     * @return API response as PostsCommentsGetResponse
     * @throws LolzteamException on API errors
     */
    public PostsCommentsGetResponse postsCommentsGet(Long postId, Long before, Long beforeComment) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"post_id", String.valueOf(postId)});
        if (before != null) {
            query.add(new String[]{"before", String.valueOf(before)});
        }
        if (beforeComment != null) {
            query.add(new String[]{"before_comment", String.valueOf(beforeComment)});
        }
        return client.request(
            "get",
            "/posts/comments",
            query,
            null,
            PostsCommentsGetResponse.class);
    }

    // ── Posts ──

    /**
     * Report Post Comment
     * <p>{@code POST /posts/comments/report}</p>
     * @param postCommentId Id of post comment.
     * @param message Reason of the report.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCommentsReport(Long postCommentId, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_comment_id", postCommentId);
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts/comments/report",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Create Post
     * <p>{@code POST /posts}</p>
     * @param postBody Content of the new post.
     * @param threadId Id of the target thread. **quote_post_id** can be skipped if this parameter is provided. (optional)
     * @param quotePostId Id of the quote post. **thread_id** can be skipped if this parameter is provided. (optional)
     * @return API response as PostsCreateResponse
     * @throws LolzteamException on API errors
     */
    public PostsCreateResponse postsCreate(String postBody, Long threadId, Long quotePostId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_body", postBody);
        if (threadId != null) {
            bodyMap.put("thread_id", threadId);
        }
        if (quotePostId != null) {
            bodyMap.put("quote_post_id", quotePostId);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts",
            null,
            body,
            PostsCreateResponse.class);
    }

    /**
     * Delete Post
     * <p>{@code DELETE /posts/{post_id}}</p>
     * @param postId Id of post.
     * @param reason Reason of the post removal. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsDelete(Long postId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/posts/" + postId + "",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Post
     * <p>{@code PUT /posts/{post_id}}</p>
     * @param postId Id of post.
     * @param postBody Content of the post. (optional)
     * @return API response as PostsEditResponse
     * @throws LolzteamException on API errors
     */
    public PostsEditResponse postsEdit(Long postId, String postBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (postBody != null) {
            bodyMap.put("post_body", postBody);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/posts/" + postId + "",
            null,
            body,
            PostsEditResponse.class);
    }

    /**
     * Get Post
     * <p>{@code GET /posts/{post_id}}</p>
     * @param postId Id of post.
     * @return API response as PostsGetResponse
     * @throws LolzteamException on API errors
     */
    public PostsGetResponse postsGet(Long postId) throws LolzteamException {
        return client.request(
            "get",
            "/posts/" + postId + "",
            null,
            null,
            PostsGetResponse.class);
    }

    /**
     * Like Post
     * <p>{@code POST /posts/{post_id}/likes}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsLike(Long postId) throws LolzteamException {
        return client.request(
            "post",
            "/posts/" + postId + "/likes",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Post Likes
     * <p>{@code GET /posts/{post_id}/likes}</p>
     * @param postId Id of post.
     * @param page Page number of users. (optional)
     * @param limit Number of users in a page. (optional)
     * @return API response as PostsLikesResponse
     * @throws LolzteamException on API errors
     */
    public PostsLikesResponse postsLikes(Long postId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/posts/" + postId + "/likes",
            query,
            null,
            PostsLikesResponse.class);
    }

    /**
     * Get Posts
     * <p>{@code GET /posts}</p>
     * @param threadId Id of the containing thread. (optional)
     * @param pageOfPostId Id of a post, posts that are in the same page with the specified post will be returned. **thread_id** may be skipped. (optional)
     * @param page Page number of posts. (optional)
     * @param limit Number of posts in a page. (optional)
     * @param order Ordering of posts. (optional)
     * @return API response as PostsListResponse
     * @throws LolzteamException on API errors
     */
    public PostsListResponse postsList(Long threadId, Long pageOfPostId, Long page, Long limit, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (threadId != null) {
            query.add(new String[]{"thread_id", String.valueOf(threadId)});
        }
        if (pageOfPostId != null) {
            query.add(new String[]{"page_of_post_id", String.valueOf(pageOfPostId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        return client.request(
            "get",
            "/posts",
            query,
            null,
            PostsListResponse.class);
    }

    /**
     * Report Post
     * <p>{@code POST /posts/{post_id}/report}</p>
     * @param postId Id of post.
     * @param message Reason of the report.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsReport(Long postId, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts/" + postId + "/report",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Post Report Reasons
     * <p>{@code GET /posts/{post_id}/report}</p>
     * @param postId Id of post.
     * @return API response as PostsReportReasonsResponse
     * @throws LolzteamException on API errors
     */
    public PostsReportReasonsResponse postsReportReasons(Long postId) throws LolzteamException {
        return client.request(
            "get",
            "/posts/" + postId + "/report",
            null,
            null,
            PostsReportReasonsResponse.class);
    }

    /**
     * Unlike Post
     * <p>{@code DELETE /posts/{post_id}/likes}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsUnlike(Long postId) throws LolzteamException {
        return client.request(
            "delete",
            "/posts/" + postId + "/likes",
            null,
            null,
            JsonNode.class);
    }

    // ── Profile Post Comments ──

    /**
     * Create Profile Post Comment
     * <p>{@code POST /profile-posts/comments}</p>
     * @param profilePostId Id of profile post.
     * @param commentBody Content of the new profile post comment.
     * @return API response as ProfilePostsCommentsCreateResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsCommentsCreateResponse profilePostsCommentsCreate(Long profilePostId, String commentBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("profile_post_id", profilePostId);
        bodyMap.put("comment_body", commentBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts/comments",
            null,
            body,
            ProfilePostsCommentsCreateResponse.class);
    }

    /**
     * Delete Profile Post Comment
     * <p>{@code DELETE /profile-posts/comments}</p>
     * @param commentId Id of profile post comment.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsDelete(Long commentId) throws LolzteamException {
        return client.request(
            "delete",
            "/profile-posts/comments",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Profile Post Comment
     * <p>{@code PUT /profile-posts/comments}</p>
     * @param commentId Id of profile post comment.
     * @param commentBody New content for the profile post comment.
     * @return API response as ProfilePostsCommentsEditResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsCommentsEditResponse profilePostsCommentsEdit(Long commentId, String commentBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("comment_id", commentId);
        bodyMap.put("comment_body", commentBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/profile-posts/comments",
            null,
            body,
            ProfilePostsCommentsEditResponse.class);
    }

    /**
     * Get Profile Post Comment
     * <p>{@code GET /profile-posts/{profile_post_id}/comments/{comment_id}}</p>
     * @param profilePostId Id of profile post.
     * @param commentId Id of profile post comment.
     * @return API response as ProfilePostsCommentsGetResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsCommentsGetResponse profilePostsCommentsGet(Long profilePostId, Long commentId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/comments/" + commentId + "",
            null,
            null,
            ProfilePostsCommentsGetResponse.class);
    }

    /**
     * Get Profile Post Comments
     * <p>{@code GET /profile-posts/comments}</p>
     * @param profilePostId Id of profile post.
     * @param before Date to get older comments. Please note that this entry point does not support the page parameter but it still does support **limit**. (optional)
     * @param limit Number of profile posts in a page. (optional)
     * @return API response as ProfilePostsCommentsListResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsCommentsListResponse profilePostsCommentsList(Long profilePostId, Long before, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"profile_post_id", String.valueOf(profilePostId)});
        if (before != null) {
            query.add(new String[]{"before", String.valueOf(before)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/profile-posts/comments",
            query,
            null,
            ProfilePostsCommentsListResponse.class);
    }

    /**
     * Report a Profile Post Comment
     * <p>{@code POST /profile-posts/comments/{comment_id}/report}</p>
     * @param commentId Id of profile post comment.
     * @param message Reason of the report.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsReport(Long commentId, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts/comments/" + commentId + "/report",
            null,
            body,
            JsonNode.class);
    }

    // ── Profile Posts ──

    /**
     * Create Profile Post
     * <p>{@code POST /profile-posts}</p>
     * @param userId
     * @param postBody Content of a profile post.
     * @return API response as ProfilePostsCreateResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsCreateResponse profilePostsCreate(JsonNode userId, String postBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("user_id", userId);
        bodyMap.put("post_body", postBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts",
            null,
            body,
            ProfilePostsCreateResponse.class);
    }

    /**
     * Delete Profile Post
     * <p>{@code DELETE /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @param reason Reason of the profile post removal. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsDelete(Long profilePostId, String reason) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (reason != null) {
            query.add(new String[]{"reason", String.valueOf(reason)});
        }
        return client.request(
            "delete",
            "/profile-posts/" + profilePostId + "",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Edit Profile Post
     * <p>{@code PUT /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @param postBody New content of the profile post. (optional)
     * @param disableComments Disable comments. (optional)
     * @return API response as ProfilePostsEditResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsEditResponse profilePostsEdit(Long profilePostId, String postBody, Boolean disableComments) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (postBody != null) {
            bodyMap.put("post_body", postBody);
        }
        if (disableComments != null) {
            bodyMap.put("disable_comments", disableComments);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/profile-posts/" + profilePostId + "",
            null,
            body,
            ProfilePostsEditResponse.class);
    }

    /**
     * Get Profile Post
     * <p>{@code GET /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @return API response as ProfilePostsGetResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsGetResponse profilePostsGet(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "",
            null,
            null,
            ProfilePostsGetResponse.class);
    }

    /**
     * Like Profile Post
     * <p>{@code POST /profile-posts/{profile_post_id}/likes}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsLike(Long profilePostId) throws LolzteamException {
        return client.request(
            "post",
            "/profile-posts/" + profilePostId + "/likes",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Profile Post Likes
     * <p>{@code GET /profile-posts/{profile_post_id}/likes}</p>
     * @param profilePostId Id of profile post.
     * @return API response as ProfilePostsLikesResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsLikesResponse profilePostsLikes(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/likes",
            null,
            null,
            ProfilePostsLikesResponse.class);
    }

    /**
     * Get Profile Posts
     * <p>{@code GET /users/{user_id}/profile-posts}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param postsUserId Filter to get only posts from the specified user. (optional)
     * @param page Page number of contents. (optional)
     * @param limit Number of contents in a page. (optional)
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as ProfilePostsListResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsListResponse profilePostsList(JsonNode userId, Long postsUserId, Long page, Long limit, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (postsUserId != null) {
            query.add(new String[]{"posts_user_id", String.valueOf(postsUserId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/users/" + userId + "/profile-posts",
            query,
            null,
            ProfilePostsListResponse.class);
    }

    /**
     * Report a Profile Post
     * <p>{@code POST /profile-posts/{profile_post_id}/report}</p>
     * @param profilePostId Id of profile post.
     * @param message Reason of the report.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsReport(Long profilePostId, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("message", message);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts/" + profilePostId + "/report",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Profile Post Report Reasons
     * <p>{@code GET /profile-posts/{profile_post_id}/report}</p>
     * @param profilePostId Id of profile post.
     * @return API response as ProfilePostsReportReasonsResponse
     * @throws LolzteamException on API errors
     */
    public ProfilePostsReportReasonsResponse profilePostsReportReasons(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/report",
            null,
            null,
            ProfilePostsReportReasonsResponse.class);
    }

    /**
     * Stick Profile Post
     * <p>{@code POST /profile-posts/{profile_post_id}/stick}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsStick(Long profilePostId) throws LolzteamException {
        return client.request(
            "post",
            "/profile-posts/" + profilePostId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unlike Profile Post
     * <p>{@code DELETE /profile-posts/{profile_post_id}/likes}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsUnlike(Long profilePostId) throws LolzteamException {
        return client.request(
            "delete",
            "/profile-posts/" + profilePostId + "/likes",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unstick Profile Post
     * <p>{@code DELETE /profile-posts/{profile_post_id}/stick}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsUnstick(Long profilePostId) throws LolzteamException {
        return client.request(
            "delete",
            "/profile-posts/" + profilePostId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    // ── Searching ──

    /**
     * Search
     * <p>{@code POST /search}</p>
     * @param q Search query. Can be skipped if **user_id** is set. (optional)
     * @param tag Tag to search for tagged contents. (optional)
     * @param forumId Id of the container forum to search for contents. Child forums of the specified forum will be included in the search. (optional)
     * @param userId (optional)
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @return API response as SearchAllResponse
     * @throws LolzteamException on API errors
     */
    public SearchAllResponse searchAll(String q, String tag, Long forumId, JsonNode userId, Long page, Long limit) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        if (tag != null) {
            bodyMap.put("tag", tag);
        }
        if (forumId != null) {
            bodyMap.put("forum_id", forumId);
        }
        if (userId != null) {
            bodyMap.put("user_id", userId);
        }
        if (page != null) {
            bodyMap.put("page", page);
        }
        if (limit != null) {
            bodyMap.put("limit", limit);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search",
            null,
            body,
            SearchAllResponse.class);
    }

    /**
     * Search Post
     * <p>{@code POST /search/posts}</p>
     * @param q Search query. Can be skipped if **user_id** is set. (optional)
     * @param tag Tag to search for tagged contents. (optional)
     * @param forumId Id of the container forum to search for contents. Child forums of the specified forum will be included in the search. (optional)
     * @param userId (optional)
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @param dataLimit Number of post data to be returned. (optional)
     * @return API response as SearchPostsResponse
     * @throws LolzteamException on API errors
     */
    public SearchPostsResponse searchPosts(String q, String tag, Long forumId, JsonNode userId, Long page, Long limit, Long dataLimit) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        if (tag != null) {
            bodyMap.put("tag", tag);
        }
        if (forumId != null) {
            bodyMap.put("forum_id", forumId);
        }
        if (userId != null) {
            bodyMap.put("user_id", userId);
        }
        if (page != null) {
            bodyMap.put("page", page);
        }
        if (limit != null) {
            bodyMap.put("limit", limit);
        }
        if (dataLimit != null) {
            bodyMap.put("data_limit", dataLimit);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/posts",
            null,
            body,
            SearchPostsResponse.class);
    }

    /**
     * Search Profile Posts
     * <p>{@code POST /search/profile-posts}</p>
     * @param q Search query. Can be skipped if **user_id** is set. (optional)
     * @param userId User ID to filter profile posts. (optional)
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @return API response as SearchProfilePostsResponse
     * @throws LolzteamException on API errors
     */
    public SearchProfilePostsResponse searchProfilePosts(String q, Long userId, Long page, Long limit) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        if (userId != null) {
            bodyMap.put("user_id", userId);
        }
        if (page != null) {
            bodyMap.put("page", page);
        }
        if (limit != null) {
            bodyMap.put("limit", limit);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/profile-posts",
            null,
            body,
            SearchProfilePostsResponse.class);
    }

    /**
     * Get Search Results
     * <p>{@code GET /search/{search_id}/results}</p>
     * @param searchId Search ID.
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @return API response as SearchResultsResponse
     * @throws LolzteamException on API errors
     */
    public SearchResultsResponse searchResults(String searchId, Long page, Long limit) throws LolzteamException {
        return client.requestSearch(
            "get",
            "/search/" + searchId + "/results",
            null,
            null,
            SearchResultsResponse.class);
    }

    /**
     * Search Tagged
     * <p>{@code POST /search/tagged}</p>
     * @param tag Tag to search for tagged contents. (optional)
     * @param tags Array of tags to search for tagged contents. (optional)
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @return API response as SearchTaggedResponse
     * @throws LolzteamException on API errors
     */
    public SearchTaggedResponse searchTagged(String tag, java.util.List<String> tags, Long page, Long limit) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (tag != null) {
            bodyMap.put("tag", tag);
        }
        if (tags != null) {
            bodyMap.put("tags", tags);
        }
        if (page != null) {
            bodyMap.put("page", page);
        }
        if (limit != null) {
            bodyMap.put("limit", limit);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/tagged",
            null,
            body,
            SearchTaggedResponse.class);
    }

    /**
     * Search Thread
     * <p>{@code POST /search/threads}</p>
     * @param q Search query. Can be skipped if **user_id** is set. (optional)
     * @param tag Tag to search for tagged contents. (optional)
     * @param forumId Id of the container forum to search for contents. Child forums of the specified forum will be included in the search. (optional)
     * @param userId (optional)
     * @param page Page number of results. (optional)
     * @param limit Number of results in a page. (optional)
     * @param dataLimit Number of thread data to be returned. (optional)
     * @return API response as SearchThreadsResponse
     * @throws LolzteamException on API errors
     */
    public SearchThreadsResponse searchThreads(String q, String tag, Long forumId, JsonNode userId, Long page, Long limit, Long dataLimit) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        if (tag != null) {
            bodyMap.put("tag", tag);
        }
        if (forumId != null) {
            bodyMap.put("forum_id", forumId);
        }
        if (userId != null) {
            bodyMap.put("user_id", userId);
        }
        if (page != null) {
            bodyMap.put("page", page);
        }
        if (limit != null) {
            bodyMap.put("limit", limit);
        }
        if (dataLimit != null) {
            bodyMap.put("data_limit", dataLimit);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/threads",
            null,
            body,
            SearchThreadsResponse.class);
    }

    /**
     * Search Users
     * <p>{@code POST /search/users}</p>
     * @param q Search query. (optional)
     * @return API response as SearchUsersResponse
     * @throws LolzteamException on API errors
     */
    public SearchUsersResponse searchUsers(String q) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (q != null) {
            bodyMap.put("q", q);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/users",
            null,
            body,
            SearchUsersResponse.class);
    }

    // ── Content Tagging ──

    /**
     * Get Filtered Content
     * <p>{@code GET /tags/find}</p>
     * @param tag tag to filter. Tags start with the query will be returned.
     * @return API response as TagsFindResponse
     * @throws LolzteamException on API errors
     */
    public TagsFindResponse tagsFind(String tag) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"tag", String.valueOf(tag)});
        return client.request(
            "get",
            "/tags/find",
            query,
            null,
            TagsFindResponse.class);
    }

    /**
     * Get Tagged Content
     * <p>{@code GET /tags/{tag_id}}</p>
     * @param tagId Id of tag.
     * @param page Page number of tagged contents. (optional)
     * @param limit Number of tagged contents in a page. (optional)
     * @return API response as TagsGetResponse
     * @throws LolzteamException on API errors
     */
    public TagsGetResponse tagsGet(Long tagId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/tags/" + tagId + "",
            query,
            null,
            TagsGetResponse.class);
    }

    /**
     * Get Tags
     * <p>{@code GET /tags/list}</p>
     * @param page Page number of tags list. (optional)
     * @param limit Number of results in a page. (optional)
     * @return API response as TagsListResponse
     * @throws LolzteamException on API errors
     */
    public TagsListResponse tagsList(Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/tags/list",
            query,
            null,
            TagsListResponse.class);
    }

    /**
     * Get Popular Tags
     * <p>{@code GET /tags}</p>
     * @return API response as TagsPopularResponse
     * @throws LolzteamException on API errors
     */
    public TagsPopularResponse tagsPopular() throws LolzteamException {
        return client.request(
            "get",
            "/tags",
            null,
            null,
            TagsPopularResponse.class);
    }

    // ── Threads ──

    /**
     * Bump Thread
     * <p>{@code POST /threads/{thread_id}/bump}</p>
     * @param threadId Id of thread.
     * @return API response as ThreadsBumpResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsBumpResponse threadsBump(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/threads/" + threadId + "/bump",
            null,
            null,
            ThreadsBumpResponse.class);
    }

    /**
     * Create Claim
     * <p>{@code POST /claims}</p>
     * @param asResponder To whom the complaint is filed. Specify a nickname or a link to the profile.
     * @param asIsMarketDeal Did you buy account on the market?
     * @param asAmount Indicate the amount by which the responder deceived you.
     * @param transferType The transaction took place through a guarantor or there was a transfer to the market with a hold? Required if **as_is_market_deal** is 0.
     * @param postBody You should describe what's happened. - describe the situation in a nutshell. If you wish, you can describe the situation in more detail using the &quot;Spoiler&quot; function. - attach screenshots of correspondence. You may upload to the site [Imgur](https://imgur.com/upload) - for convenience, use Ctrl + V when uploading screenshots to the album. - other evidence; - notify the respondent about the complaint you created, familiarize him with hidden content  Describe the situation in as much detail as possible.
     * @param asMarketItemId Market item id. Required if **as_is_market_deal** is 1. (optional)
     * @param asData Contacts and wallets of the responder. Specify the known data about the responder, if any. Optional if **as_is_market_deal** is 0. (optional)
     * @param currency Currency of Claim. (optional)
     * @param payClaim Pay claim fee now or later. (Only for **transfer_type** = **notsafe**) (optional)
     * @param asFundsReceipt Funds transfer receipt. Upload a receipt for the transfer of funds, use the &quot;View receipt&quot; button in your wallet. May be uploaded to [Imgur](https://imgur.com/upload). Write &quot;no&quot; if you have not paid. Required if **as_is_market_deal** is 0. (optional)
     * @param asTgLoginScreenshot Screenshot showing the respondent's Telegram login. If the correspondence was conducted in Telegram, upload a screenshot that will display the respondent's Telegram login against the background of your dialogue. The screenshot may be uploaded to [Imgur](https://imgur.com/upload). If the correspondence was conducted elsewhere, write &quot;no&quot;. (optional)
     * @param tags Thread tags. (optional)
     * @param hideContacts Hide contacts. (optional)
     * @param allowAskHiddenContent Allow ask hidden content. (optional)
     * @param replyGroup Allow to reply only users with chosen or higher group. (optional)
     * @param commentIgnoreGroup Allow commenting if user can't post in thread. (optional)
     * @param dontAlertFollowers Don't alert followers about thread creation. (optional)
     * @param scheduleDate Date to schedule thread creation (format: `DD-MM-YYYY`). (optional)
     * @param scheduleTime Time to schedule thread creation (format: `HH:MM`). (optional)
     * @param watchThreadState Watch thread state. (optional)
     * @param watchThread Receive forum notifications of new posts in this thread. (optional)
     * @param watchThreadEmail Receive email notifications of new posts in this thread. (optional)
     * @return API response as ThreadsClaimResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsClaimResponse threadsClaim(String asResponder, Boolean asIsMarketDeal, Double asAmount, String transferType, String postBody, Long asMarketItemId, String asData, String currency, String payClaim, String asFundsReceipt, String asTgLoginScreenshot, java.util.List<String> tags, Boolean hideContacts, Boolean allowAskHiddenContent, Long replyGroup, Boolean commentIgnoreGroup, Boolean dontAlertFollowers, String scheduleDate, String scheduleTime, Boolean watchThreadState, Boolean watchThread, Boolean watchThreadEmail) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("as_responder", asResponder);
        bodyMap.put("as_is_market_deal", asIsMarketDeal);
        if (asMarketItemId != null) {
            bodyMap.put("as_market_item_id", asMarketItemId);
        }
        if (asData != null) {
            bodyMap.put("as_data", asData);
        }
        bodyMap.put("as_amount", asAmount);
        if (currency != null) {
            bodyMap.put("currency", currency);
        }
        bodyMap.put("transfer_type", transferType);
        if (payClaim != null) {
            bodyMap.put("pay_claim", payClaim);
        }
        if (asFundsReceipt != null) {
            bodyMap.put("as_funds_receipt", asFundsReceipt);
        }
        if (asTgLoginScreenshot != null) {
            bodyMap.put("as_tg_login_screenshot", asTgLoginScreenshot);
        }
        if (tags != null) {
            bodyMap.put("tags", tags);
        }
        if (hideContacts != null) {
            bodyMap.put("hide_contacts", hideContacts);
        }
        if (allowAskHiddenContent != null) {
            bodyMap.put("allow_ask_hidden_content", allowAskHiddenContent);
        }
        if (replyGroup != null) {
            bodyMap.put("reply_group", replyGroup);
        }
        if (commentIgnoreGroup != null) {
            bodyMap.put("comment_ignore_group", commentIgnoreGroup);
        }
        if (dontAlertFollowers != null) {
            bodyMap.put("dont_alert_followers", dontAlertFollowers);
        }
        if (scheduleDate != null) {
            bodyMap.put("schedule_date", scheduleDate);
        }
        if (scheduleTime != null) {
            bodyMap.put("schedule_time", scheduleTime);
        }
        if (watchThreadState != null) {
            bodyMap.put("watch_thread_state", watchThreadState);
        }
        if (watchThread != null) {
            bodyMap.put("watch_thread", watchThread);
        }
        if (watchThreadEmail != null) {
            bodyMap.put("watch_thread_email", watchThreadEmail);
        }
        bodyMap.put("post_body", postBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/claims",
            null,
            body,
            ThreadsClaimResponse.class);
    }

    /**
     * Create Thread
     * <p>{@code POST /threads}</p>
     * @param postBody Content of the new thread.
     * @param forumId Id of the target forum.
     * @param title Thread title. Can be skipped if **title_en** set. (optional)
     * @param titleEn Thread english title. Can be skipped if **title** set. (optional)
     * @param prefixId Prefix ids. (optional)
     * @param tags Thread tags. (optional)
     * @param hideContacts Hide contacts. (optional)
     * @param allowAskHiddenContent Allow ask hidden content. (optional)
     * @param replyGroup Allow to reply only users with chosen or higher group. (optional)
     * @param commentIgnoreGroup Allow commenting if user can't post in thread. (optional)
     * @param dontAlertFollowers Don't alert followers about thread creation. (optional)
     * @param scheduleDate Date to schedule thread creation (format: `DD-MM-YYYY`). (optional)
     * @param scheduleTime Time to schedule thread creation (format: `HH:MM`). (optional)
     * @param watchThreadState Watch thread state. (optional)
     * @param watchThread Receive forum notifications of new posts in this thread. (optional)
     * @param watchThreadEmail Receive email notifications of new posts in this thread. (optional)
     * @return API response as ThreadsCreateResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsCreateResponse threadsCreate(String postBody, Long forumId, String title, String titleEn, java.util.List<Long> prefixId, java.util.List<String> tags, Boolean hideContacts, Boolean allowAskHiddenContent, Long replyGroup, Boolean commentIgnoreGroup, Boolean dontAlertFollowers, String scheduleDate, String scheduleTime, Boolean watchThreadState, Boolean watchThread, Boolean watchThreadEmail) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_body", postBody);
        bodyMap.put("forum_id", forumId);
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        if (prefixId != null) {
            bodyMap.put("prefix_id", prefixId);
        }
        if (tags != null) {
            bodyMap.put("tags", tags);
        }
        if (hideContacts != null) {
            bodyMap.put("hide_contacts", hideContacts);
        }
        if (allowAskHiddenContent != null) {
            bodyMap.put("allow_ask_hidden_content", allowAskHiddenContent);
        }
        if (replyGroup != null) {
            bodyMap.put("reply_group", replyGroup);
        }
        if (commentIgnoreGroup != null) {
            bodyMap.put("comment_ignore_group", commentIgnoreGroup);
        }
        if (dontAlertFollowers != null) {
            bodyMap.put("dont_alert_followers", dontAlertFollowers);
        }
        if (scheduleDate != null) {
            bodyMap.put("schedule_date", scheduleDate);
        }
        if (scheduleTime != null) {
            bodyMap.put("schedule_time", scheduleTime);
        }
        if (watchThreadState != null) {
            bodyMap.put("watch_thread_state", watchThreadState);
        }
        if (watchThread != null) {
            bodyMap.put("watch_thread", watchThread);
        }
        if (watchThreadEmail != null) {
            bodyMap.put("watch_thread_email", watchThreadEmail);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/threads",
            null,
            body,
            ThreadsCreateResponse.class);
    }

    /**
     * Create Contest
     * <p>{@code POST /contests}</p>
     * @param postBody Content of the new contest.
     * @param contestType Contest type.
     * @param prizeType Prize type.
     * @param requireLikeCount Sympathies for this week.
     * @param requireTotalLikeCount Sympathies for all time.
     * @param title Thread title. Can be skipped if **title_en** set. (optional)
     * @param titleEn Thread english title. Can be skipped if **title** set. (optional)
     * @param lengthValue Giveaway duration value. The maximum duration is 3 days. Required if **contest_type** is **by_finish_date**. (optional)
     * @param lengthOption Giveaway duration type. The maximum duration is 3 days. Required if **contest_type** is **by_finish_date**. (optional)
     * @param countWinners Winner count (prize count). Optional if **prize_type** is **money**. (optional)
     * @param prizeDataMoney How much money will each winner receive. Optional if **prize_type** is **money**. (optional)
     * @param isMoneyPlaces Enable the distribution of money prizes by places. Optional if **prize_type** is **money**. (optional)
     * @param prizeDataPlaces How much money will receive each place. Required if **is_money_places** is **1**. (optional)
     * @param prizeDataUpgrade Which upgrade will each winner receive. Required if **prize_type** is **upgrades**. (optional)
     * @param secretAnswer Secret answer of your account. (optional)
     * @param tags Thread tags. (optional)
     * @param replyGroup Allow to reply only users with chosen or higher group. (optional)
     * @param commentIgnoreGroup Allow commenting if user can't post in thread. (optional)
     * @param dontAlertFollowers Don't alert followers about thread creation. (optional)
     * @param hideContacts Hide contacts. (optional)
     * @param allowAskHiddenContent Allow ask hidden content. (optional)
     * @param scheduleDate Date to schedule thread creation (format: `DD-MM-YYYY`). (optional)
     * @param scheduleTime Time to schedule thread creation (format: `HH:MM`). (optional)
     * @param watchThreadState Watch thread state. (optional)
     * @param watchThread Receive forum notifications of new posts in this thread. (optional)
     * @param watchThreadEmail Receive email notifications of new posts in this thread. (optional)
     * @return API response as ThreadsCreateContestResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsCreateContestResponse threadsCreateContest(String postBody, String contestType, String prizeType, Long requireLikeCount, Long requireTotalLikeCount, String title, String titleEn, Long lengthValue, String lengthOption, Long countWinners, Double prizeDataMoney, Boolean isMoneyPlaces, java.util.List<Double> prizeDataPlaces, Long prizeDataUpgrade, String secretAnswer, java.util.List<String> tags, Long replyGroup, Boolean commentIgnoreGroup, Boolean dontAlertFollowers, Boolean hideContacts, Boolean allowAskHiddenContent, String scheduleDate, String scheduleTime, Boolean watchThreadState, Boolean watchThread, Boolean watchThreadEmail) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("post_body", postBody);
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        bodyMap.put("contest_type", contestType);
        if (lengthValue != null) {
            bodyMap.put("length_value", lengthValue);
        }
        if (lengthOption != null) {
            bodyMap.put("length_option", lengthOption);
        }
        bodyMap.put("prize_type", prizeType);
        if (countWinners != null) {
            bodyMap.put("count_winners", countWinners);
        }
        if (prizeDataMoney != null) {
            bodyMap.put("prize_data_money", prizeDataMoney);
        }
        if (isMoneyPlaces != null) {
            bodyMap.put("is_money_places", isMoneyPlaces);
        }
        if (prizeDataPlaces != null) {
            bodyMap.put("prize_data_places", prizeDataPlaces);
        }
        if (prizeDataUpgrade != null) {
            bodyMap.put("prize_data_upgrade", prizeDataUpgrade);
        }
        bodyMap.put("require_like_count", requireLikeCount);
        bodyMap.put("require_total_like_count", requireTotalLikeCount);
        if (secretAnswer != null) {
            bodyMap.put("secret_answer", secretAnswer);
        }
        if (tags != null) {
            bodyMap.put("tags", tags);
        }
        if (replyGroup != null) {
            bodyMap.put("reply_group", replyGroup);
        }
        if (commentIgnoreGroup != null) {
            bodyMap.put("comment_ignore_group", commentIgnoreGroup);
        }
        if (dontAlertFollowers != null) {
            bodyMap.put("dont_alert_followers", dontAlertFollowers);
        }
        if (hideContacts != null) {
            bodyMap.put("hide_contacts", hideContacts);
        }
        if (allowAskHiddenContent != null) {
            bodyMap.put("allow_ask_hidden_content", allowAskHiddenContent);
        }
        if (scheduleDate != null) {
            bodyMap.put("schedule_date", scheduleDate);
        }
        if (scheduleTime != null) {
            bodyMap.put("schedule_time", scheduleTime);
        }
        if (watchThreadState != null) {
            bodyMap.put("watch_thread_state", watchThreadState);
        }
        if (watchThread != null) {
            bodyMap.put("watch_thread", watchThread);
        }
        if (watchThreadEmail != null) {
            bodyMap.put("watch_thread_email", watchThreadEmail);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/contests",
            null,
            body,
            ThreadsCreateContestResponse.class);
    }

    /**
     * Delete Thread
     * <p>{@code DELETE /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @param reason Reason of the thread removal. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsDelete(Long threadId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/threads/" + threadId + "",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit thread
     * <p>{@code PUT /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @param title Thread title. (optional)
     * @param titleEn Thread title english. (optional)
     * @param prefixId Prefix ids. Set &quot;0&quot; to remove all thread prefixes. (optional)
     * @param tags Thread tags. (optional)
     * @param discussionOpen Discussion state. (optional)
     * @param hideContacts Hide contacts. (optional)
     * @param allowAskHiddenContent Allow ask hidden content. (optional)
     * @param replyGroup Allow to reply only users with chosen or higher group. (optional)
     * @param commentIgnoreGroup Allow commenting if user can't post in thread. (optional)
     * @return API response as ThreadsEditResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsEditResponse threadsEdit(Long threadId, String title, String titleEn, java.util.List<Long> prefixId, java.util.List<String> tags, Boolean discussionOpen, Boolean hideContacts, Boolean allowAskHiddenContent, Long replyGroup, Boolean commentIgnoreGroup) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        if (prefixId != null) {
            bodyMap.put("prefix_id", prefixId);
        }
        if (tags != null) {
            bodyMap.put("tags", tags);
        }
        if (discussionOpen != null) {
            bodyMap.put("discussion_open", discussionOpen);
        }
        if (hideContacts != null) {
            bodyMap.put("hide_contacts", hideContacts);
        }
        if (allowAskHiddenContent != null) {
            bodyMap.put("allow_ask_hidden_content", allowAskHiddenContent);
        }
        if (replyGroup != null) {
            bodyMap.put("reply_group", replyGroup);
        }
        if (commentIgnoreGroup != null) {
            bodyMap.put("comment_ignore_group", commentIgnoreGroup);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/threads/" + threadId + "",
            null,
            body,
            ThreadsEditResponse.class);
    }

    /**
     * Finish Contest
     * <p>{@code POST /contests/{thread_id}/finish}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsFinish(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/contests/" + threadId + "/finish",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Follow Thread
     * <p>{@code POST /threads/{thread_id}/followers}</p>
     * @param threadId Id of thread.
     * @param email Whether to receive notification as email. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsFollow(Long threadId, Boolean email) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (email != null) {
            bodyMap.put("email", email);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/threads/" + threadId + "/followers",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Followed Threads
     * <p>{@code GET /threads/followed}</p>
     * @param total If included in the request, only the thread count is returned as **threads_total**. (optional)
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as ThreadsFollowedResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsFollowedResponse threadsFollowed(Boolean total, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) {
            query.add(new String[]{"total", String.valueOf(total)});
        }
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/threads/followed",
            query,
            null,
            ThreadsFollowedResponse.class);
    }

    /**
     * Get Thread Followers
     * <p>{@code GET /threads/{thread_id}/followers}</p>
     * @param threadId Id of thread.
     * @return API response as ThreadsFollowersResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsFollowersResponse threadsFollowers(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/followers",
            null,
            null,
            ThreadsFollowersResponse.class);
    }

    /**
     * Get Thread
     * <p>{@code GET /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as ThreadsGetResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsGetResponse threadsGet(Long threadId, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/threads/" + threadId + "",
            query,
            null,
            ThreadsGetResponse.class);
    }

    /**
     * Hide Thread
     * <p>{@code POST /threads/{thread_id}/hide}</p>
     * @param threadId Id of thread.
     * @return API response as ThreadsHideResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsHideResponse threadsHide(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/threads/" + threadId + "/hide",
            null,
            null,
            ThreadsHideResponse.class);
    }

    /**
     * Get Threads
     * <p>{@code GET /threads}</p>
     * @param forumId Id of the containing forum. (optional)
     * @param tab Tab to get threads from. (optional)
     * @param state Thread state. Works only if **forum_id** is set. (optional)
     * @param period Filter to get only threads created within the selected period. Works only if **forum_id** is set. (optional)
     * @param title Thread title. (optional)
     * @param titleOnly Search only in titles. (optional)
     * @param creatorUserId Filter to get only threads created by the specified user. (optional)
     * @param sticky Filter to get only sticky or non-sticky threads. By default, all threads will be included and sticky ones will be at the top of the result on the first page. In mixed mode, sticky threads are not counted towards **threads_total** and does not affect pagination. (optional)
     * @param prefixIds Filter to get only threads with the specified prefix. (optional)
     * @param prefixIdsNot Filter to get only threads without the specified prefix. (optional)
     * @param threadTagId Filter to get only threads with the specified tag. (optional)
     * @param page Page number of threads. (optional)
     * @param limit Number of threads in a page. (optional)
     * @param order Ordering of threads. (optional)
     * @param direction Direction of threads ordering. (optional)
     * @param threadCreateDate Filter threads by creation date. Only works with 'thread_create_date' and 'thread_create_date_reverse' ordering. (optional)
     * @param threadUpdateDate Filter threads by update date. Only works with 'thread_update_date' and 'thread_update_date_reverse' ordering. (optional)
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as ThreadsListResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsListResponse threadsList(Long forumId, String tab, String state, String period, String title, Boolean titleOnly, Long creatorUserId, Boolean sticky, java.util.List<Long> prefixIds, java.util.List<Long> prefixIdsNot, Long threadTagId, Long page, Long limit, String order, String direction, Long threadCreateDate, Long threadUpdateDate, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (forumId != null) {
            query.add(new String[]{"forum_id", String.valueOf(forumId)});
        }
        if (tab != null) {
            query.add(new String[]{"tab", String.valueOf(tab)});
        }
        if (state != null) {
            query.add(new String[]{"state", String.valueOf(state)});
        }
        if (period != null) {
            query.add(new String[]{"period", String.valueOf(period)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (titleOnly != null) {
            query.add(new String[]{"title_only", String.valueOf(titleOnly)});
        }
        if (creatorUserId != null) {
            query.add(new String[]{"creator_user_id", String.valueOf(creatorUserId)});
        }
        if (sticky != null) {
            query.add(new String[]{"sticky", String.valueOf(sticky)});
        }
        if (prefixIds != null) {
            for (Object item : prefixIds) {
                query.add(new String[]{"prefix_ids[]", String.valueOf(item)});
            }
        }
        if (prefixIdsNot != null) {
            for (Object item : prefixIdsNot) {
                query.add(new String[]{"prefix_ids_not[]", String.valueOf(item)});
            }
        }
        if (threadTagId != null) {
            query.add(new String[]{"thread_tag_id", String.valueOf(threadTagId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        if (direction != null) {
            query.add(new String[]{"direction", String.valueOf(direction)});
        }
        if (threadCreateDate != null) {
            query.add(new String[]{"thread_create_date", String.valueOf(threadCreateDate)});
        }
        if (threadUpdateDate != null) {
            query.add(new String[]{"thread_update_date", String.valueOf(threadUpdateDate)});
        }
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/threads",
            query,
            null,
            ThreadsListResponse.class);
    }

    /**
     * Move Thread
     * <p>{@code POST /threads/{thread_id}/move}</p>
     * @param threadId Id of thread.
     * @param nodeId Forum id.
     * @param title Thread title. (optional)
     * @param titleEn Thread title english. (optional)
     * @param prefixId Prefix ids. Set &quot;0&quot; to remove all thread prefixes. (optional)
     * @param applyThreadPrefix Apply thread prefix. (optional)
     * @param sendAlert Send a notification to users who are followed to target node. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsMove(Long threadId, String nodeId, String title, String titleEn, java.util.List<Long> prefixId, Boolean applyThreadPrefix, Boolean sendAlert) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("node_id", nodeId);
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        if (prefixId != null) {
            bodyMap.put("prefix_id", prefixId);
        }
        if (applyThreadPrefix != null) {
            bodyMap.put("apply_thread_prefix", applyThreadPrefix);
        }
        if (sendAlert != null) {
            bodyMap.put("send_alert", sendAlert);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/threads/" + threadId + "/move",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Navigation Elements
     * <p>{@code GET /threads/{thread_id}/navigation}</p>
     * @param threadId Id of thread.
     * @return API response as ThreadsNavigationResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsNavigationResponse threadsNavigation(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/navigation",
            null,
            null,
            ThreadsNavigationResponse.class);
    }

    /**
     * Get Poll
     * <p>{@code GET /threads/{thread_id}/poll}</p>
     * @param threadId Id of thread.
     * @return API response as ThreadsPollGetResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsPollGetResponse threadsPollGet(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/poll",
            null,
            null,
            ThreadsPollGetResponse.class);
    }

    /**
     * Vote Poll
     * <p>{@code POST /threads/{thread_id}/poll/votes}</p>
     * @param threadId Id of thread.
     * @param responseId The id of the response to vote for. Can be skipped if **response_ids** set. (optional)
     * @param responseIds An array of ids of responses (if the poll allows multiple choices). (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsPollVote(Long threadId, Long responseId, java.util.List<Long> responseIds) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (responseId != null) {
            bodyMap.put("response_id", responseId);
        }
        if (responseIds != null) {
            bodyMap.put("response_ids", responseIds);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/threads/" + threadId + "/poll/votes",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Recent Threads
     * <p>{@code GET /threads/recent}</p>
     * @param days Maximum number of days to search for threads. (optional)
     * @param limit Maximum number of result threads. The limit may get decreased if the value is too large. (optional)
     * @param forumId Id of the container forum to search for threads. Child forums of the specified forum will be included in the search. (optional)
     * @param dataLimit Number of thread data to be returned. Default value is 20. (optional)
     * @return API response as ThreadsRecentResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsRecentResponse threadsRecent(Long days, Long limit, Long forumId, Long dataLimit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (days != null) {
            query.add(new String[]{"days", String.valueOf(days)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (forumId != null) {
            query.add(new String[]{"forum_id", String.valueOf(forumId)});
        }
        if (dataLimit != null) {
            query.add(new String[]{"data_limit", String.valueOf(dataLimit)});
        }
        return client.request(
            "get",
            "/threads/recent",
            query,
            null,
            ThreadsRecentResponse.class);
    }

    /**
     * Bookmark Thread
     * <p>{@code POST /threads/{thread_id}/star}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsStar(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/threads/" + threadId + "/star",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unfollow Thread
     * <p>{@code DELETE /threads/{thread_id}/followers}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsUnfollow(Long threadId) throws LolzteamException {
        return client.request(
            "delete",
            "/threads/" + threadId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Unread Threads
     * <p>{@code GET /threads/new}</p>
     * @param limit Maximum number of result threads. The limit may get decreased if the value is too large (depending on the system configuration). (optional)
     * @param forumId Id of the container forum to search for threads. Child forums of the specified forum will be included in the search. (optional)
     * @param dataLimit Number of thread data to be returned. Default value is 20. (optional)
     * @return API response as ThreadsUnreadResponse
     * @throws LolzteamException on API errors
     */
    public ThreadsUnreadResponse threadsUnread(Long limit, Long forumId, Long dataLimit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (forumId != null) {
            query.add(new String[]{"forum_id", String.valueOf(forumId)});
        }
        if (dataLimit != null) {
            query.add(new String[]{"data_limit", String.valueOf(dataLimit)});
        }
        return client.request(
            "get",
            "/threads/new",
            query,
            null,
            ThreadsUnreadResponse.class);
    }

    /**
     * Unbookmark Thread
     * <p>{@code DELETE /threads/{thread_id}/star}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsUnstar(Long threadId) throws LolzteamException {
        return client.request(
            "delete",
            "/threads/" + threadId + "/star",
            null,
            null,
            JsonNode.class);
    }

    // ── Users ──

    /**
     * Crop Avatar
     * <p>{@code POST /users/{user_id}/avatar/crop}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param x The starting point of the selection by width. Default value - 0 (optional)
     * @param y The starting point of the selection by height. Default value - 0 (optional)
     * @param crop Selection size. (optional)
     * @return API response as UsersAvatarCropResponse
     * @throws LolzteamException on API errors
     */
    public UsersAvatarCropResponse usersAvatarCrop(JsonNode userId, Long x, Long y, Long crop) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (x != null) {
            bodyMap.put("x", x);
        }
        if (y != null) {
            bodyMap.put("y", y);
        }
        if (crop != null) {
            bodyMap.put("crop", crop);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/users/" + userId + "/avatar/crop",
            null,
            body,
            UsersAvatarCropResponse.class);
    }

    /**
     * Delete Avatar
     * <p>{@code DELETE /users/{user_id}/avatar}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersAvatarDelete(JsonNode userId) throws LolzteamException {
        return client.request(
            "delete",
            "/users/" + userId + "/avatar",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Upload Avatar
     * <p>{@code POST /users/{user_id}/avatar}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param avatar Binary data of the avatar.
     * @param x The starting point of the selection by width. Default value - 0 (optional)
     * @param y The starting point of the selection by height. Default value - 0 (optional)
     * @param crop Selection size. (optional)
     * @return API response as UsersAvatarUploadResponse
     * @throws LolzteamException on API errors
     */
    public UsersAvatarUploadResponse usersAvatarUpload(JsonNode userId, java.io.File avatar, Long x, Long y, Long crop) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder()
            .setType(MultipartBody.FORM);
        if (avatar != null) {
            bodyBuilder.addFormDataPart("avatar", avatar.getName(), RequestBody.create(avatar, MediaType.parse("application/octet-stream")));
        }
        if (x != null) {
            bodyBuilder.addFormDataPart("x", String.valueOf(x));
        }
        if (y != null) {
            bodyBuilder.addFormDataPart("y", String.valueOf(y));
        }
        if (crop != null) {
            bodyBuilder.addFormDataPart("crop", String.valueOf(crop));
        }
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/users/" + userId + "/avatar",
            null,
            body,
            UsersAvatarUploadResponse.class);
    }

    /**
     * Crop Background
     * <p>{@code POST /users/{user_id}/background/crop}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param x The starting point of the selection by width. Default value - 0 (optional)
     * @param y The starting point of the selection by height. Default value - 0 (optional)
     * @param crop Selection size. (optional)
     * @return API response as UsersBackgroundCropResponse
     * @throws LolzteamException on API errors
     */
    public UsersBackgroundCropResponse usersBackgroundCrop(JsonNode userId, Long x, Long y, Long crop) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (x != null) {
            bodyMap.put("x", x);
        }
        if (y != null) {
            bodyMap.put("y", y);
        }
        if (crop != null) {
            bodyMap.put("crop", crop);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/users/" + userId + "/background/crop",
            null,
            body,
            UsersBackgroundCropResponse.class);
    }

    /**
     * Delete Background
     * <p>{@code DELETE /users/{user_id}/background}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersBackgroundDelete(JsonNode userId) throws LolzteamException {
        return client.request(
            "delete",
            "/users/" + userId + "/background",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Upload Background
     * <p>{@code POST /users/{user_id}/background}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param background Binary data of the background. Background image must be 1920x1080 pixels
     * @param x The starting point of the selection by width. Default value - 0 (optional)
     * @param y The starting point of the selection by height. Default value - 0 (optional)
     * @param crop Selection size. (optional)
     * @return API response as UsersBackgroundUploadResponse
     * @throws LolzteamException on API errors
     */
    public UsersBackgroundUploadResponse usersBackgroundUpload(JsonNode userId, java.io.File background, Long x, Long y, Long crop) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder()
            .setType(MultipartBody.FORM);
        if (background != null) {
            bodyBuilder.addFormDataPart("background", background.getName(), RequestBody.create(background, MediaType.parse("application/octet-stream")));
        }
        if (x != null) {
            bodyBuilder.addFormDataPart("x", String.valueOf(x));
        }
        if (y != null) {
            bodyBuilder.addFormDataPart("y", String.valueOf(y));
        }
        if (crop != null) {
            bodyBuilder.addFormDataPart("crop", String.valueOf(crop));
        }
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/users/" + userId + "/background",
            null,
            body,
            UsersBackgroundUploadResponse.class);
    }

    /**
     * Get User Claims
     * <p>{@code GET /users/{user_id}/claims}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param type Filter claims by their type. (optional)
     * @param claimState Filter claims by their state. (optional)
     * @return API response as UsersClaimsResponse
     * @throws LolzteamException on API errors
     */
    public UsersClaimsResponse usersClaims(JsonNode userId, String type, String claimState) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        if (claimState != null) {
            query.add(new String[]{"claim_state", String.valueOf(claimState)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/claims",
            query,
            null,
            UsersClaimsResponse.class);
    }

    /**
     * Get Contents
     * <p>{@code GET /users/{user_id}/timeline}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param page Page number of contents. (optional)
     * @param limit Number of contents in a page. (optional)
     * @return API response as UsersContentsResponse
     * @throws LolzteamException on API errors
     */
    public UsersContentsResponse usersContents(JsonNode userId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/timeline",
            query,
            null,
            UsersContentsResponse.class);
    }

    /**
     * Edit User
     * <p>{@code PUT /users/{user_id}}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param username New username. (optional)
     * @param userTitle New custom title of the user. (optional)
     * @param displayGroupId Id of the group you want to display. (optional)
     * @param displayIconGroupId Id of the icon group you want to display. (optional)
     * @param displayBannerId Id of the banner you want to display. (optional)
     * @param convWelcomeMessage This message is shown when someone wants to write to you. (optional)
     * @param userDobDay Your date of birth (day). (optional)
     * @param userDobMonth Your date of birth (month). (optional)
     * @param userDobYear Your date of birth (year). (optional)
     * @param secretAnswer Secret answer. (optional)
     * @param secretAnswerType Secret answer type. (optional)
     * @param shortLink Profile short link. (optional)
     * @param languageId User interface language ID. (optional)
     * @param gender User gender. (optional)
     * @param timezone User timezone. (optional)
     * @param receiveAdminEmail Whether to receive admin emails. (optional)
     * @param activityVisible Whether user activity is visible. (optional)
     * @param showDobDate Show date of birth (day and month). (optional)
     * @param showDobYear Show year of birth. (optional)
     * @param hideUsernameChangeLogs Hide username change logs. (optional)
     * @param allowViewProfile Who can view your profile. (optional)
     * @param allowPostProfile Who can post on your profile. (optional)
     * @param allowSendPersonalConversation Who can send you personal conversations. (optional)
     * @param allowInviteGroup Who can invite you to groups. (optional)
     * @param allowReceiveNewsFeed Who can see your news feed. (optional)
     * @param alert Alert settings. (optional)
     * @param fields Custom user profile fields. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersEdit(JsonNode userId, String username, String userTitle, Long displayGroupId, Long displayIconGroupId, Long displayBannerId, String convWelcomeMessage, Long userDobDay, Long userDobMonth, Long userDobYear, String secretAnswer, Long secretAnswerType, String shortLink, Long languageId, String gender, String timezone, Boolean receiveAdminEmail, Boolean activityVisible, Boolean showDobDate, Boolean showDobYear, Boolean hideUsernameChangeLogs, String allowViewProfile, String allowPostProfile, String allowSendPersonalConversation, String allowInviteGroup, String allowReceiveNewsFeed, JsonNode alert, JsonNode fields) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (username != null) {
            bodyMap.put("username", username);
        }
        if (userTitle != null) {
            bodyMap.put("user_title", userTitle);
        }
        if (displayGroupId != null) {
            bodyMap.put("display_group_id", displayGroupId);
        }
        if (displayIconGroupId != null) {
            bodyMap.put("display_icon_group_id", displayIconGroupId);
        }
        if (displayBannerId != null) {
            bodyMap.put("display_banner_id", displayBannerId);
        }
        if (convWelcomeMessage != null) {
            bodyMap.put("conv_welcome_message", convWelcomeMessage);
        }
        if (userDobDay != null) {
            bodyMap.put("user_dob_day", userDobDay);
        }
        if (userDobMonth != null) {
            bodyMap.put("user_dob_month", userDobMonth);
        }
        if (userDobYear != null) {
            bodyMap.put("user_dob_year", userDobYear);
        }
        if (secretAnswer != null) {
            bodyMap.put("secret_answer", secretAnswer);
        }
        if (secretAnswerType != null) {
            bodyMap.put("secret_answer_type", secretAnswerType);
        }
        if (shortLink != null) {
            bodyMap.put("short_link", shortLink);
        }
        if (languageId != null) {
            bodyMap.put("language_id", languageId);
        }
        if (gender != null) {
            bodyMap.put("gender", gender);
        }
        if (timezone != null) {
            bodyMap.put("timezone", timezone);
        }
        if (receiveAdminEmail != null) {
            bodyMap.put("receive_admin_email", receiveAdminEmail);
        }
        if (activityVisible != null) {
            bodyMap.put("activity_visible", activityVisible);
        }
        if (showDobDate != null) {
            bodyMap.put("show_dob_date", showDobDate);
        }
        if (showDobYear != null) {
            bodyMap.put("show_dob_year", showDobYear);
        }
        if (hideUsernameChangeLogs != null) {
            bodyMap.put("hide_username_change_logs", hideUsernameChangeLogs);
        }
        if (allowViewProfile != null) {
            bodyMap.put("allow_view_profile", allowViewProfile);
        }
        if (allowPostProfile != null) {
            bodyMap.put("allow_post_profile", allowPostProfile);
        }
        if (allowSendPersonalConversation != null) {
            bodyMap.put("allow_send_personal_conversation", allowSendPersonalConversation);
        }
        if (allowInviteGroup != null) {
            bodyMap.put("allow_invite_group", allowInviteGroup);
        }
        if (allowReceiveNewsFeed != null) {
            bodyMap.put("allow_receive_news_feed", allowReceiveNewsFeed);
        }
        if (alert != null) {
            bodyMap.put("alert", alert);
        }
        if (fields != null) {
            bodyMap.put("fields", fields);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/users/" + userId + "",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get User Fields
     * <p>{@code GET /users/fields}</p>
     * @return API response as UsersFieldsResponse
     * @throws LolzteamException on API errors
     */
    public UsersFieldsResponse usersFields() throws LolzteamException {
        return client.request(
            "get",
            "/users/fields",
            null,
            null,
            UsersFieldsResponse.class);
    }

    /**
     * Find Users
     * <p>{@code GET /users/find}</p>
     * @param username Username to filter. Usernames start with the query will be returned. (optional)
     * @param customFields Custom fields to filter. Example: **custom_fields[telegram]=telegramLogin**. (optional)
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as UsersFindResponse
     * @throws LolzteamException on API errors
     */
    public UsersFindResponse usersFind(String username, JsonNode customFields, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (username != null) {
            query.add(new String[]{"username", String.valueOf(username)});
        }
        if (customFields != null) {
            query.add(new String[]{"custom_fields", String.valueOf(customFields)});
        }
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/users/find",
            query,
            null,
            UsersFindResponse.class);
    }

    /**
     * Follow User
     * <p>{@code POST /users/{user_id}/followers}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFollow(JsonNode userId) throws LolzteamException {
        return client.request(
            "post",
            "/users/" + userId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get User Followers
     * <p>{@code GET /users/{user_id}/followers}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param order Ordering of followers. (optional)
     * @param page Page number of followers. (optional)
     * @param limit Number of followers in a page. (optional)
     * @return API response as UsersFollowersResponse
     * @throws LolzteamException on API errors
     */
    public UsersFollowersResponse usersFollowers(JsonNode userId, String order, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/followers",
            query,
            null,
            UsersFollowersResponse.class);
    }

    /**
     * Get Followed Users By User
     * <p>{@code GET /users/{user_id}/followings}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param order Ordering of users. (optional)
     * @param page Page number of users. (optional)
     * @param limit Number of users in a page. (optional)
     * @return API response as UsersFollowingsResponse
     * @throws LolzteamException on API errors
     */
    public UsersFollowingsResponse usersFollowings(JsonNode userId, String order, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (order != null) {
            query.add(new String[]{"order", String.valueOf(order)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/followings",
            query,
            null,
            UsersFollowingsResponse.class);
    }

    /**
     * Get User
     * <p>{@code GET /users/{user_id}}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as UsersGetResponse
     * @throws LolzteamException on API errors
     */
    public UsersGetResponse usersGet(JsonNode userId, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/users/" + userId + "",
            query,
            null,
            UsersGetResponse.class);
    }

    /**
     * Ignore User
     * <p>{@code POST /users/{user_id}/ignore}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersIgnore(JsonNode userId) throws LolzteamException {
        return client.request(
            "post",
            "/users/" + userId + "/ignore",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Ignoring Options
     * <p>{@code PUT /users/{user_id}/ignore}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param ignoreConversations Ignore user's conversations. (optional)
     * @param ignoreContent Ignore user's content. (optional)
     * @param restrictViewProfile Restrict user from viewing your profile. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersIgnoreEdit(JsonNode userId, Boolean ignoreConversations, Boolean ignoreContent, Boolean restrictViewProfile) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (ignoreConversations != null) {
            query.add(new String[]{"ignore_conversations", String.valueOf(ignoreConversations)});
        }
        if (ignoreContent != null) {
            query.add(new String[]{"ignore_content", String.valueOf(ignoreContent)});
        }
        if (restrictViewProfile != null) {
            query.add(new String[]{"restrict_view_profile", String.valueOf(restrictViewProfile)});
        }
        return client.request(
            "put",
            "/users/" + userId + "/ignore",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Ignored Users
     * <p>{@code GET /users/ignored}</p>
     * @param total If included in the request, only the user count is returned as **users_total**. (optional)
     * @return API response as UsersIgnoredResponse
     * @throws LolzteamException on API errors
     */
    public UsersIgnoredResponse usersIgnored(Boolean total) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) {
            query.add(new String[]{"total", String.valueOf(total)});
        }
        return client.request(
            "get",
            "/users/ignored",
            query,
            null,
            UsersIgnoredResponse.class);
    }

    /**
     * Get User Likes
     * <p>{@code GET /users/{user_id}/likes}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @param nodeId Filter by forum section. (optional)
     * @param likeType Like type. (optional)
     * @param type Likes type. (optional)
     * @param page Page number. (optional)
     * @param contentType Content type. (optional)
     * @param searchUserId Get only likes from specified user. (optional)
     * @param stats Show weekly statistics. (optional)
     * @return API response as UsersLikesResponse
     * @throws LolzteamException on API errors
     */
    public UsersLikesResponse usersLikes(JsonNode userId, Long nodeId, String likeType, String type, Long page, String contentType, Long searchUserId, Boolean stats) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (nodeId != null) {
            query.add(new String[]{"node_id", String.valueOf(nodeId)});
        }
        if (likeType != null) {
            query.add(new String[]{"like_type", String.valueOf(likeType)});
        }
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (contentType != null) {
            query.add(new String[]{"content_type", String.valueOf(contentType)});
        }
        if (searchUserId != null) {
            query.add(new String[]{"search_user_id", String.valueOf(searchUserId)});
        }
        if (stats != null) {
            query.add(new String[]{"stats", String.valueOf(stats)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/likes",
            query,
            null,
            UsersLikesResponse.class);
    }

    /**
     * Get Users
     * <p>{@code GET /users}</p>
     * @param page Page number of users. (optional)
     * @param limit Number of users in a page. (optional)
     * @param fieldsInclude List of fields to include. (optional)
     * @return API response as UsersListResponse
     * @throws LolzteamException on API errors
     */
    public UsersListResponse usersList(Long page, Long limit, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/users",
            query,
            null,
            UsersListResponse.class);
    }

    /**
     * Cancel Secret Answer Reset
     * <p>{@code DELETE /account/secret-answer/reset}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersSACancelReset() throws LolzteamException {
        return client.request(
            "delete",
            "/account/secret-answer/reset",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Reset Secret Answer
     * <p>{@code POST /account/secret-answer/reset}</p>
     * @return API response as UsersSAResetResponse
     * @throws LolzteamException on API errors
     */
    public UsersSAResetResponse usersSAReset() throws LolzteamException {
        return client.request(
            "post",
            "/account/secret-answer/reset",
            null,
            null,
            UsersSAResetResponse.class);
    }

    /**
     * Get Secret Answer Types
     * <p>{@code GET /users/secret-answer/types}</p>
     * @return API response as UsersSecretAnswerTypesResponse
     * @throws LolzteamException on API errors
     */
    public UsersSecretAnswerTypesResponse usersSecretAnswerTypes() throws LolzteamException {
        return client.request(
            "get",
            "/users/secret-answer/types",
            null,
            null,
            UsersSecretAnswerTypesResponse.class);
    }

    /**
     * Get Trophies
     * <p>{@code GET /users/{user_id}/trophies}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as UsersTrophiesResponse
     * @throws LolzteamException on API errors
     */
    public UsersTrophiesResponse usersTrophies(JsonNode userId) throws LolzteamException {
        return client.request(
            "get",
            "/users/" + userId + "/trophies",
            null,
            null,
            UsersTrophiesResponse.class);
    }

    /**
     * Unfollow User
     * <p>{@code DELETE /users/{user_id}/followers}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersUnfollow(JsonNode userId) throws LolzteamException {
        return client.request(
            "delete",
            "/users/" + userId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unignore User
     * <p>{@code DELETE /users/{user_id}/ignore}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersUnignore(JsonNode userId) throws LolzteamException {
        return client.request(
            "delete",
            "/users/" + userId + "/ignore",
            null,
            null,
            JsonNode.class);
    }
}

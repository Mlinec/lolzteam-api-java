package com.lolzteam.forum;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.ApiClient;
import com.lolzteam.LolzteamException;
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode assetsCss(java.util.List<String> css) throws LolzteamException {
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
            JsonNode.class);
    }

    // ── Batch requests ──

    /**
     * Batch
     * <p>{@code POST /batch}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode batchExecute() throws LolzteamException {
        return client.request(
            "post",
            "/batch",
            null,
            null,
            JsonNode.class);
    }

    // ── Categories ──

    /**
     * Get Category
     * <p>{@code GET /categories/{category_id}}</p>
     * @param categoryId Id of category.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoriesGet(Long categoryId) throws LolzteamException {
        return client.request(
            "get",
            "/categories/" + categoryId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Categories
     * <p>{@code GET /categories}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoriesList(Long parentCategoryId, Long parentForumId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentCategoryId != null) query.add(new String[]{"parent_category_id", String.valueOf(parentCategoryId)});
        if (parentForumId != null) query.add(new String[]{"parent_forum_id", String.valueOf(parentForumId)});
        if (order != null) query.add(new String[]{"order", String.valueOf(order)});
        return client.request(
            "get",
            "/categories",
            query,
            null,
            JsonNode.class);
    }

    // ── Chatbox ──

    /**
     * Unignore Chat User
     * <p>{@code DELETE /chatbox/ignore}</p>
     * @param userId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxDeleteIgnore(Object userId) throws LolzteamException {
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxEditMessage(Long messageId, String message) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message_id", ApiClient.getMapper().valueToTree(messageId));
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/chatbox/messages",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Ignored Chat Users
     * <p>{@code GET /chatbox/ignore}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxGetIgnore() throws LolzteamException {
        return client.request(
            "get",
            "/chatbox/ignore",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Chat Leaderboard
     * <p>{@code GET /chatbox/messages/leaderboard}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxGetLeaderboard(String duration) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (duration != null) query.add(new String[]{"duration", String.valueOf(duration)});
        return client.request(
            "get",
            "/chatbox/messages/leaderboard",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Chat Messages
     * <p>{@code GET /chatbox/messages}</p>
     * @param roomId Room id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxGetMessages(Object roomId, Long beforeMessageId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"room_id", String.valueOf(roomId)});
        if (beforeMessageId != null) query.add(new String[]{"before_message_id", String.valueOf(beforeMessageId)});
        return client.request(
            "get",
            "/chatbox/messages",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Chats
     * <p>{@code GET /chatbox}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxIndex(Object roomId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (roomId != null) query.add(new String[]{"room_id", String.valueOf(roomId)});
        return client.request(
            "get",
            "/chatbox",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Chat Online
     * <p>{@code GET /chatbox/messages/online}</p>
     * @param roomId Room id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxOnline(Object roomId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"room_id", String.valueOf(roomId)});
        return client.request(
            "get",
            "/chatbox/messages/online",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Ignore Chat User
     * <p>{@code POST /chatbox/ignore}</p>
     * @param userId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxPostIgnore(Object userId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("user_id", ApiClient.getMapper().valueToTree(userId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxPostMessage(Object roomId, String message, Long replyMessageId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("room_id", ApiClient.getMapper().valueToTree(roomId));
        if (replyMessageId != null) bodyNode.set("reply_message_id", ApiClient.getMapper().valueToTree(replyMessageId));
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/chatbox/messages",
            null,
            body,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message_id", ApiClient.getMapper().valueToTree(messageId));
        bodyNode.set("reason", ApiClient.getMapper().valueToTree(reason));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode chatboxReportReasons(Long messageId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"message_id", String.valueOf(messageId)});
        return client.request(
            "get",
            "/chatbox/messages/report",
            query,
            null,
            JsonNode.class);
    }

    // ── Conversations ──

    /**
     * Disable Conversation Alerts
     * <p>{@code DELETE /conversations/{conversation_id}/alerts}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsAlertsDisable(Long conversationId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/alerts",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Enable Conversation Alerts
     * <p>{@code POST /conversations/{conversation_id}/alerts}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsAlertsEnable(Long conversationId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/alerts",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Create Conversation
     * <p>{@code POST /conversations}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsCreate(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("recipient_id") : null; if (_v != null) bodyNode.set("recipient_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("recipients") : null; if (_v != null) bodyNode.set("recipients", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("is_group") : null; if (_v != null) bodyNode.set("is_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("open_invite") : null; if (_v != null) bodyNode.set("open_invite", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_edit_messages") : null; if (_v != null) bodyNode.set("allow_edit_messages", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_sticky_messages") : null; if (_v != null) bodyNode.set("allow_sticky_messages", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_delete_own_messages") : null; if (_v != null) bodyNode.set("allow_delete_own_messages", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("message_body") : null; if (_v != null) bodyNode.set("message_body", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsGet(Long conversationId) throws LolzteamException {
        return client.request(
            "get",
            "/conversations/" + conversationId,
            null,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("recipients", ApiClient.getMapper().valueToTree(recipients));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("user_id", ApiClient.getMapper().valueToTree(userId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsList(String folder, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (folder != null) query.add(new String[]{"folder", String.valueOf(folder)});
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/conversations",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Create Conversation Message
     * <p>{@code POST /conversations/{conversation_id}/messages}</p>
     * @param conversationId Id of conversation.
     * @param messageBody Content of the new message.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesCreate(Long conversationId, String messageBody, Long replyMessageId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (replyMessageId != null) bodyNode.set("reply_message_id", ApiClient.getMapper().valueToTree(replyMessageId));
        bodyNode.set("message_body", ApiClient.getMapper().valueToTree(messageBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/" + conversationId + "/messages",
            null,
            body,
            JsonNode.class);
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
            "/conversations/" + conversationId + "/messages/" + messageId,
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesEdit(Long conversationId, Long messageId, String messageBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message_body", ApiClient.getMapper().valueToTree(messageBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/conversations/" + conversationId + "/messages/" + messageId,
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Conversation Message
     * <p>{@code GET /conversations/messages/{message_id}}</p>
     * @param messageId Id of message.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesGet(Long messageId) throws LolzteamException {
        return client.request(
            "get",
            "/conversations/messages/" + messageId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Conversation Messages
     * <p>{@code GET /conversations/{conversation_id}/messages}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsMessagesList(Long conversationId, java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order") : null;
            if (_v != null) query.add(new String[]{"order", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("before") : null;
            if (_v != null) query.add(new String[]{"before", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("after") : null;
            if (_v != null) query.add(new String[]{"after", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/conversations/" + conversationId + "/messages",
            query,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsReadAll() throws LolzteamException {
        return client.request(
            "post",
            "/conversations/read-all",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Send Content To Saved Messages
     * <p>{@code POST /conversations/save}</p>
     * @param link Content url.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsSave(String link) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("link", ApiClient.getMapper().valueToTree(link));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsSearch(String q, Long conversationId, Boolean searchRecipients) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (q != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(q));
        if (conversationId != null) bodyNode.set("conversation_id", ApiClient.getMapper().valueToTree(conversationId));
        if (searchRecipients != null) bodyNode.set("search_recipients", ApiClient.getMapper().valueToTree(searchRecipients));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/search",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Star Conversation
     * <p>{@code POST /conversations/{conversation_id}/star}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsStar(Long conversationId) throws LolzteamException {
        return client.request(
            "post",
            "/conversations/" + conversationId + "/star",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Start Conversation
     * <p>{@code POST /conversations/start}</p>
     * @param userId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsStart(Object userId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("user_id", ApiClient.getMapper().valueToTree(userId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/conversations/start",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Unstar Conversation
     * <p>{@code DELETE /conversations/{conversation_id}/star}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsUnstar(Long conversationId) throws LolzteamException {
        return client.request(
            "delete",
            "/conversations/" + conversationId + "/star",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Conversation
     * <p>{@code PUT /conversations}</p>
     * @param conversationId Id of conversation.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode conversationsUpdate(Long conversationId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("conversation_id", ApiClient.getMapper().valueToTree(conversationId));
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("open_invite") : null; if (_v != null) bodyNode.set("open_invite", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("history_open") : null; if (_v != null) bodyNode.set("history_open", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_edit_messages") : null; if (_v != null) bodyNode.set("allow_edit_messages", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_sticky_messages") : null; if (_v != null) bodyNode.set("allow_sticky_messages", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_delete_own_messages") : null; if (_v != null) bodyNode.set("allow_delete_own_messages", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/conversations",
            null,
            body,
            JsonNode.class);
    }

    // ── Forms ──

    /**
     * Create Form
     * <p>{@code POST /forms/save}</p>
     * @param formId Form ID
     * @param fields
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode formsCreate(Long formId, Object fields) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("form_id", ApiClient.getMapper().valueToTree(formId));
        bodyNode.set("fields", ApiClient.getMapper().valueToTree(fields));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/forms/save",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Forms List
     * <p>{@code GET /forms}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode formsList(Long page) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        return client.request(
            "get",
            "/forms",
            query,
            null,
            JsonNode.class);
    }

    // ── Forums ──

    /**
     * Edit Feed Options
     * <p>{@code PUT /forums/feed/options}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsEditFeedOptions(java.util.List<Long> nodeIds, java.util.List<String> keywords) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (nodeIds != null) bodyNode.set("node_ids", ApiClient.getMapper().valueToTree(nodeIds));
        if (keywords != null) bodyNode.set("keywords", ApiClient.getMapper().valueToTree(keywords));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsFollow(Long forumId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("post") : null; if (_v != null) bodyNode.set("post", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("alert") : null; if (_v != null) bodyNode.set("alert", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email") : null; if (_v != null) bodyNode.set("email", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prefix_ids") : null; if (_v != null) bodyNode.set("prefix_ids", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("minimal_contest_amount") : null; if (_v != null) bodyNode.set("minimal_contest_amount", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsFollowed(Boolean total) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) query.add(new String[]{"total", String.valueOf(total)});
        return client.request(
            "get",
            "/forums/followed",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Followers
     * <p>{@code GET /forums/{forum_id}/followers}</p>
     * @param forumId Id of forum.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsFollowers(Long forumId) throws LolzteamException {
        return client.request(
            "get",
            "/forums/" + forumId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Forum
     * <p>{@code GET /forums/{forum_id}}</p>
     * @param forumId Id of forum.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsGet(Long forumId) throws LolzteamException {
        return client.request(
            "get",
            "/forums/" + forumId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Feed Options
     * <p>{@code GET /forums/feed/options}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsGetFeedOptions() throws LolzteamException {
        return client.request(
            "get",
            "/forums/feed/options",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Forums Tree
     * <p>{@code GET /forums/grouped}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsGrouped() throws LolzteamException {
        return client.request(
            "get",
            "/forums/grouped",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Forums
     * <p>{@code GET /forums}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode forumsList(Long parentCategoryId, Long parentForumId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentCategoryId != null) query.add(new String[]{"parent_category_id", String.valueOf(parentCategoryId)});
        if (parentForumId != null) query.add(new String[]{"parent_forum_id", String.valueOf(parentForumId)});
        if (order != null) query.add(new String[]{"order", String.valueOf(order)});
        return client.request(
            "get",
            "/forums",
            query,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode linksGet(Long linkId) throws LolzteamException {
        return client.request(
            "get",
            "/link-forums/" + linkId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Links Forum
     * <p>{@code GET /link-forums}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode linksList() throws LolzteamException {
        return client.request(
            "get",
            "/link-forums",
            null,
            null,
            JsonNode.class);
    }

    // ── Navigation ──

    /**
     * Get Navigation
     * <p>{@code GET /navigation}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode navigationList(Long parent) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parent != null) query.add(new String[]{"parent", String.valueOf(parent)});
        return client.request(
            "get",
            "/navigation",
            query,
            null,
            JsonNode.class);
    }

    // ── Notifications ──

    /**
     * Get Notification
     * <p>{@code GET /notifications/{notification_id}/content}</p>
     * @param notificationId Id of notification.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode notificationsGet(Long notificationId) throws LolzteamException {
        return client.request(
            "get",
            "/notifications/" + notificationId + "/content",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Notifications
     * <p>{@code GET /notifications}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode notificationsList(String type, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) query.add(new String[]{"type", String.valueOf(type)});
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/notifications",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Mark Notification Read
     * <p>{@code POST /notifications/read}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode notificationsRead(Long notificationId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (notificationId != null) bodyNode.set("notification_id", ApiClient.getMapper().valueToTree(notificationId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode oAuthToken(String grantType, String clientId, String clientSecret, java.util.Map<String, Object> params) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        bodyBuilder.addFormDataPart("grant_type", String.valueOf(grantType));
        bodyBuilder.addFormDataPart("client_id", String.valueOf(clientId));
        bodyBuilder.addFormDataPart("client_secret", String.valueOf(clientSecret));
        {
            Object _v = params != null ? params.get("scope") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    bodyBuilder.addFormDataPart("scope", String.valueOf(item));
                }
            }
        }
        {
            Object _v = params != null ? params.get("code") : null;
            if (_v != null) bodyBuilder.addFormDataPart("code", String.valueOf(_v));
        }
        {
            Object _v = params != null ? params.get("redirect_uri") : null;
            if (_v != null) bodyBuilder.addFormDataPart("redirect_uri", String.valueOf(_v));
        }
        {
            Object _v = params != null ? params.get("refresh_token") : null;
            if (_v != null) bodyBuilder.addFormDataPart("refresh_token", String.valueOf(_v));
        }
        {
            Object _v = params != null ? params.get("username") : null;
            if (_v != null) bodyBuilder.addFormDataPart("username", String.valueOf(_v));
        }
        {
            Object _v = params != null ? params.get("password") : null;
            if (_v != null) bodyBuilder.addFormDataPart("password", String.valueOf(_v));
        }
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/oauth/token",
            null,
            body,
            JsonNode.class);
    }

    // ── Pages ──

    /**
     * Get Page
     * <p>{@code GET /pages/{page_id}}</p>
     * @param pageId Id of page.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode pagesGet(Long pageId) throws LolzteamException {
        return client.request(
            "get",
            "/pages/" + pageId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Pages
     * <p>{@code GET /pages}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode pagesList(Long parentPageId, String order) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parentPageId != null) query.add(new String[]{"parent_page_id", String.valueOf(parentPageId)});
        if (order != null) query.add(new String[]{"order", String.valueOf(order)});
        return client.request(
            "get",
            "/pages",
            query,
            null,
            JsonNode.class);
    }

    // ── Post comments ──

    /**
     * Create Post Comment
     * <p>{@code POST /posts/comments}</p>
     * @param postId Id of post.
     * @param commentBody Content of the a post comment.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCommentsCreate(Long postId, String commentBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_id", ApiClient.getMapper().valueToTree(postId));
        bodyNode.set("comment_body", ApiClient.getMapper().valueToTree(commentBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts/comments",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Post Comment
     * <p>{@code DELETE /posts/comments}</p>
     * @param postCommentId Id of post comment.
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCommentsEdit(Long postCommentId, String commentBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_comment_id", ApiClient.getMapper().valueToTree(postCommentId));
        bodyNode.set("comment_body", ApiClient.getMapper().valueToTree(commentBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/posts/comments",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Post Comments
     * <p>{@code GET /posts/comments}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCommentsGet(Long postId, Long before, Long beforeComment) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"post_id", String.valueOf(postId)});
        if (before != null) query.add(new String[]{"before", String.valueOf(before)});
        if (beforeComment != null) query.add(new String[]{"before_comment", String.valueOf(beforeComment)});
        return client.request(
            "get",
            "/posts/comments",
            query,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_comment_id", ApiClient.getMapper().valueToTree(postCommentId));
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsCreate(String postBody, Long threadId, Long quotePostId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        if (threadId != null) bodyNode.set("thread_id", ApiClient.getMapper().valueToTree(threadId));
        if (quotePostId != null) bodyNode.set("quote_post_id", ApiClient.getMapper().valueToTree(quotePostId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/posts",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Post
     * <p>{@code DELETE /posts/{post_id}}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsDelete(Long postId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/posts/" + postId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Post
     * <p>{@code PUT /posts/{post_id}}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsEdit(Long postId, String postBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (postBody != null) bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/posts/" + postId,
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Post
     * <p>{@code GET /posts/{post_id}}</p>
     * @param postId Id of post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsGet(Long postId) throws LolzteamException {
        return client.request(
            "get",
            "/posts/" + postId,
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsLikes(Long postId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/posts/" + postId + "/likes",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Posts
     * <p>{@code GET /posts}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsList(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("thread_id") : null;
            if (_v != null) query.add(new String[]{"thread_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page_of_post_id") : null;
            if (_v != null) query.add(new String[]{"page_of_post_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order") : null;
            if (_v != null) query.add(new String[]{"order", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/posts",
            query,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode postsReportReasons(Long postId) throws LolzteamException {
        return client.request(
            "get",
            "/posts/" + postId + "/report",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsCreate(Long profilePostId, String commentBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("profile_post_id", ApiClient.getMapper().valueToTree(profilePostId));
        bodyNode.set("comment_body", ApiClient.getMapper().valueToTree(commentBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts/comments",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsEdit(Long commentId, String commentBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("comment_id", ApiClient.getMapper().valueToTree(commentId));
        bodyNode.set("comment_body", ApiClient.getMapper().valueToTree(commentBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/profile-posts/comments",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Profile Post Comment
     * <p>{@code GET /profile-posts/{profile_post_id}/comments/{comment_id}}</p>
     * @param profilePostId Id of profile post.
     * @param commentId Id of profile post comment.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsGet(Long profilePostId, Long commentId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/comments/" + commentId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Profile Post Comments
     * <p>{@code GET /profile-posts/comments}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCommentsList(Long profilePostId, Long before, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"profile_post_id", String.valueOf(profilePostId)});
        if (before != null) query.add(new String[]{"before", String.valueOf(before)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/profile-posts/comments",
            query,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsCreate(Object userId, String postBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("user_id", ApiClient.getMapper().valueToTree(userId));
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/profile-posts",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Profile Post
     * <p>{@code DELETE /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsDelete(Long profilePostId, String reason) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (reason != null) query.add(new String[]{"reason", String.valueOf(reason)});
        return client.request(
            "delete",
            "/profile-posts/" + profilePostId,
            query,
            null,
            JsonNode.class);
    }

    /**
     * Edit Profile Post
     * <p>{@code PUT /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsEdit(Long profilePostId, String postBody, Boolean disableComments) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (postBody != null) bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        if (disableComments != null) bodyNode.set("disable_comments", ApiClient.getMapper().valueToTree(disableComments));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/profile-posts/" + profilePostId,
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Profile Post
     * <p>{@code GET /profile-posts/{profile_post_id}}</p>
     * @param profilePostId Id of profile post.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsGet(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId,
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsLikes(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/likes",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Profile Posts
     * <p>{@code GET /users/{user_id}/profile-posts}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsList(Object userId, java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("posts_user_id") : null;
            if (_v != null) query.add(new String[]{"posts_user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("fields_include") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"fields_include", String.valueOf(item)});
                }
            }
        }
        return client.request(
            "get",
            "/users/" + userId + "/profile-posts",
            query,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profilePostsReportReasons(Long profilePostId) throws LolzteamException {
        return client.request(
            "get",
            "/profile-posts/" + profilePostId + "/report",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchAll(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("q") : null; if (_v != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tag") : null; if (_v != null) bodyNode.set("tag", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("forum_id") : null; if (_v != null) bodyNode.set("forum_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_id") : null; if (_v != null) bodyNode.set("user_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("page") : null; if (_v != null) bodyNode.set("page", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("limit") : null; if (_v != null) bodyNode.set("limit", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Search Post
     * <p>{@code POST /search/posts}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchPosts(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("q") : null; if (_v != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tag") : null; if (_v != null) bodyNode.set("tag", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("forum_id") : null; if (_v != null) bodyNode.set("forum_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_id") : null; if (_v != null) bodyNode.set("user_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("page") : null; if (_v != null) bodyNode.set("page", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("limit") : null; if (_v != null) bodyNode.set("limit", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("data_limit") : null; if (_v != null) bodyNode.set("data_limit", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/posts",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Search Profile Posts
     * <p>{@code POST /search/profile-posts}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchProfilePosts(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("q") : null; if (_v != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_id") : null; if (_v != null) bodyNode.set("user_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("page") : null; if (_v != null) bodyNode.set("page", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("limit") : null; if (_v != null) bodyNode.set("limit", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/profile-posts",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Search Results
     * <p>{@code GET /search/{search_id}/results}</p>
     * @param searchId Search ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchResults(String searchId, Long page, Long limit) throws LolzteamException {
        return client.requestSearch(
            "get",
            "/search/" + searchId + "/results",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Search Tagged
     * <p>{@code POST /search/tagged}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchTagged(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("tag") : null; if (_v != null) bodyNode.set("tag", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tags") : null; if (_v != null) bodyNode.set("tags", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("page") : null; if (_v != null) bodyNode.set("page", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("limit") : null; if (_v != null) bodyNode.set("limit", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/tagged",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Search Thread
     * <p>{@code POST /search/threads}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchThreads(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("q") : null; if (_v != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tag") : null; if (_v != null) bodyNode.set("tag", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("forum_id") : null; if (_v != null) bodyNode.set("forum_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_id") : null; if (_v != null) bodyNode.set("user_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("page") : null; if (_v != null) bodyNode.set("page", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("limit") : null; if (_v != null) bodyNode.set("limit", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("data_limit") : null; if (_v != null) bodyNode.set("data_limit", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/threads",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Search Users
     * <p>{@code POST /search/users}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode searchUsers(String q) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (q != null) bodyNode.set("q", ApiClient.getMapper().valueToTree(q));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.requestSearch(
            "post",
            "/search/users",
            null,
            body,
            JsonNode.class);
    }

    // ── Content Tagging ──

    /**
     * Get Filtered Content
     * <p>{@code GET /tags/find}</p>
     * @param tag tag to filter. Tags start with the query will be returned.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode tagsFind(String tag) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"tag", String.valueOf(tag)});
        return client.request(
            "get",
            "/tags/find",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Tagged Content
     * <p>{@code GET /tags/{tag_id}}</p>
     * @param tagId Id of tag.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode tagsGet(Long tagId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/tags/" + tagId,
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Tags
     * <p>{@code GET /tags/list}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode tagsList(Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/tags/list",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Popular Tags
     * <p>{@code GET /tags}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode tagsPopular() throws LolzteamException {
        return client.request(
            "get",
            "/tags",
            null,
            null,
            JsonNode.class);
    }

    // ── Threads ──

    /**
     * Bump Thread
     * <p>{@code POST /threads/{thread_id}/bump}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsBump(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/threads/" + threadId + "/bump",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Create Claim
     * <p>{@code POST /claims}</p>
     * @param asResponder To whom the complaint is filed. Specify a nickname or a link to the profile.
     * @param asIsMarketDeal Did you buy account on the market?
     * @param asAmount Indicate the amount by which the responder deceived you.
     * @param transferType The transaction took place through a guarantor or there was a transfer to the market with a hold? Required if **as_is_market_deal** is 0.
     * @param postBody You should describe what's happened. - describe the situation in a nutshell. If you wish, you can describe the situation in more detail using the &quot;Spoiler&quot; function. - attach screenshots of correspondence. You may upload to the site [Imgur](https://imgur.com/upload) - for convenience, use Ctrl + V when uploading screenshots to the album. - other evidence; - notify the respondent about the complaint you created, familiarize him with hidden content  Describe the situation in as much detail as possible.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsClaim(String asResponder, Boolean asIsMarketDeal, Double asAmount, String transferType, String postBody, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("as_responder", ApiClient.getMapper().valueToTree(asResponder));
        bodyNode.set("as_is_market_deal", ApiClient.getMapper().valueToTree(asIsMarketDeal));
        { Object _v = params != null ? params.get("as_market_item_id") : null; if (_v != null) bodyNode.set("as_market_item_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("as_data") : null; if (_v != null) bodyNode.set("as_data", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("as_amount", ApiClient.getMapper().valueToTree(asAmount));
        { Object _v = params != null ? params.get("currency") : null; if (_v != null) bodyNode.set("currency", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("transfer_type", ApiClient.getMapper().valueToTree(transferType));
        { Object _v = params != null ? params.get("pay_claim") : null; if (_v != null) bodyNode.set("pay_claim", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("as_funds_receipt") : null; if (_v != null) bodyNode.set("as_funds_receipt", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("as_tg_login_screenshot") : null; if (_v != null) bodyNode.set("as_tg_login_screenshot", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tags") : null; if (_v != null) bodyNode.set("tags", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hide_contacts") : null; if (_v != null) bodyNode.set("hide_contacts", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_hidden_content") : null; if (_v != null) bodyNode.set("allow_ask_hidden_content", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("reply_group") : null; if (_v != null) bodyNode.set("reply_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("comment_ignore_group") : null; if (_v != null) bodyNode.set("comment_ignore_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("dont_alert_followers") : null; if (_v != null) bodyNode.set("dont_alert_followers", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_date") : null; if (_v != null) bodyNode.set("schedule_date", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_time") : null; if (_v != null) bodyNode.set("schedule_time", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_state") : null; if (_v != null) bodyNode.set("watch_thread_state", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread") : null; if (_v != null) bodyNode.set("watch_thread", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_email") : null; if (_v != null) bodyNode.set("watch_thread_email", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/claims",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Create Thread
     * <p>{@code POST /threads}</p>
     * @param postBody Content of the new thread.
     * @param forumId Id of the target forum.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsCreate(String postBody, Long forumId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        bodyNode.set("forum_id", ApiClient.getMapper().valueToTree(forumId));
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prefix_id") : null; if (_v != null) bodyNode.set("prefix_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tags") : null; if (_v != null) bodyNode.set("tags", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hide_contacts") : null; if (_v != null) bodyNode.set("hide_contacts", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_hidden_content") : null; if (_v != null) bodyNode.set("allow_ask_hidden_content", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("reply_group") : null; if (_v != null) bodyNode.set("reply_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("comment_ignore_group") : null; if (_v != null) bodyNode.set("comment_ignore_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("dont_alert_followers") : null; if (_v != null) bodyNode.set("dont_alert_followers", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_date") : null; if (_v != null) bodyNode.set("schedule_date", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_time") : null; if (_v != null) bodyNode.set("schedule_time", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_state") : null; if (_v != null) bodyNode.set("watch_thread_state", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread") : null; if (_v != null) bodyNode.set("watch_thread", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_email") : null; if (_v != null) bodyNode.set("watch_thread_email", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/threads",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Create Contest
     * <p>{@code POST /contests}</p>
     * @param postBody Content of the new contest.
     * @param contestType Contest type.
     * @param prizeType Prize type.
     * @param requireLikeCount Sympathies for this week.
     * @param requireTotalLikeCount Sympathies for all time.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsCreateContest(String postBody, String contestType, String prizeType, Long requireLikeCount, Long requireTotalLikeCount, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("contest_type", ApiClient.getMapper().valueToTree(contestType));
        { Object _v = params != null ? params.get("length_value") : null; if (_v != null) bodyNode.set("length_value", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("length_option") : null; if (_v != null) bodyNode.set("length_option", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("prize_type", ApiClient.getMapper().valueToTree(prizeType));
        { Object _v = params != null ? params.get("count_winners") : null; if (_v != null) bodyNode.set("count_winners", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prize_data_money") : null; if (_v != null) bodyNode.set("prize_data_money", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("is_money_places") : null; if (_v != null) bodyNode.set("is_money_places", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prize_data_places") : null; if (_v != null) bodyNode.set("prize_data_places", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prize_data_upgrade") : null; if (_v != null) bodyNode.set("prize_data_upgrade", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("require_like_count", ApiClient.getMapper().valueToTree(requireLikeCount));
        bodyNode.set("require_total_like_count", ApiClient.getMapper().valueToTree(requireTotalLikeCount));
        { Object _v = params != null ? params.get("secret_answer") : null; if (_v != null) bodyNode.set("secret_answer", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tags") : null; if (_v != null) bodyNode.set("tags", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("reply_group") : null; if (_v != null) bodyNode.set("reply_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("comment_ignore_group") : null; if (_v != null) bodyNode.set("comment_ignore_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("dont_alert_followers") : null; if (_v != null) bodyNode.set("dont_alert_followers", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hide_contacts") : null; if (_v != null) bodyNode.set("hide_contacts", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_hidden_content") : null; if (_v != null) bodyNode.set("allow_ask_hidden_content", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_date") : null; if (_v != null) bodyNode.set("schedule_date", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("schedule_time") : null; if (_v != null) bodyNode.set("schedule_time", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_state") : null; if (_v != null) bodyNode.set("watch_thread_state", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread") : null; if (_v != null) bodyNode.set("watch_thread", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("watch_thread_email") : null; if (_v != null) bodyNode.set("watch_thread_email", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/contests",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Thread
     * <p>{@code DELETE /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsDelete(Long threadId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/threads/" + threadId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit thread
     * <p>{@code PUT /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsEdit(Long threadId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prefix_id") : null; if (_v != null) bodyNode.set("prefix_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("tags") : null; if (_v != null) bodyNode.set("tags", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("discussion_open") : null; if (_v != null) bodyNode.set("discussion_open", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hide_contacts") : null; if (_v != null) bodyNode.set("hide_contacts", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_hidden_content") : null; if (_v != null) bodyNode.set("allow_ask_hidden_content", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("reply_group") : null; if (_v != null) bodyNode.set("reply_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("comment_ignore_group") : null; if (_v != null) bodyNode.set("comment_ignore_group", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/threads/" + threadId,
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsFollow(Long threadId, Boolean email) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (email != null) bodyNode.set("email", ApiClient.getMapper().valueToTree(email));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsFollowed(Boolean total, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) query.add(new String[]{"total", String.valueOf(total)});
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
            JsonNode.class);
    }

    /**
     * Get Thread Followers
     * <p>{@code GET /threads/{thread_id}/followers}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsFollowers(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/followers",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Thread
     * <p>{@code GET /threads/{thread_id}}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsGet(Long threadId, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/threads/" + threadId,
            query,
            null,
            JsonNode.class);
    }

    /**
     * Hide Thread
     * <p>{@code POST /threads/{thread_id}/hide}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsHide(Long threadId) throws LolzteamException {
        return client.request(
            "post",
            "/threads/" + threadId + "/hide",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Threads
     * <p>{@code GET /threads}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsList(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("forum_id") : null;
            if (_v != null) query.add(new String[]{"forum_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tab") : null;
            if (_v != null) query.add(new String[]{"tab", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("state") : null;
            if (_v != null) query.add(new String[]{"state", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("period") : null;
            if (_v != null) query.add(new String[]{"period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title_only") : null;
            if (_v != null) query.add(new String[]{"title_only", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("creator_user_id") : null;
            if (_v != null) query.add(new String[]{"creator_user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sticky") : null;
            if (_v != null) query.add(new String[]{"sticky", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("prefix_ids") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"prefix_ids[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("prefix_ids_not") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"prefix_ids_not[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("thread_tag_id") : null;
            if (_v != null) query.add(new String[]{"thread_tag_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order") : null;
            if (_v != null) query.add(new String[]{"order", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("direction") : null;
            if (_v != null) query.add(new String[]{"direction", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("thread_create_date") : null;
            if (_v != null) query.add(new String[]{"thread_create_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("thread_update_date") : null;
            if (_v != null) query.add(new String[]{"thread_update_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("fields_include") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"fields_include", String.valueOf(item)});
                }
            }
        }
        return client.request(
            "get",
            "/threads",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Move Thread
     * <p>{@code POST /threads/{thread_id}/move}</p>
     * @param threadId Id of thread.
     * @param nodeId Forum id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsMove(Long threadId, String nodeId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("node_id", ApiClient.getMapper().valueToTree(nodeId));
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("prefix_id") : null; if (_v != null) bodyNode.set("prefix_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("apply_thread_prefix") : null; if (_v != null) bodyNode.set("apply_thread_prefix", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("send_alert") : null; if (_v != null) bodyNode.set("send_alert", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsNavigation(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/navigation",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Poll
     * <p>{@code GET /threads/{thread_id}/poll}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsPollGet(Long threadId) throws LolzteamException {
        return client.request(
            "get",
            "/threads/" + threadId + "/poll",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Vote Poll
     * <p>{@code POST /threads/{thread_id}/poll/votes}</p>
     * @param threadId Id of thread.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsPollVote(Long threadId, Long responseId, java.util.List<Long> responseIds) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (responseId != null) bodyNode.set("response_id", ApiClient.getMapper().valueToTree(responseId));
        if (responseIds != null) bodyNode.set("response_ids", ApiClient.getMapper().valueToTree(responseIds));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsRecent(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("days") : null;
            if (_v != null) query.add(new String[]{"days", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("forum_id") : null;
            if (_v != null) query.add(new String[]{"forum_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("data_limit") : null;
            if (_v != null) query.add(new String[]{"data_limit", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/threads/recent",
            query,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode threadsUnread(Long limit, Long forumId, Long dataLimit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        if (forumId != null) query.add(new String[]{"forum_id", String.valueOf(forumId)});
        if (dataLimit != null) query.add(new String[]{"data_limit", String.valueOf(dataLimit)});
        return client.request(
            "get",
            "/threads/new",
            query,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersAvatarCrop(Object userId, Long x, Long y, Long crop) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (x != null) bodyNode.set("x", ApiClient.getMapper().valueToTree(x));
        if (y != null) bodyNode.set("y", ApiClient.getMapper().valueToTree(y));
        if (crop != null) bodyNode.set("crop", ApiClient.getMapper().valueToTree(crop));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/users/" + userId + "/avatar/crop",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Avatar
     * <p>{@code DELETE /users/{user_id}/avatar}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersAvatarDelete(Object userId) throws LolzteamException {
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersAvatarUpload(Object userId, String avatar, Long x, Long y, Long crop) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        bodyBuilder.addFormDataPart("avatar", String.valueOf(avatar));
        if (x != null) bodyBuilder.addFormDataPart("x", String.valueOf(x));
        if (y != null) bodyBuilder.addFormDataPart("y", String.valueOf(y));
        if (crop != null) bodyBuilder.addFormDataPart("crop", String.valueOf(crop));
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/users/" + userId + "/avatar",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Crop Background
     * <p>{@code POST /users/{user_id}/background/crop}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersBackgroundCrop(Object userId, Long x, Long y, Long crop) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (x != null) bodyNode.set("x", ApiClient.getMapper().valueToTree(x));
        if (y != null) bodyNode.set("y", ApiClient.getMapper().valueToTree(y));
        if (crop != null) bodyNode.set("crop", ApiClient.getMapper().valueToTree(crop));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/users/" + userId + "/background/crop",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Background
     * <p>{@code DELETE /users/{user_id}/background}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersBackgroundDelete(Object userId) throws LolzteamException {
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersBackgroundUpload(Object userId, String background, Long x, Long y, Long crop) throws LolzteamException {
        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        bodyBuilder.addFormDataPart("background", String.valueOf(background));
        if (x != null) bodyBuilder.addFormDataPart("x", String.valueOf(x));
        if (y != null) bodyBuilder.addFormDataPart("y", String.valueOf(y));
        if (crop != null) bodyBuilder.addFormDataPart("crop", String.valueOf(crop));
        RequestBody body = bodyBuilder.build();
        return client.request(
            "post",
            "/users/" + userId + "/background",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get User Claims
     * <p>{@code GET /users/{user_id}/claims}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersClaims(Object userId, String type, String claimState) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) query.add(new String[]{"type", String.valueOf(type)});
        if (claimState != null) query.add(new String[]{"claim_state", String.valueOf(claimState)});
        return client.request(
            "get",
            "/users/" + userId + "/claims",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Contents
     * <p>{@code GET /users/{user_id}/timeline}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersContents(Object userId, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/users/" + userId + "/timeline",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Edit User
     * <p>{@code PUT /users/{user_id}}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersEdit(Object userId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("username") : null; if (_v != null) bodyNode.set("username", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_title") : null; if (_v != null) bodyNode.set("user_title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("display_group_id") : null; if (_v != null) bodyNode.set("display_group_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("display_icon_group_id") : null; if (_v != null) bodyNode.set("display_icon_group_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("display_banner_id") : null; if (_v != null) bodyNode.set("display_banner_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("conv_welcome_message") : null; if (_v != null) bodyNode.set("conv_welcome_message", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_dob_day") : null; if (_v != null) bodyNode.set("user_dob_day", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_dob_month") : null; if (_v != null) bodyNode.set("user_dob_month", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("user_dob_year") : null; if (_v != null) bodyNode.set("user_dob_year", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("secret_answer") : null; if (_v != null) bodyNode.set("secret_answer", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("secret_answer_type") : null; if (_v != null) bodyNode.set("secret_answer_type", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("short_link") : null; if (_v != null) bodyNode.set("short_link", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("language_id") : null; if (_v != null) bodyNode.set("language_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("gender") : null; if (_v != null) bodyNode.set("gender", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("timezone") : null; if (_v != null) bodyNode.set("timezone", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("receive_admin_email") : null; if (_v != null) bodyNode.set("receive_admin_email", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("activity_visible") : null; if (_v != null) bodyNode.set("activity_visible", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("show_dob_date") : null; if (_v != null) bodyNode.set("show_dob_date", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("show_dob_year") : null; if (_v != null) bodyNode.set("show_dob_year", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hide_username_change_logs") : null; if (_v != null) bodyNode.set("hide_username_change_logs", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_view_profile") : null; if (_v != null) bodyNode.set("allow_view_profile", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_post_profile") : null; if (_v != null) bodyNode.set("allow_post_profile", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_send_personal_conversation") : null; if (_v != null) bodyNode.set("allow_send_personal_conversation", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_invite_group") : null; if (_v != null) bodyNode.set("allow_invite_group", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_receive_news_feed") : null; if (_v != null) bodyNode.set("allow_receive_news_feed", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("alert") : null; if (_v != null) bodyNode.set("alert", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("fields") : null; if (_v != null) bodyNode.set("fields", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/users/" + userId,
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get User Fields
     * <p>{@code GET /users/fields}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFields() throws LolzteamException {
        return client.request(
            "get",
            "/users/fields",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Find Users
     * <p>{@code GET /users/find}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFind(String username, Object customFields, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (username != null) query.add(new String[]{"username", String.valueOf(username)});
        if (customFields != null) query.add(new String[]{"custom_fields", String.valueOf(customFields)});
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
            JsonNode.class);
    }

    /**
     * Follow User
     * <p>{@code POST /users/{user_id}/followers}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFollow(Object userId) throws LolzteamException {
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFollowers(Object userId, String order, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (order != null) query.add(new String[]{"order", String.valueOf(order)});
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/users/" + userId + "/followers",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Followed Users By User
     * <p>{@code GET /users/{user_id}/followings}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersFollowings(Object userId, String order, Long page, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (order != null) query.add(new String[]{"order", String.valueOf(order)});
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
        return client.request(
            "get",
            "/users/" + userId + "/followings",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get User
     * <p>{@code GET /users/{user_id}}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersGet(Object userId, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/users/" + userId,
            query,
            null,
            JsonNode.class);
    }

    /**
     * Ignore User
     * <p>{@code POST /users/{user_id}/ignore}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersIgnore(Object userId) throws LolzteamException {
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersIgnoreEdit(Object userId, Boolean ignoreConversations, Boolean ignoreContent, Boolean restrictViewProfile) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (ignoreConversations != null) query.add(new String[]{"ignore_conversations", String.valueOf(ignoreConversations)});
        if (ignoreContent != null) query.add(new String[]{"ignore_content", String.valueOf(ignoreContent)});
        if (restrictViewProfile != null) query.add(new String[]{"restrict_view_profile", String.valueOf(restrictViewProfile)});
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersIgnored(Boolean total) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (total != null) query.add(new String[]{"total", String.valueOf(total)});
        return client.request(
            "get",
            "/users/ignored",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get User Likes
     * <p>{@code GET /users/{user_id}/likes}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersLikes(Object userId, java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("node_id") : null;
            if (_v != null) query.add(new String[]{"node_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("like_type") : null;
            if (_v != null) query.add(new String[]{"like_type", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("type") : null;
            if (_v != null) query.add(new String[]{"type", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("content_type") : null;
            if (_v != null) query.add(new String[]{"content_type", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("search_user_id") : null;
            if (_v != null) query.add(new String[]{"search_user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("stats") : null;
            if (_v != null) query.add(new String[]{"stats", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/users/" + userId + "/likes",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Users
     * <p>{@code GET /users}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersList(Long page, Long limit, java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) query.add(new String[]{"page", String.valueOf(page)});
        if (limit != null) query.add(new String[]{"limit", String.valueOf(limit)});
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
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersSAReset() throws LolzteamException {
        return client.request(
            "post",
            "/account/secret-answer/reset",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Secret Answer Types
     * <p>{@code GET /users/secret-answer/types}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersSecretAnswerTypes() throws LolzteamException {
        return client.request(
            "get",
            "/users/secret-answer/types",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Trophies
     * <p>{@code GET /users/{user_id}/trophies}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersTrophies(Object userId) throws LolzteamException {
        return client.request(
            "get",
            "/users/" + userId + "/trophies",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unfollow User
     * <p>{@code DELETE /users/{user_id}/followers}</p>
     * @param userId User ID. &gt; You can use shortlink `me` to interact with your profile.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode usersUnfollow(Object userId) throws LolzteamException {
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
    public JsonNode usersUnignore(Object userId) throws LolzteamException {
        return client.request(
            "delete",
            "/users/" + userId + "/ignore",
            null,
            null,
            JsonNode.class);
    }
}

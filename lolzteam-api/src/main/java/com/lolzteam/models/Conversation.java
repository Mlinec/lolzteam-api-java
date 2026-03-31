package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Conversation {

    @JsonProperty("conversation_id")
    private Long conversationId;

    @JsonProperty("conversation_title")
    private String conversationTitle;

    @JsonProperty("creator_user_id")
    private Long creatorUserId;

    @JsonProperty("creator_username")
    private String creatorUsername;

    @JsonProperty("creator_username_html")
    private String creatorUsernameHtml;

    @JsonProperty("conversation_create_date")
    private Long conversationCreateDate;

    @JsonProperty("conversation_update_date")
    private Long conversationUpdateDate;

    @JsonProperty("conversation_last_read_date")
    private Long conversationLastReadDate;

    @JsonProperty("conversation_online_count")
    private Long conversationOnlineCount;

    @JsonProperty("is_starred")
    private Long isStarred;

    @JsonProperty("is_group")
    private Long isGroup;

    @JsonProperty("is_unread")
    private Long isUnread;

    @JsonProperty("alerts")
    private Long alerts;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("conversation_message_count")
    private Long conversationMessageCount;

    @JsonProperty("conversation_is_new")
    private Boolean conversationIsNew;

    @JsonProperty("creator_is_ignored")
    private Boolean creatorIsIgnored;

    @JsonProperty("conversation_is_open")
    private Boolean conversationIsOpen;

    @JsonProperty("conversation_is_deleted")
    private Boolean conversationIsDeleted;

    @JsonProperty("recipient")
    private JsonNode recipient;

    @JsonProperty("recipients")
    private java.util.List<JsonNode> recipients;

    @JsonProperty("links")
    private JsonNode links;

    public Conversation() {}

    public Long getConversationId() {
        return conversationId;
    }

    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }

    public String getConversationTitle() {
        return conversationTitle;
    }

    public void setConversationTitle(String conversationTitle) {
        this.conversationTitle = conversationTitle;
    }

    public Long getCreatorUserId() {
        return creatorUserId;
    }

    public void setCreatorUserId(Long creatorUserId) {
        this.creatorUserId = creatorUserId;
    }

    public String getCreatorUsername() {
        return creatorUsername;
    }

    public void setCreatorUsername(String creatorUsername) {
        this.creatorUsername = creatorUsername;
    }

    public String getCreatorUsernameHtml() {
        return creatorUsernameHtml;
    }

    public void setCreatorUsernameHtml(String creatorUsernameHtml) {
        this.creatorUsernameHtml = creatorUsernameHtml;
    }

    public Long getConversationCreateDate() {
        return conversationCreateDate;
    }

    public void setConversationCreateDate(Long conversationCreateDate) {
        this.conversationCreateDate = conversationCreateDate;
    }

    public Long getConversationUpdateDate() {
        return conversationUpdateDate;
    }

    public void setConversationUpdateDate(Long conversationUpdateDate) {
        this.conversationUpdateDate = conversationUpdateDate;
    }

    public Long getConversationLastReadDate() {
        return conversationLastReadDate;
    }

    public void setConversationLastReadDate(Long conversationLastReadDate) {
        this.conversationLastReadDate = conversationLastReadDate;
    }

    public Long getConversationOnlineCount() {
        return conversationOnlineCount;
    }

    public void setConversationOnlineCount(Long conversationOnlineCount) {
        this.conversationOnlineCount = conversationOnlineCount;
    }

    public Long getIsStarred() {
        return isStarred;
    }

    public void setIsStarred(Long isStarred) {
        this.isStarred = isStarred;
    }

    public Long getIsGroup() {
        return isGroup;
    }

    public void setIsGroup(Long isGroup) {
        this.isGroup = isGroup;
    }

    public Long getIsUnread() {
        return isUnread;
    }

    public void setIsUnread(Long isUnread) {
        this.isUnread = isUnread;
    }

    public Long getAlerts() {
        return alerts;
    }

    public void setAlerts(Long alerts) {
        this.alerts = alerts;
    }

    public JsonNode getPermissions() {
        return permissions;
    }

    public void setPermissions(JsonNode permissions) {
        this.permissions = permissions;
    }

    public Long getConversationMessageCount() {
        return conversationMessageCount;
    }

    public void setConversationMessageCount(Long conversationMessageCount) {
        this.conversationMessageCount = conversationMessageCount;
    }

    public Boolean getConversationIsNew() {
        return conversationIsNew;
    }

    public void setConversationIsNew(Boolean conversationIsNew) {
        this.conversationIsNew = conversationIsNew;
    }

    public Boolean getCreatorIsIgnored() {
        return creatorIsIgnored;
    }

    public void setCreatorIsIgnored(Boolean creatorIsIgnored) {
        this.creatorIsIgnored = creatorIsIgnored;
    }

    public Boolean getConversationIsOpen() {
        return conversationIsOpen;
    }

    public void setConversationIsOpen(Boolean conversationIsOpen) {
        this.conversationIsOpen = conversationIsOpen;
    }

    public Boolean getConversationIsDeleted() {
        return conversationIsDeleted;
    }

    public void setConversationIsDeleted(Boolean conversationIsDeleted) {
        this.conversationIsDeleted = conversationIsDeleted;
    }

    public JsonNode getRecipient() {
        return recipient;
    }

    public void setRecipient(JsonNode recipient) {
        this.recipient = recipient;
    }

    public java.util.List<JsonNode> getRecipients() {
        return recipients;
    }

    public void setRecipients(java.util.List<JsonNode> recipients) {
        this.recipients = recipients;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    @Override
    public String toString() {
        return "Conversation{" +
            "conversationId=" + conversationId +
            ", conversationTitle=" + conversationTitle +
            ", creatorUserId=" + creatorUserId +
            ", creatorUsername=" + creatorUsername +
            ", creatorUsernameHtml=" + creatorUsernameHtml +
            ", conversationCreateDate=" + conversationCreateDate +
            ", conversationUpdateDate=" + conversationUpdateDate +
            ", conversationLastReadDate=" + conversationLastReadDate +
            ", conversationOnlineCount=" + conversationOnlineCount +
            ", isStarred=" + isStarred +
            ", isGroup=" + isGroup +
            ", isUnread=" + isUnread +
            ", alerts=" + alerts +
            ", permissions=" + permissions +
            ", conversationMessageCount=" + conversationMessageCount +
            ", conversationIsNew=" + conversationIsNew +
            ", creatorIsIgnored=" + creatorIsIgnored +
            ", conversationIsOpen=" + conversationIsOpen +
            ", conversationIsDeleted=" + conversationIsDeleted +
            ", recipient=" + recipient +
            ", recipients=" + recipients +
            ", links=" + links +
            "}";
    }
}

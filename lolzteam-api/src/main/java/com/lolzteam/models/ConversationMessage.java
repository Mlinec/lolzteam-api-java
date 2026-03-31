package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationMessage {

    @JsonProperty("message_id")
    private Long messageId;

    @JsonProperty("conversation_id")
    private Long conversationId;

    @JsonProperty("creator_user_id")
    private Long creatorUserId;

    @JsonProperty("creator_username")
    private String creatorUsername;

    @JsonProperty("creator_username_html")
    private String creatorUsernameHtml;

    @JsonProperty("message_create_date")
    private Long messageCreateDate;

    @JsonProperty("message_is_unread")
    private Long messageIsUnread;

    @JsonProperty("message_need_translate")
    private Boolean messageNeedTranslate;

    @JsonProperty("message_is_system")
    private Boolean messageIsSystem;

    @JsonProperty("message_edit_date")
    private Long messageEditDate;

    @JsonProperty("message_body")
    private String messageBody;

    @JsonProperty("message_body_html")
    private String messageBodyHtml;

    @JsonProperty("message_body_plain_text")
    private String messageBodyPlainText;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    public ConversationMessage() {}

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public Long getConversationId() {
        return conversationId;
    }

    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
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

    public Long getMessageCreateDate() {
        return messageCreateDate;
    }

    public void setMessageCreateDate(Long messageCreateDate) {
        this.messageCreateDate = messageCreateDate;
    }

    public Long getMessageIsUnread() {
        return messageIsUnread;
    }

    public void setMessageIsUnread(Long messageIsUnread) {
        this.messageIsUnread = messageIsUnread;
    }

    public Boolean getMessageNeedTranslate() {
        return messageNeedTranslate;
    }

    public void setMessageNeedTranslate(Boolean messageNeedTranslate) {
        this.messageNeedTranslate = messageNeedTranslate;
    }

    public Boolean getMessageIsSystem() {
        return messageIsSystem;
    }

    public void setMessageIsSystem(Boolean messageIsSystem) {
        this.messageIsSystem = messageIsSystem;
    }

    public Long getMessageEditDate() {
        return messageEditDate;
    }

    public void setMessageEditDate(Long messageEditDate) {
        this.messageEditDate = messageEditDate;
    }

    public String getMessageBody() {
        return messageBody;
    }

    public void setMessageBody(String messageBody) {
        this.messageBody = messageBody;
    }

    public String getMessageBodyHtml() {
        return messageBodyHtml;
    }

    public void setMessageBodyHtml(String messageBodyHtml) {
        this.messageBodyHtml = messageBodyHtml;
    }

    public String getMessageBodyPlainText() {
        return messageBodyPlainText;
    }

    public void setMessageBodyPlainText(String messageBodyPlainText) {
        this.messageBodyPlainText = messageBodyPlainText;
    }

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public JsonNode getPermissions() {
        return permissions;
    }

    public void setPermissions(JsonNode permissions) {
        this.permissions = permissions;
    }

    @Override
    public String toString() {
        return "ConversationMessage{" +
            "messageId=" + messageId +
            ", conversationId=" + conversationId +
            ", creatorUserId=" + creatorUserId +
            ", creatorUsername=" + creatorUsername +
            ", creatorUsernameHtml=" + creatorUsernameHtml +
            ", messageCreateDate=" + messageCreateDate +
            ", messageIsUnread=" + messageIsUnread +
            ", messageNeedTranslate=" + messageNeedTranslate +
            ", messageIsSystem=" + messageIsSystem +
            ", messageEditDate=" + messageEditDate +
            ", messageBody=" + messageBody +
            ", messageBodyHtml=" + messageBodyHtml +
            ", messageBodyPlainText=" + messageBodyPlainText +
            ", userIsIgnored=" + userIsIgnored +
            ", links=" + links +
            ", permissions=" + permissions +
            "}";
    }
}

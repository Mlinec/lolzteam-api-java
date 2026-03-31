package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Notification {

    @JsonProperty("notification_id")
    private Long notificationId;

    @JsonProperty("notification_create_date")
    private Long notificationCreateDate;

    @JsonProperty("content_type")
    private String contentType;

    @JsonProperty("content_id")
    private Long contentId;

    @JsonProperty("content_action")
    private String contentAction;

    @JsonProperty("notification_is_unread")
    private Boolean notificationIsUnread;

    @JsonProperty("creator_user_id")
    private Long creatorUserId;

    @JsonProperty("creator_username")
    private String creatorUsername;

    @JsonProperty("creator_username_html")
    private String creatorUsernameHtml;

    @JsonProperty("notification_type")
    private String notificationType;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("notification_html")
    private String notificationHtml;

    public Notification() {}

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public Long getNotificationCreateDate() {
        return notificationCreateDate;
    }

    public void setNotificationCreateDate(Long notificationCreateDate) {
        this.notificationCreateDate = notificationCreateDate;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Long getContentId() {
        return contentId;
    }

    public void setContentId(Long contentId) {
        this.contentId = contentId;
    }

    public String getContentAction() {
        return contentAction;
    }

    public void setContentAction(String contentAction) {
        this.contentAction = contentAction;
    }

    public Boolean getNotificationIsUnread() {
        return notificationIsUnread;
    }

    public void setNotificationIsUnread(Boolean notificationIsUnread) {
        this.notificationIsUnread = notificationIsUnread;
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

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public String getNotificationHtml() {
        return notificationHtml;
    }

    public void setNotificationHtml(String notificationHtml) {
        this.notificationHtml = notificationHtml;
    }

    @Override
    public String toString() {
        return "Notification{" +
            "notificationId=" + notificationId +
            ", notificationCreateDate=" + notificationCreateDate +
            ", contentType=" + contentType +
            ", contentId=" + contentId +
            ", contentAction=" + contentAction +
            ", notificationIsUnread=" + notificationIsUnread +
            ", creatorUserId=" + creatorUserId +
            ", creatorUsername=" + creatorUsername +
            ", creatorUsernameHtml=" + creatorUsernameHtml +
            ", notificationType=" + notificationType +
            ", links=" + links +
            ", notificationHtml=" + notificationHtml +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationsListResponse {

    @JsonProperty("notifications")
    private java.util.List<Notification> notifications;

    @JsonProperty("notifications_total")
    private Long notificationsTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public NotificationsListResponse() {}

    public java.util.List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(java.util.List<Notification> notifications) {
        this.notifications = notifications;
    }

    public Long getNotificationsTotal() {
        return notificationsTotal;
    }

    public void setNotificationsTotal(Long notificationsTotal) {
        this.notificationsTotal = notificationsTotal;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "NotificationsListResponse{" +
            "notifications=" + notifications +
            ", notificationsTotal=" + notificationsTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

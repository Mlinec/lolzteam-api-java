package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationsGetResponse {

    @JsonProperty("notification_id")
    private Long notificationId;

    @JsonProperty("notification")
    private Notification notification;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public NotificationsGetResponse() {}

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public Notification getNotification() {
        return notification;
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "NotificationsGetResponse{" +
            "notificationId=" + notificationId +
            ", notification=" + notification +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

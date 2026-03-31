package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxMessage {

    @JsonProperty("can_report")
    private Boolean canReport;

    @JsonProperty("date")
    private Long date;

    @JsonProperty("is_deleted")
    private Boolean isDeleted;

    @JsonProperty("message")
    private String message;

    @JsonProperty("message_id")
    private Long messageId;

    @JsonProperty("messageJson")
    private String messageJson;

    @JsonProperty("messageRaw")
    private String messageRaw;

    @JsonProperty("room")
    private JsonNode room;

    @JsonProperty("user")
    private JsonNode user;

    public ChatboxMessage() {}

    public Boolean getCanReport() {
        return canReport;
    }

    public void setCanReport(Boolean canReport) {
        this.canReport = canReport;
    }

    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public String getMessageJson() {
        return messageJson;
    }

    public void setMessageJson(String messageJson) {
        this.messageJson = messageJson;
    }

    public String getMessageRaw() {
        return messageRaw;
    }

    public void setMessageRaw(String messageRaw) {
        this.messageRaw = messageRaw;
    }

    public JsonNode getRoom() {
        return room;
    }

    public void setRoom(JsonNode room) {
        this.room = room;
    }

    public JsonNode getUser() {
        return user;
    }

    public void setUser(JsonNode user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "ChatboxMessage{" +
            "canReport=" + canReport +
            ", date=" + date +
            ", isDeleted=" + isDeleted +
            ", message=" + message +
            ", messageId=" + messageId +
            ", messageJson=" + messageJson +
            ", messageRaw=" + messageRaw +
            ", room=" + room +
            ", user=" + user +
            "}";
    }
}

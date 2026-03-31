package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsMessagesListResponse {

    @JsonProperty("messages")
    private java.util.List<ConversationMessage> messages;

    @JsonProperty("messages_total")
    private Long messagesTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsMessagesListResponse() {}

    public java.util.List<ConversationMessage> getMessages() {
        return messages;
    }

    public void setMessages(java.util.List<ConversationMessage> messages) {
        this.messages = messages;
    }

    public Long getMessagesTotal() {
        return messagesTotal;
    }

    public void setMessagesTotal(Long messagesTotal) {
        this.messagesTotal = messagesTotal;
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
        return "ConversationsMessagesListResponse{" +
            "messages=" + messages +
            ", messagesTotal=" + messagesTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

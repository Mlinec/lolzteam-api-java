package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxGetMessagesResponse {

    @JsonProperty("messages")
    private java.util.List<ChatboxMessage> messages;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxGetMessagesResponse() {}

    public java.util.List<ChatboxMessage> getMessages() {
        return messages;
    }

    public void setMessages(java.util.List<ChatboxMessage> messages) {
        this.messages = messages;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ChatboxGetMessagesResponse{" +
            "messages=" + messages +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

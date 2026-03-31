package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsMessagesCreateResponse {

    @JsonProperty("message")
    private ConversationMessage message;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsMessagesCreateResponse() {}

    public ConversationMessage getMessage() {
        return message;
    }

    public void setMessage(ConversationMessage message) {
        this.message = message;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ConversationsMessagesCreateResponse{" +
            "message=" + message +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsMessagesEditResponse {

    @JsonProperty("message")
    private Conversation message;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsMessagesEditResponse() {}

    public Conversation getMessage() {
        return message;
    }

    public void setMessage(Conversation message) {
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
        return "ConversationsMessagesEditResponse{" +
            "message=" + message +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

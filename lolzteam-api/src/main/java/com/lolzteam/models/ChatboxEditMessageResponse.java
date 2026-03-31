package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxEditMessageResponse {

    @JsonProperty("message")
    private ChatboxMessage message;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxEditMessageResponse() {}

    public ChatboxMessage getMessage() {
        return message;
    }

    public void setMessage(ChatboxMessage message) {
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
        return "ChatboxEditMessageResponse{" +
            "message=" + message +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

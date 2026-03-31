package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsCreateResponse {

    @JsonProperty("conversation")
    private Conversation conversation;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsCreateResponse() {}

    public Conversation getConversation() {
        return conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ConversationsCreateResponse{" +
            "conversation=" + conversation +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsSearchResponse {

    @JsonProperty("conversations")
    private java.util.List<Conversation> conversations;

    @JsonProperty("recipients")
    private Boolean recipients;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsSearchResponse() {}

    public java.util.List<Conversation> getConversations() {
        return conversations;
    }

    public void setConversations(java.util.List<Conversation> conversations) {
        this.conversations = conversations;
    }

    public Boolean getRecipients() {
        return recipients;
    }

    public void setRecipients(Boolean recipients) {
        this.recipients = recipients;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ConversationsSearchResponse{" +
            "conversations=" + conversations +
            ", recipients=" + recipients +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

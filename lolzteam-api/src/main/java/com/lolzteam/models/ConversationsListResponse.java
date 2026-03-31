package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsListResponse {

    @JsonProperty("conversations")
    private java.util.List<Conversation> conversations;

    @JsonProperty("can_start")
    private Boolean canStart;

    @JsonProperty("folders")
    private java.util.List<JsonNode> folders;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ConversationsListResponse() {}

    public java.util.List<Conversation> getConversations() {
        return conversations;
    }

    public void setConversations(java.util.List<Conversation> conversations) {
        this.conversations = conversations;
    }

    public Boolean getCanStart() {
        return canStart;
    }

    public void setCanStart(Boolean canStart) {
        this.canStart = canStart;
    }

    public java.util.List<JsonNode> getFolders() {
        return folders;
    }

    public void setFolders(java.util.List<JsonNode> folders) {
        this.folders = folders;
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
        return "ConversationsListResponse{" +
            "conversations=" + conversations +
            ", canStart=" + canStart +
            ", folders=" + folders +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

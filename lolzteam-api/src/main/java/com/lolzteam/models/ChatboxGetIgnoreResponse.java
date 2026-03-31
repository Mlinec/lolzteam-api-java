package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxGetIgnoreResponse {

    @JsonProperty("ignored")
    private java.util.List<JsonNode> ignored;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxGetIgnoreResponse() {}

    public java.util.List<JsonNode> getIgnored() {
        return ignored;
    }

    public void setIgnored(java.util.List<JsonNode> ignored) {
        this.ignored = ignored;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ChatboxGetIgnoreResponse{" +
            "ignored=" + ignored +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

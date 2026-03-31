package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForumsGroupedResponse {

    @JsonProperty("data")
    private JsonNode data;

    @JsonProperty("tabs")
    private java.util.List<JsonNode> tabs;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ForumsGroupedResponse() {}

    public JsonNode getData() {
        return data;
    }

    public void setData(JsonNode data) {
        this.data = data;
    }

    public java.util.List<JsonNode> getTabs() {
        return tabs;
    }

    public void setTabs(java.util.List<JsonNode> tabs) {
        this.tabs = tabs;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ForumsGroupedResponse{" +
            "data=" + data +
            ", tabs=" + tabs +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

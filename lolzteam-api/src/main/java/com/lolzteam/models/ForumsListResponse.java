package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForumsListResponse {

    @JsonProperty("forums")
    private java.util.List<Forum> forums;

    @JsonProperty("forums_total")
    private Long forumsTotal;

    @JsonProperty("tabs")
    private java.util.List<JsonNode> tabs;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ForumsListResponse() {}

    public java.util.List<Forum> getForums() {
        return forums;
    }

    public void setForums(java.util.List<Forum> forums) {
        this.forums = forums;
    }

    public Long getForumsTotal() {
        return forumsTotal;
    }

    public void setForumsTotal(Long forumsTotal) {
        this.forumsTotal = forumsTotal;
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
        return "ForumsListResponse{" +
            "forums=" + forums +
            ", forumsTotal=" + forumsTotal +
            ", tabs=" + tabs +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

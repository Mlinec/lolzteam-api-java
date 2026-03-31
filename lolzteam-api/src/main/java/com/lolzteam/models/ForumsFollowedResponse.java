package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForumsFollowedResponse {

    @JsonProperty("forums")
    private java.util.List<Forum> forums;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ForumsFollowedResponse() {}

    public java.util.List<Forum> getForums() {
        return forums;
    }

    public void setForums(java.util.List<Forum> forums) {
        this.forums = forums;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ForumsFollowedResponse{" +
            "forums=" + forums +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

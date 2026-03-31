package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersTrophiesResponse {

    @JsonProperty("trophies")
    private java.util.List<JsonNode> trophies;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public UsersTrophiesResponse() {}

    public java.util.List<JsonNode> getTrophies() {
        return trophies;
    }

    public void setTrophies(java.util.List<JsonNode> trophies) {
        this.trophies = trophies;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "UsersTrophiesResponse{" +
            "trophies=" + trophies +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

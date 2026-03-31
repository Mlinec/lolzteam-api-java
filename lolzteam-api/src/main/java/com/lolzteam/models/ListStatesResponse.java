package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListStatesResponse {

    @JsonProperty("userItemStates")
    private JsonNode userItemStates;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ListStatesResponse() {}

    public JsonNode getUserItemStates() {
        return userItemStates;
    }

    public void setUserItemStates(JsonNode userItemStates) {
        this.userItemStates = userItemStates;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ListStatesResponse{" +
            "userItemStates=" + userItemStates +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

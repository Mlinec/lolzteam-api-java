package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingCreateClaimResponse {

    @JsonProperty("thread")
    private JsonNode thread;

    @JsonProperty("system_info")
    private JsonNode systemInfo;

    public ManagingCreateClaimResponse() {}

    public JsonNode getThread() {
        return thread;
    }

    public void setThread(JsonNode thread) {
        this.thread = thread;
    }

    public JsonNode getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(JsonNode systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingCreateClaimResponse{" +
            "thread=" + thread +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

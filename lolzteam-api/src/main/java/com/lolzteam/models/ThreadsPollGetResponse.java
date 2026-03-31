package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThreadsPollGetResponse {

    @JsonProperty("poll")
    private JsonNode poll;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ThreadsPollGetResponse() {}

    public JsonNode getPoll() {
        return poll;
    }

    public void setPoll(JsonNode poll) {
        this.poll = poll;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ThreadsPollGetResponse{" +
            "poll=" + poll +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

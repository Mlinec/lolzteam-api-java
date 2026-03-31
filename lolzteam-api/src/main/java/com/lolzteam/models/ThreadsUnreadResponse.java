package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThreadsUnreadResponse {

    @JsonProperty("threads")
    private java.util.List<Thread> threads;

    @JsonProperty("data")
    private java.util.List<JsonNode> data;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ThreadsUnreadResponse() {}

    public java.util.List<Thread> getThreads() {
        return threads;
    }

    public void setThreads(java.util.List<Thread> threads) {
        this.threads = threads;
    }

    public java.util.List<JsonNode> getData() {
        return data;
    }

    public void setData(java.util.List<JsonNode> data) {
        this.data = data;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ThreadsUnreadResponse{" +
            "threads=" + threads +
            ", data=" + data +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThreadsFollowedResponse {

    @JsonProperty("threads")
    private java.util.List<JsonNode> threads;

    @JsonProperty("threads_total")
    private Long threadsTotal;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ThreadsFollowedResponse() {}

    public java.util.List<JsonNode> getThreads() {
        return threads;
    }

    public void setThreads(java.util.List<JsonNode> threads) {
        this.threads = threads;
    }

    public Long getThreadsTotal() {
        return threadsTotal;
    }

    public void setThreadsTotal(Long threadsTotal) {
        this.threadsTotal = threadsTotal;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ThreadsFollowedResponse{" +
            "threads=" + threads +
            ", threadsTotal=" + threadsTotal +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

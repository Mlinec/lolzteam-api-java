package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThreadsListResponse {

    @JsonProperty("threads")
    private java.util.List<Thread> threads;

    @JsonProperty("forum")
    private Forum forum;

    @JsonProperty("threads_total")
    private Long threadsTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ThreadsListResponse() {}

    public java.util.List<Thread> getThreads() {
        return threads;
    }

    public void setThreads(java.util.List<Thread> threads) {
        this.threads = threads;
    }

    public Forum getForum() {
        return forum;
    }

    public void setForum(Forum forum) {
        this.forum = forum;
    }

    public Long getThreadsTotal() {
        return threadsTotal;
    }

    public void setThreadsTotal(Long threadsTotal) {
        this.threadsTotal = threadsTotal;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ThreadsListResponse{" +
            "threads=" + threads +
            ", forum=" + forum +
            ", threadsTotal=" + threadsTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

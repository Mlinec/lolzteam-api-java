package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class BatchResponse {

    @JsonProperty("jobs")
    private JsonNode jobs;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public BatchResponse() {}

    public JsonNode getJobs() {
        return jobs;
    }

    public void setJobs(JsonNode jobs) {
        this.jobs = jobs;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "BatchResponse{" +
            "jobs=" + jobs +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

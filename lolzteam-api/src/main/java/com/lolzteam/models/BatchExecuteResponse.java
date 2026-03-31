package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class BatchExecuteResponse {

    @JsonProperty("jobs")
    private JsonNode jobs;

    public BatchExecuteResponse() {}

    public JsonNode getJobs() {
        return jobs;
    }

    public void setJobs(JsonNode jobs) {
        this.jobs = jobs;
    }

    @Override
    public String toString() {
        return "BatchExecuteResponse{" +
            "jobs=" + jobs +
            "}";
    }
}

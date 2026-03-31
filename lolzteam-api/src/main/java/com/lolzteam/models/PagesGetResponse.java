package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PagesGetResponse {

    @JsonProperty("page")
    private JsonNode page;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PagesGetResponse() {}

    public JsonNode getPage() {
        return page;
    }

    public void setPage(JsonNode page) {
        this.page = page;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PagesGetResponse{" +
            "page=" + page +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

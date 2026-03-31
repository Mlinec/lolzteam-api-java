package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TagsFindResponse {

    @JsonProperty("tags")
    private java.util.List<String> tags;

    @JsonProperty("ids")
    private java.util.List<Long> ids;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public TagsFindResponse() {}

    public java.util.List<String> getTags() {
        return tags;
    }

    public void setTags(java.util.List<String> tags) {
        this.tags = tags;
    }

    public java.util.List<Long> getIds() {
        return ids;
    }

    public void setIds(java.util.List<Long> ids) {
        this.ids = ids;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "TagsFindResponse{" +
            "tags=" + tags +
            ", ids=" + ids +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

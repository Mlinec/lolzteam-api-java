package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForumsGetFeedOptionsResponse {

    @JsonProperty("forums")
    private java.util.List<Forum> forums;

    @JsonProperty("excluded_forums_ids")
    private java.util.List<Long> excludedForumsIds;

    @JsonProperty("default_excluded_forums_ids")
    private java.util.List<Long> defaultExcludedForumsIds;

    @JsonProperty("keywords")
    private String keywords;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ForumsGetFeedOptionsResponse() {}

    public java.util.List<Forum> getForums() {
        return forums;
    }

    public void setForums(java.util.List<Forum> forums) {
        this.forums = forums;
    }

    public java.util.List<Long> getExcludedForumsIds() {
        return excludedForumsIds;
    }

    public void setExcludedForumsIds(java.util.List<Long> excludedForumsIds) {
        this.excludedForumsIds = excludedForumsIds;
    }

    public java.util.List<Long> getDefaultExcludedForumsIds() {
        return defaultExcludedForumsIds;
    }

    public void setDefaultExcludedForumsIds(java.util.List<Long> defaultExcludedForumsIds) {
        this.defaultExcludedForumsIds = defaultExcludedForumsIds;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ForumsGetFeedOptionsResponse{" +
            "forums=" + forums +
            ", excludedForumsIds=" + excludedForumsIds +
            ", defaultExcludedForumsIds=" + defaultExcludedForumsIds +
            ", keywords=" + keywords +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

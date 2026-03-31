package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TagsListResponse {

    @JsonProperty("tags")
    private JsonNode tags;

    @JsonProperty("tags_total")
    private Long tagsTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public TagsListResponse() {}

    public JsonNode getTags() {
        return tags;
    }

    public void setTags(JsonNode tags) {
        this.tags = tags;
    }

    public Long getTagsTotal() {
        return tagsTotal;
    }

    public void setTagsTotal(Long tagsTotal) {
        this.tagsTotal = tagsTotal;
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
        return "TagsListResponse{" +
            "tags=" + tags +
            ", tagsTotal=" + tagsTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

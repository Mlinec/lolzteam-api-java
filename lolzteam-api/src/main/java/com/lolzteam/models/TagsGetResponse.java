package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TagsGetResponse {

    @JsonProperty("tag")
    private JsonNode tag;

    @JsonProperty("tagged")
    private java.util.List<JsonNode> tagged;

    @JsonProperty("tagged_total")
    private Long taggedTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public TagsGetResponse() {}

    public JsonNode getTag() {
        return tag;
    }

    public void setTag(JsonNode tag) {
        this.tag = tag;
    }

    public java.util.List<JsonNode> getTagged() {
        return tagged;
    }

    public void setTagged(java.util.List<JsonNode> tagged) {
        this.tagged = tagged;
    }

    public Long getTaggedTotal() {
        return taggedTotal;
    }

    public void setTaggedTotal(Long taggedTotal) {
        this.taggedTotal = taggedTotal;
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
        return "TagsGetResponse{" +
            "tag=" + tag +
            ", tagged=" + tagged +
            ", taggedTotal=" + taggedTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

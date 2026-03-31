package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SearchProfilePostsResponse {

    @JsonProperty("data")
    private java.util.List<JsonNode> data;

    @JsonProperty("data_total")
    private Long dataTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public SearchProfilePostsResponse() {}

    public java.util.List<JsonNode> getData() {
        return data;
    }

    public void setData(java.util.List<JsonNode> data) {
        this.data = data;
    }

    public Long getDataTotal() {
        return dataTotal;
    }

    public void setDataTotal(Long dataTotal) {
        this.dataTotal = dataTotal;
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
        return "SearchProfilePostsResponse{" +
            "data=" + data +
            ", dataTotal=" + dataTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

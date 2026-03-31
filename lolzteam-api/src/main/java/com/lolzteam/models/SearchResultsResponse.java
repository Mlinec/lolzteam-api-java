package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SearchResultsResponse {

    @JsonProperty("data")
    private java.util.List<JsonNode> data;

    @JsonProperty("data_total")
    private Long dataTotal;

    @JsonProperty("search_tags")
    private JsonNode searchTags;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public SearchResultsResponse() {}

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

    public JsonNode getSearchTags() {
        return searchTags;
    }

    public void setSearchTags(JsonNode searchTags) {
        this.searchTags = searchTags;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "SearchResultsResponse{" +
            "data=" + data +
            ", dataTotal=" + dataTotal +
            ", searchTags=" + searchTags +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

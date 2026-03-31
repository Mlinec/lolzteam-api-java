package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingBulkGetResponse {

    @JsonProperty("items")
    private java.util.List<JsonNode> items;

    @JsonProperty("left_item_id")
    private java.util.List<Long> leftItemId;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingBulkGetResponse() {}

    public java.util.List<JsonNode> getItems() {
        return items;
    }

    public void setItems(java.util.List<JsonNode> items) {
        this.items = items;
    }

    public java.util.List<Long> getLeftItemId() {
        return leftItemId;
    }

    public void setLeftItemId(java.util.List<Long> leftItemId) {
        this.leftItemId = leftItemId;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingBulkGetResponse{" +
            "items=" + items +
            ", leftItemId=" + leftItemId +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

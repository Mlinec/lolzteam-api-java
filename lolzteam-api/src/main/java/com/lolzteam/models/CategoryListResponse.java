package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryListResponse {

    @JsonProperty("category")
    private JsonNode category;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CategoryListResponse() {}

    public JsonNode getCategory() {
        return category;
    }

    public void setCategory(JsonNode category) {
        this.category = category;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CategoryListResponse{" +
            "category=" + category +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

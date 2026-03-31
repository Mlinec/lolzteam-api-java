package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryParamsResponse {

    @JsonProperty("category")
    private JsonNode category;

    @JsonProperty("params")
    private java.util.List<JsonNode> params;

    @JsonProperty("base_params")
    private JsonNode baseParams;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CategoryParamsResponse() {}

    public JsonNode getCategory() {
        return category;
    }

    public void setCategory(JsonNode category) {
        this.category = category;
    }

    public java.util.List<JsonNode> getParams() {
        return params;
    }

    public void setParams(java.util.List<JsonNode> params) {
        this.params = params;
    }

    public JsonNode getBaseParams() {
        return baseParams;
    }

    public void setBaseParams(JsonNode baseParams) {
        this.baseParams = baseParams;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CategoryParamsResponse{" +
            "category=" + category +
            ", params=" + params +
            ", baseParams=" + baseParams +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

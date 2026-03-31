package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersFieldsResponse {

    @JsonProperty("fields")
    private java.util.List<JsonNode> fields;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public UsersFieldsResponse() {}

    public java.util.List<JsonNode> getFields() {
        return fields;
    }

    public void setFields(java.util.List<JsonNode> fields) {
        this.fields = fields;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "UsersFieldsResponse{" +
            "fields=" + fields +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

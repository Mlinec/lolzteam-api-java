package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingSteamInventoryValueResponse {

    @JsonProperty("query")
    private String query;

    @JsonProperty("data")
    private JsonNode data;

    @JsonProperty("appId")
    private Long appId;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingSteamInventoryValueResponse() {}

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public JsonNode getData() {
        return data;
    }

    public void setData(JsonNode data) {
        this.data = data;
    }

    public Long getAppId() {
        return appId;
    }

    public void setAppId(Long appId) {
        this.appId = appId;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingSteamInventoryValueResponse{" +
            "query=" + query +
            ", data=" + data +
            ", appId=" + appId +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

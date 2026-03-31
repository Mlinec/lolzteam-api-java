package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchasingConfirmResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("item")
    private JsonNode item;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PurchasingConfirmResponse() {}

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public JsonNode getItem() {
        return item;
    }

    public void setItem(JsonNode item) {
        this.item = item;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PurchasingConfirmResponse{" +
            "status=" + status +
            ", item=" + item +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

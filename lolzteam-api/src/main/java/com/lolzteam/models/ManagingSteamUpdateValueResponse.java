package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingSteamUpdateValueResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("item")
    private Item item;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingSteamUpdateValueResponse() {}

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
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
        return "ManagingSteamUpdateValueResponse{" +
            "status=" + status +
            ", item=" + item +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

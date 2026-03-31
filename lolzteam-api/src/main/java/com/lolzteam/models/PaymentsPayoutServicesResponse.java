package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsPayoutServicesResponse {

    @JsonProperty("systems")
    private java.util.List<JsonNode> systems;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsPayoutServicesResponse() {}

    public java.util.List<JsonNode> getSystems() {
        return systems;
    }

    public void setSystems(java.util.List<JsonNode> systems) {
        this.systems = systems;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsPayoutServicesResponse{" +
            "systems=" + systems +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

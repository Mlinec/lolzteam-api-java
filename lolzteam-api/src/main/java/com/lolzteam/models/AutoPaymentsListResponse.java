package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AutoPaymentsListResponse {

    @JsonProperty("payments")
    private JsonNode payments;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public AutoPaymentsListResponse() {}

    public JsonNode getPayments() {
        return payments;
    }

    public void setPayments(JsonNode payments) {
        this.payments = payments;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "AutoPaymentsListResponse{" +
            "payments=" + payments +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

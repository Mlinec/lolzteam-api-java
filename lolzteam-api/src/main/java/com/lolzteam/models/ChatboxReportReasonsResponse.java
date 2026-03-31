package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxReportReasonsResponse {

    @JsonProperty("reasons")
    private java.util.List<String> reasons;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxReportReasonsResponse() {}

    public java.util.List<String> getReasons() {
        return reasons;
    }

    public void setReasons(java.util.List<String> reasons) {
        this.reasons = reasons;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ChatboxReportReasonsResponse{" +
            "reasons=" + reasons +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfileClaimsResponse {

    @JsonProperty("claims")
    private java.util.List<JsonNode> claims;

    @JsonProperty("stats")
    private JsonNode stats;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfileClaimsResponse() {}

    public java.util.List<JsonNode> getClaims() {
        return claims;
    }

    public void setClaims(java.util.List<JsonNode> claims) {
        this.claims = claims;
    }

    public JsonNode getStats() {
        return stats;
    }

    public void setStats(JsonNode stats) {
        this.stats = stats;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProfileClaimsResponse{" +
            "claims=" + claims +
            ", stats=" + stats +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProxyGetResponse {

    @JsonProperty("proxies")
    private java.util.List<JsonNode> proxies;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProxyGetResponse() {}

    public java.util.List<JsonNode> getProxies() {
        return proxies;
    }

    public void setProxies(java.util.List<JsonNode> proxies) {
        this.proxies = proxies;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProxyGetResponse{" +
            "proxies=" + proxies +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

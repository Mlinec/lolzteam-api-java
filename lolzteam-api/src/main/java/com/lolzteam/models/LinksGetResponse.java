package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class LinksGetResponse {

    @JsonProperty("link-forum")
    private Link linkForum;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public LinksGetResponse() {}

    public Link getLinkForum() {
        return linkForum;
    }

    public void setLinkForum(Link linkForum) {
        this.linkForum = linkForum;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "LinksGetResponse{" +
            "linkForum=" + linkForum +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

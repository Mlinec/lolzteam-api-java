package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class LinksListResponse {

    @JsonProperty("link-forums")
    private java.util.List<Link> linkForums;

    @JsonProperty("link-forums_total")
    private Long linkForumsTotal;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public LinksListResponse() {}

    public java.util.List<Link> getLinkForums() {
        return linkForums;
    }

    public void setLinkForums(java.util.List<Link> linkForums) {
        this.linkForums = linkForums;
    }

    public Long getLinkForumsTotal() {
        return linkForumsTotal;
    }

    public void setLinkForumsTotal(Long linkForumsTotal) {
        this.linkForumsTotal = linkForumsTotal;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "LinksListResponse{" +
            "linkForums=" + linkForums +
            ", linkForumsTotal=" + linkForumsTotal +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

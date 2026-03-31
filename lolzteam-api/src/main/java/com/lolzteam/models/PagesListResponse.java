package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PagesListResponse {

    @JsonProperty("pages")
    private java.util.List<JsonNode> pages;

    @JsonProperty("pages_total")
    private Long pagesTotal;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PagesListResponse() {}

    public java.util.List<JsonNode> getPages() {
        return pages;
    }

    public void setPages(java.util.List<JsonNode> pages) {
        this.pages = pages;
    }

    public Long getPagesTotal() {
        return pagesTotal;
    }

    public void setPagesTotal(Long pagesTotal) {
        this.pagesTotal = pagesTotal;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PagesListResponse{" +
            "pages=" + pages +
            ", pagesTotal=" + pagesTotal +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

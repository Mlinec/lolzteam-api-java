package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThreadsNavigationResponse {

    @JsonProperty("elements")
    private java.util.List<Category> elements;

    @JsonProperty("elements_count")
    private Long elementsCount;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ThreadsNavigationResponse() {}

    public java.util.List<Category> getElements() {
        return elements;
    }

    public void setElements(java.util.List<Category> elements) {
        this.elements = elements;
    }

    public Long getElementsCount() {
        return elementsCount;
    }

    public void setElementsCount(Long elementsCount) {
        this.elementsCount = elementsCount;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ThreadsNavigationResponse{" +
            "elements=" + elements +
            ", elementsCount=" + elementsCount +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

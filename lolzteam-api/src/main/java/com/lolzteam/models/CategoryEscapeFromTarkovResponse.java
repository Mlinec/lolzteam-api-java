package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryEscapeFromTarkovResponse {

    @JsonProperty("items")
    private java.util.List<JsonNode> items;

    @JsonProperty("totalItems")
    private Long totalItems;

    @JsonProperty("totalItemsPrice")
    private JsonNode totalItemsPrice;

    @JsonProperty("hasNextPage")
    private Boolean hasNextPage;

    @JsonProperty("perPage")
    private Long perPage;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("wasCached")
    private Boolean wasCached;

    @JsonProperty("cacheTTL")
    private Long cacheTTL;

    @JsonProperty("lastModified")
    private Long lastModified;

    @JsonProperty("serverTime")
    private Long serverTime;

    @JsonProperty("searchUrl")
    private String searchUrl;

    @JsonProperty("stickyItems")
    private java.util.List<JsonNode> stickyItems;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CategoryEscapeFromTarkovResponse() {}

    public java.util.List<JsonNode> getItems() {
        return items;
    }

    public void setItems(java.util.List<JsonNode> items) {
        this.items = items;
    }

    public Long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Long totalItems) {
        this.totalItems = totalItems;
    }

    public JsonNode getTotalItemsPrice() {
        return totalItemsPrice;
    }

    public void setTotalItemsPrice(JsonNode totalItemsPrice) {
        this.totalItemsPrice = totalItemsPrice;
    }

    public Boolean getHasNextPage() {
        return hasNextPage;
    }

    public void setHasNextPage(Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
    }

    public Long getPerPage() {
        return perPage;
    }

    public void setPerPage(Long perPage) {
        this.perPage = perPage;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public Boolean getWasCached() {
        return wasCached;
    }

    public void setWasCached(Boolean wasCached) {
        this.wasCached = wasCached;
    }

    public Long getCacheTTL() {
        return cacheTTL;
    }

    public void setCacheTTL(Long cacheTTL) {
        this.cacheTTL = cacheTTL;
    }

    public Long getLastModified() {
        return lastModified;
    }

    public void setLastModified(Long lastModified) {
        this.lastModified = lastModified;
    }

    public Long getServerTime() {
        return serverTime;
    }

    public void setServerTime(Long serverTime) {
        this.serverTime = serverTime;
    }

    public String getSearchUrl() {
        return searchUrl;
    }

    public void setSearchUrl(String searchUrl) {
        this.searchUrl = searchUrl;
    }

    public java.util.List<JsonNode> getStickyItems() {
        return stickyItems;
    }

    public void setStickyItems(java.util.List<JsonNode> stickyItems) {
        this.stickyItems = stickyItems;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CategoryEscapeFromTarkovResponse{" +
            "items=" + items +
            ", totalItems=" + totalItems +
            ", totalItemsPrice=" + totalItemsPrice +
            ", hasNextPage=" + hasNextPage +
            ", perPage=" + perPage +
            ", page=" + page +
            ", wasCached=" + wasCached +
            ", cacheTTL=" + cacheTTL +
            ", lastModified=" + lastModified +
            ", serverTime=" + serverTime +
            ", searchUrl=" + searchUrl +
            ", stickyItems=" + stickyItems +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemList {

    @JsonProperty("items")
    private java.util.List<ItemFromList> items;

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

    @JsonProperty("searchUrl")
    private String searchUrl;

    @JsonProperty("stickyItems")
    private java.util.List<ItemFromList> stickyItems;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ItemList() {}

    public java.util.List<ItemFromList> getItems() {
        return items;
    }

    public void setItems(java.util.List<ItemFromList> items) {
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

    public String getSearchUrl() {
        return searchUrl;
    }

    public void setSearchUrl(String searchUrl) {
        this.searchUrl = searchUrl;
    }

    public java.util.List<ItemFromList> getStickyItems() {
        return stickyItems;
    }

    public void setStickyItems(java.util.List<ItemFromList> stickyItems) {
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
        return "ItemList{" +
            "items=" + items +
            ", totalItems=" + totalItems +
            ", totalItemsPrice=" + totalItemsPrice +
            ", hasNextPage=" + hasNextPage +
            ", perPage=" + perPage +
            ", page=" + page +
            ", searchUrl=" + searchUrl +
            ", stickyItems=" + stickyItems +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

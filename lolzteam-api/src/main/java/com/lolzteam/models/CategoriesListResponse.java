package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoriesListResponse {

    @JsonProperty("categories")
    private java.util.List<Category> categories;

    @JsonProperty("categories_total")
    private Long categoriesTotal;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CategoriesListResponse() {}

    public java.util.List<Category> getCategories() {
        return categories;
    }

    public void setCategories(java.util.List<Category> categories) {
        this.categories = categories;
    }

    public Long getCategoriesTotal() {
        return categoriesTotal;
    }

    public void setCategoriesTotal(Long categoriesTotal) {
        this.categoriesTotal = categoriesTotal;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CategoriesListResponse{" +
            "categories=" + categories +
            ", categoriesTotal=" + categoriesTotal +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

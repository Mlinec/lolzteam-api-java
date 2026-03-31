package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomDiscountsEditResponse {

    @JsonProperty("discounts")
    private java.util.List<Discount> discounts;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CustomDiscountsEditResponse() {}

    public java.util.List<Discount> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(java.util.List<Discount> discounts) {
        this.discounts = discounts;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CustomDiscountsEditResponse{" +
            "discounts=" + discounts +
            ", total=" + total +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomDiscountsCreateResponse {

    @JsonProperty("discount")
    private Discount discount;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CustomDiscountsCreateResponse() {}

    public Discount getDiscount() {
        return discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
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
        return "CustomDiscountsCreateResponse{" +
            "discount=" + discount +
            ", total=" + total +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

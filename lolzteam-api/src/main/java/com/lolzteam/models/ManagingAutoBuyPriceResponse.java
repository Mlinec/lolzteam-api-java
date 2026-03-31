package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingAutoBuyPriceResponse {

    @JsonProperty("price")
    private Long price;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingAutoBuyPriceResponse() {}

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingAutoBuyPriceResponse{" +
            "price=" + price +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

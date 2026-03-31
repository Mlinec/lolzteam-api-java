package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsCurrencyResponse {

    @JsonProperty("currencyList")
    private JsonNode currencyList;

    @JsonProperty("lastUpdate")
    private Long lastUpdate;

    @JsonProperty("visitorCurrency")
    private String visitorCurrency;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsCurrencyResponse() {}

    public JsonNode getCurrencyList() {
        return currencyList;
    }

    public void setCurrencyList(JsonNode currencyList) {
        this.currencyList = currencyList;
    }

    public Long getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Long lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public String getVisitorCurrency() {
        return visitorCurrency;
    }

    public void setVisitorCurrency(String visitorCurrency) {
        this.visitorCurrency = visitorCurrency;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsCurrencyResponse{" +
            "currencyList=" + currencyList +
            ", lastUpdate=" + lastUpdate +
            ", visitorCurrency=" + visitorCurrency +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

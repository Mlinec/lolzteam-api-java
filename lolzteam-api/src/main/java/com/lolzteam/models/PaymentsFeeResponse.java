package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsFeeResponse {

    @JsonProperty("commission_percentage")
    private Long commissionPercentage;

    @JsonProperty("spentCurrentMonth")
    private Long spentCurrentMonth;

    @JsonProperty("calculator")
    private JsonNode calculator;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsFeeResponse() {}

    public Long getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(Long commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public Long getSpentCurrentMonth() {
        return spentCurrentMonth;
    }

    public void setSpentCurrentMonth(Long spentCurrentMonth) {
        this.spentCurrentMonth = spentCurrentMonth;
    }

    public JsonNode getCalculator() {
        return calculator;
    }

    public void setCalculator(JsonNode calculator) {
        this.calculator = calculator;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsFeeResponse{" +
            "commissionPercentage=" + commissionPercentage +
            ", spentCurrentMonth=" + spentCurrentMonth +
            ", calculator=" + calculator +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Balance {

    @JsonProperty("balance")
    private String balance;

    @JsonProperty("balance_id")
    private Long balanceId;

    @JsonProperty("custom_title")
    private JsonNode customTitle;

    @JsonProperty("fullTitle")
    private String fullTitle;

    @JsonProperty("merchant_id")
    private Long merchantId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("type")
    private String type;

    @JsonProperty("user_id")
    private Long userId;

    public Balance() {}

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public Long getBalanceId() {
        return balanceId;
    }

    public void setBalanceId(Long balanceId) {
        this.balanceId = balanceId;
    }

    public JsonNode getCustomTitle() {
        return customTitle;
    }

    public void setCustomTitle(JsonNode customTitle) {
        this.customTitle = customTitle;
    }

    public String getFullTitle() {
        return fullTitle;
    }

    public void setFullTitle(String fullTitle) {
        this.fullTitle = fullTitle;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Balance{" +
            "balance=" + balance +
            ", balanceId=" + balanceId +
            ", customTitle=" + customTitle +
            ", fullTitle=" + fullTitle +
            ", merchantId=" + merchantId +
            ", title=" + title +
            ", type=" + type +
            ", userId=" + userId +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Invoice {

    @JsonProperty("additional_data")
    private String additionalData;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("comment")
    private String comment;

    @JsonProperty("expires_at")
    private Long expiresAt;

    @JsonProperty("invoice_date")
    private Long invoiceDate;

    @JsonProperty("invoice_id")
    private Long invoiceId;

    @JsonProperty("is_test")
    private Boolean isTest;

    @JsonProperty("merchant_id")
    private Long merchantId;

    @JsonProperty("paid_date")
    private Long paidDate;

    @JsonProperty("payer_user_id")
    private Long payerUserId;

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("resend_attempts")
    private Long resendAttempts;

    @JsonProperty("status")
    private String status;

    @JsonProperty("url")
    private String url;

    @JsonProperty("url_callback")
    private String urlCallback;

    @JsonProperty("url_success")
    private String urlSuccess;

    @JsonProperty("user_id")
    private Long userId;

    public Invoice() {}

    public String getAdditionalData() {
        return additionalData;
    }

    public void setAdditionalData(String additionalData) {
        this.additionalData = additionalData;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Long getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Long getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Long invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Boolean getIsTest() {
        return isTest;
    }

    public void setIsTest(Boolean isTest) {
        this.isTest = isTest;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Long getPaidDate() {
        return paidDate;
    }

    public void setPaidDate(Long paidDate) {
        this.paidDate = paidDate;
    }

    public Long getPayerUserId() {
        return payerUserId;
    }

    public void setPayerUserId(Long payerUserId) {
        this.payerUserId = payerUserId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public Long getResendAttempts() {
        return resendAttempts;
    }

    public void setResendAttempts(Long resendAttempts) {
        this.resendAttempts = resendAttempts;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUrlCallback() {
        return urlCallback;
    }

    public void setUrlCallback(String urlCallback) {
        this.urlCallback = urlCallback;
    }

    public String getUrlSuccess() {
        return urlSuccess;
    }

    public void setUrlSuccess(String urlSuccess) {
        this.urlSuccess = urlSuccess;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Invoice{" +
            "additionalData=" + additionalData +
            ", amount=" + amount +
            ", comment=" + comment +
            ", expiresAt=" + expiresAt +
            ", invoiceDate=" + invoiceDate +
            ", invoiceId=" + invoiceId +
            ", isTest=" + isTest +
            ", merchantId=" + merchantId +
            ", paidDate=" + paidDate +
            ", payerUserId=" + payerUserId +
            ", paymentId=" + paymentId +
            ", resendAttempts=" + resendAttempts +
            ", status=" + status +
            ", url=" + url +
            ", urlCallback=" + urlCallback +
            ", urlSuccess=" + urlSuccess +
            ", userId=" + userId +
            "}";
    }
}

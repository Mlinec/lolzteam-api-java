package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AutoPaymentsCreateResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("message")
    private String message;

    @JsonProperty("auto_payment_id")
    private Long autoPaymentId;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public AutoPaymentsCreateResponse() {}

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getAutoPaymentId() {
        return autoPaymentId;
    }

    public void setAutoPaymentId(Long autoPaymentId) {
        this.autoPaymentId = autoPaymentId;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "AutoPaymentsCreateResponse{" +
            "status=" + status +
            ", message=" + message +
            ", autoPaymentId=" + autoPaymentId +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

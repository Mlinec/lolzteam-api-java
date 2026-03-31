package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsInvoiceCreateResponse {

    @JsonProperty("invoice")
    private Invoice invoice;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsInvoiceCreateResponse() {}

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsInvoiceCreateResponse{" +
            "invoice=" + invoice +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

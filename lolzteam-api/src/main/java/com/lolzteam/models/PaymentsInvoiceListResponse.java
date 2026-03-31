package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsInvoiceListResponse {

    @JsonProperty("invoices")
    private java.util.List<Invoice> invoices;

    @JsonProperty("count")
    private Long count;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("perPage")
    private Long perPage;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsInvoiceListResponse() {}

    public java.util.List<Invoice> getInvoices() {
        return invoices;
    }

    public void setInvoices(java.util.List<Invoice> invoices) {
        this.invoices = invoices;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public Long getPerPage() {
        return perPage;
    }

    public void setPerPage(Long perPage) {
        this.perPage = perPage;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsInvoiceListResponse{" +
            "invoices=" + invoices +
            ", count=" + count +
            ", page=" + page +
            ", perPage=" + perPage +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

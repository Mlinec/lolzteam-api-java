package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentsHistoryResponse {

    @JsonProperty("payments")
    private JsonNode payments;

    @JsonProperty("perPage")
    private String perPage;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("pageNavLink")
    private String pageNavLink;

    @JsonProperty("pageNavParams")
    private JsonNode pageNavParams;

    @JsonProperty("periodLabel")
    private String periodLabel;

    @JsonProperty("periodLabelPhrase")
    private String periodLabelPhrase;

    @JsonProperty("filterDatesDefault")
    private Boolean filterDatesDefault;

    @JsonProperty("input")
    private JsonNode input;

    @JsonProperty("paymentStats")
    private JsonNode paymentStats;

    @JsonProperty("hasNextPage")
    private Boolean hasNextPage;

    @JsonProperty("lastOperationId")
    private Long lastOperationId;

    @JsonProperty("nextPageHref")
    private String nextPageHref;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PaymentsHistoryResponse() {}

    public JsonNode getPayments() {
        return payments;
    }

    public void setPayments(JsonNode payments) {
        this.payments = payments;
    }

    public String getPerPage() {
        return perPage;
    }

    public void setPerPage(String perPage) {
        this.perPage = perPage;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public String getPageNavLink() {
        return pageNavLink;
    }

    public void setPageNavLink(String pageNavLink) {
        this.pageNavLink = pageNavLink;
    }

    public JsonNode getPageNavParams() {
        return pageNavParams;
    }

    public void setPageNavParams(JsonNode pageNavParams) {
        this.pageNavParams = pageNavParams;
    }

    public String getPeriodLabel() {
        return periodLabel;
    }

    public void setPeriodLabel(String periodLabel) {
        this.periodLabel = periodLabel;
    }

    public String getPeriodLabelPhrase() {
        return periodLabelPhrase;
    }

    public void setPeriodLabelPhrase(String periodLabelPhrase) {
        this.periodLabelPhrase = periodLabelPhrase;
    }

    public Boolean getFilterDatesDefault() {
        return filterDatesDefault;
    }

    public void setFilterDatesDefault(Boolean filterDatesDefault) {
        this.filterDatesDefault = filterDatesDefault;
    }

    public JsonNode getInput() {
        return input;
    }

    public void setInput(JsonNode input) {
        this.input = input;
    }

    public JsonNode getPaymentStats() {
        return paymentStats;
    }

    public void setPaymentStats(JsonNode paymentStats) {
        this.paymentStats = paymentStats;
    }

    public Boolean getHasNextPage() {
        return hasNextPage;
    }

    public void setHasNextPage(Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
    }

    public Long getLastOperationId() {
        return lastOperationId;
    }

    public void setLastOperationId(Long lastOperationId) {
        this.lastOperationId = lastOperationId;
    }

    public String getNextPageHref() {
        return nextPageHref;
    }

    public void setNextPageHref(String nextPageHref) {
        this.nextPageHref = nextPageHref;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PaymentsHistoryResponse{" +
            "payments=" + payments +
            ", perPage=" + perPage +
            ", page=" + page +
            ", pageNavLink=" + pageNavLink +
            ", pageNavParams=" + pageNavParams +
            ", periodLabel=" + periodLabel +
            ", periodLabelPhrase=" + periodLabelPhrase +
            ", filterDatesDefault=" + filterDatesDefault +
            ", input=" + input +
            ", paymentStats=" + paymentStats +
            ", hasNextPage=" + hasNextPage +
            ", lastOperationId=" + lastOperationId +
            ", nextPageHref=" + nextPageHref +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

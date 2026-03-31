package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FormsListResponse {

    @JsonProperty("forms")
    private java.util.List<JsonNode> forms;

    @JsonProperty("formsPerPage")
    private Long formsPerPage;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("totalForms")
    private Long totalForms;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public FormsListResponse() {}

    public java.util.List<JsonNode> getForms() {
        return forms;
    }

    public void setForms(java.util.List<JsonNode> forms) {
        this.forms = forms;
    }

    public Long getFormsPerPage() {
        return formsPerPage;
    }

    public void setFormsPerPage(Long formsPerPage) {
        this.formsPerPage = formsPerPage;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public Long getTotalForms() {
        return totalForms;
    }

    public void setTotalForms(Long totalForms) {
        this.totalForms = totalForms;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "FormsListResponse{" +
            "forms=" + forms +
            ", formsPerPage=" + formsPerPage +
            ", page=" + page +
            ", totalForms=" + totalForms +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingGetLetters2Response {

    @JsonProperty("email")
    private String email;

    @JsonProperty("letters")
    private java.util.List<JsonNode> letters;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingGetLetters2Response() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public java.util.List<JsonNode> getLetters() {
        return letters;
    }

    public void setLetters(java.util.List<JsonNode> letters) {
        this.letters = letters;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingGetLetters2Response{" +
            "email=" + email +
            ", letters=" + letters +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

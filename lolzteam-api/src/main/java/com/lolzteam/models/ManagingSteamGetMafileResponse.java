package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingSteamGetMafileResponse {

    @JsonProperty("maFile")
    private JsonNode maFile;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingSteamGetMafileResponse() {}

    public JsonNode getMaFile() {
        return maFile;
    }

    public void setMaFile(JsonNode maFile) {
        this.maFile = maFile;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingSteamGetMafileResponse{" +
            "maFile=" + maFile +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

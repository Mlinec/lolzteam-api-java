package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryGamesResponse {

    @JsonProperty("games")
    private java.util.List<JsonNode> games;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public CategoryGamesResponse() {}

    public java.util.List<JsonNode> getGames() {
        return games;
    }

    public void setGames(java.util.List<JsonNode> games) {
        this.games = games;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "CategoryGamesResponse{" +
            "games=" + games +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

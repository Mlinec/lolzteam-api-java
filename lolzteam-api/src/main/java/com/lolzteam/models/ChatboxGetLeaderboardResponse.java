package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxGetLeaderboardResponse {

    @JsonProperty("leaderboard")
    private java.util.List<JsonNode> leaderboard;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxGetLeaderboardResponse() {}

    public java.util.List<JsonNode> getLeaderboard() {
        return leaderboard;
    }

    public void setLeaderboard(java.util.List<JsonNode> leaderboard) {
        this.leaderboard = leaderboard;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ChatboxGetLeaderboardResponse{" +
            "leaderboard=" + leaderboard +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

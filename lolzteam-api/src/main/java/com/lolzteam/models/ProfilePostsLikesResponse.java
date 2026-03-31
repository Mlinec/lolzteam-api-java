package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsLikesResponse {

    @JsonProperty("users")
    private java.util.List<JsonNode> users;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsLikesResponse() {}

    public java.util.List<JsonNode> getUsers() {
        return users;
    }

    public void setUsers(java.util.List<JsonNode> users) {
        this.users = users;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProfilePostsLikesResponse{" +
            "users=" + users +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

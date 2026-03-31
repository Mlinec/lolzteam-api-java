package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersFollowersResponse {

    @JsonProperty("users")
    private java.util.List<JsonNode> users;

    @JsonProperty("users_total")
    private Long usersTotal;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public UsersFollowersResponse() {}

    public java.util.List<JsonNode> getUsers() {
        return users;
    }

    public void setUsers(java.util.List<JsonNode> users) {
        this.users = users;
    }

    public Long getUsersTotal() {
        return usersTotal;
    }

    public void setUsersTotal(Long usersTotal) {
        this.usersTotal = usersTotal;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "UsersFollowersResponse{" +
            "users=" + users +
            ", usersTotal=" + usersTotal +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

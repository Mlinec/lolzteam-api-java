package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsEditResponse {

    @JsonProperty("profile_post")
    private JsonNode profilePost;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsEditResponse() {}

    public JsonNode getProfilePost() {
        return profilePost;
    }

    public void setProfilePost(JsonNode profilePost) {
        this.profilePost = profilePost;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProfilePostsEditResponse{" +
            "profilePost=" + profilePost +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsGetResponse {

    @JsonProperty("profile_post")
    private ProfilePost profilePost;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsGetResponse() {}

    public ProfilePost getProfilePost() {
        return profilePost;
    }

    public void setProfilePost(ProfilePost profilePost) {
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
        return "ProfilePostsGetResponse{" +
            "profilePost=" + profilePost +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

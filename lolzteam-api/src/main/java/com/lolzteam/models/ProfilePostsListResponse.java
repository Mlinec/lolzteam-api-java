package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsListResponse {

    @JsonProperty("profile_posts")
    private java.util.List<ProfilePost> profilePosts;

    @JsonProperty("totalProfilePosts")
    private Long totalProfilePosts;

    @JsonProperty("canPostOnProfile")
    private Boolean canPostOnProfile;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsListResponse() {}

    public java.util.List<ProfilePost> getProfilePosts() {
        return profilePosts;
    }

    public void setProfilePosts(java.util.List<ProfilePost> profilePosts) {
        this.profilePosts = profilePosts;
    }

    public Long getTotalProfilePosts() {
        return totalProfilePosts;
    }

    public void setTotalProfilePosts(Long totalProfilePosts) {
        this.totalProfilePosts = totalProfilePosts;
    }

    public Boolean getCanPostOnProfile() {
        return canPostOnProfile;
    }

    public void setCanPostOnProfile(Boolean canPostOnProfile) {
        this.canPostOnProfile = canPostOnProfile;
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
        return "ProfilePostsListResponse{" +
            "profilePosts=" + profilePosts +
            ", totalProfilePosts=" + totalProfilePosts +
            ", canPostOnProfile=" + canPostOnProfile +
            ", links=" + links +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

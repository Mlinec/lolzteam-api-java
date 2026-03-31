package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsCommentsListResponse {

    @JsonProperty("comments")
    private java.util.List<ProfilePostComment> comments;

    @JsonProperty("comments_total")
    private Long commentsTotal;

    @JsonProperty("profile_post")
    private JsonNode profilePost;

    @JsonProperty("timeline_user")
    private User timelineUser;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsCommentsListResponse() {}

    public java.util.List<ProfilePostComment> getComments() {
        return comments;
    }

    public void setComments(java.util.List<ProfilePostComment> comments) {
        this.comments = comments;
    }

    public Long getCommentsTotal() {
        return commentsTotal;
    }

    public void setCommentsTotal(Long commentsTotal) {
        this.commentsTotal = commentsTotal;
    }

    public JsonNode getProfilePost() {
        return profilePost;
    }

    public void setProfilePost(JsonNode profilePost) {
        this.profilePost = profilePost;
    }

    public User getTimelineUser() {
        return timelineUser;
    }

    public void setTimelineUser(User timelineUser) {
        this.timelineUser = timelineUser;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProfilePostsCommentsListResponse{" +
            "comments=" + comments +
            ", commentsTotal=" + commentsTotal +
            ", profilePost=" + profilePost +
            ", timelineUser=" + timelineUser +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

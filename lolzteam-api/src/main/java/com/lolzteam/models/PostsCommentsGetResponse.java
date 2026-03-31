package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostsCommentsGetResponse {

    @JsonProperty("comments")
    private java.util.List<PostComment> comments;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PostsCommentsGetResponse() {}

    public java.util.List<PostComment> getComments() {
        return comments;
    }

    public void setComments(java.util.List<PostComment> comments) {
        this.comments = comments;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PostsCommentsGetResponse{" +
            "comments=" + comments +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

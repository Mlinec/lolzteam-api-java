package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostsCommentsGetResponse {

    @JsonProperty("comment")
    private ProfilePostComment comment;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ProfilePostsCommentsGetResponse() {}

    public ProfilePostComment getComment() {
        return comment;
    }

    public void setComment(ProfilePostComment comment) {
        this.comment = comment;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ProfilePostsCommentsGetResponse{" +
            "comment=" + comment +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

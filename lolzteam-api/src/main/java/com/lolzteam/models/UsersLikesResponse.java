package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersLikesResponse {

    @JsonProperty("page")
    private Long page;

    @JsonProperty("perPage")
    private Long perPage;

    @JsonProperty("contentType")
    private String contentType;

    @JsonProperty("totalLikes")
    private Long totalLikes;

    @JsonProperty("likes")
    private JsonNode likes;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public UsersLikesResponse() {}

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public Long getPerPage() {
        return perPage;
    }

    public void setPerPage(Long perPage) {
        this.perPage = perPage;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Long getTotalLikes() {
        return totalLikes;
    }

    public void setTotalLikes(Long totalLikes) {
        this.totalLikes = totalLikes;
    }

    public JsonNode getLikes() {
        return likes;
    }

    public void setLikes(JsonNode likes) {
        this.likes = likes;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "UsersLikesResponse{" +
            "page=" + page +
            ", perPage=" + perPage +
            ", contentType=" + contentType +
            ", totalLikes=" + totalLikes +
            ", likes=" + likes +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

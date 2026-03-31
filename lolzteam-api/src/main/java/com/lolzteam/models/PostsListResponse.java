package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostsListResponse {

    @JsonProperty("posts")
    private java.util.List<Post> posts;

    @JsonProperty("thread")
    private Thread thread;

    @JsonProperty("posts_total")
    private Long postsTotal;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PostsListResponse() {}

    public java.util.List<Post> getPosts() {
        return posts;
    }

    public void setPosts(java.util.List<Post> posts) {
        this.posts = posts;
    }

    public Thread getThread() {
        return thread;
    }

    public void setThread(Thread thread) {
        this.thread = thread;
    }

    public Long getPostsTotal() {
        return postsTotal;
    }

    public void setPostsTotal(Long postsTotal) {
        this.postsTotal = postsTotal;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PostsListResponse{" +
            "posts=" + posts +
            ", thread=" + thread +
            ", postsTotal=" + postsTotal +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Forum {

    @JsonProperty("forum_id")
    private Long forumId;

    @JsonProperty("forum_title")
    private String forumTitle;

    @JsonProperty("forum_description")
    private String forumDescription;

    @JsonProperty("forum_thread_count")
    private Long forumThreadCount;

    @JsonProperty("forum_post_count")
    private Long forumPostCount;

    @JsonProperty("forum_prefixes")
    private java.util.List<JsonNode> forumPrefixes;

    @JsonProperty("thread_default_prefix_id")
    private Long threadDefaultPrefixId;

    @JsonProperty("thread_prefix_is_required")
    private Boolean threadPrefixIsRequired;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("forum_is_followed")
    private Boolean forumIsFollowed;

    public Forum() {}

    public Long getForumId() {
        return forumId;
    }

    public void setForumId(Long forumId) {
        this.forumId = forumId;
    }

    public String getForumTitle() {
        return forumTitle;
    }

    public void setForumTitle(String forumTitle) {
        this.forumTitle = forumTitle;
    }

    public String getForumDescription() {
        return forumDescription;
    }

    public void setForumDescription(String forumDescription) {
        this.forumDescription = forumDescription;
    }

    public Long getForumThreadCount() {
        return forumThreadCount;
    }

    public void setForumThreadCount(Long forumThreadCount) {
        this.forumThreadCount = forumThreadCount;
    }

    public Long getForumPostCount() {
        return forumPostCount;
    }

    public void setForumPostCount(Long forumPostCount) {
        this.forumPostCount = forumPostCount;
    }

    public java.util.List<JsonNode> getForumPrefixes() {
        return forumPrefixes;
    }

    public void setForumPrefixes(java.util.List<JsonNode> forumPrefixes) {
        this.forumPrefixes = forumPrefixes;
    }

    public Long getThreadDefaultPrefixId() {
        return threadDefaultPrefixId;
    }

    public void setThreadDefaultPrefixId(Long threadDefaultPrefixId) {
        this.threadDefaultPrefixId = threadDefaultPrefixId;
    }

    public Boolean getThreadPrefixIsRequired() {
        return threadPrefixIsRequired;
    }

    public void setThreadPrefixIsRequired(Boolean threadPrefixIsRequired) {
        this.threadPrefixIsRequired = threadPrefixIsRequired;
    }

    public JsonNode getLinks() {
        return links;
    }

    public void setLinks(JsonNode links) {
        this.links = links;
    }

    public JsonNode getPermissions() {
        return permissions;
    }

    public void setPermissions(JsonNode permissions) {
        this.permissions = permissions;
    }

    public Boolean getForumIsFollowed() {
        return forumIsFollowed;
    }

    public void setForumIsFollowed(Boolean forumIsFollowed) {
        this.forumIsFollowed = forumIsFollowed;
    }

    @Override
    public String toString() {
        return "Forum{" +
            "forumId=" + forumId +
            ", forumTitle=" + forumTitle +
            ", forumDescription=" + forumDescription +
            ", forumThreadCount=" + forumThreadCount +
            ", forumPostCount=" + forumPostCount +
            ", forumPrefixes=" + forumPrefixes +
            ", threadDefaultPrefixId=" + threadDefaultPrefixId +
            ", threadPrefixIsRequired=" + threadPrefixIsRequired +
            ", links=" + links +
            ", permissions=" + permissions +
            ", forumIsFollowed=" + forumIsFollowed +
            "}";
    }
}

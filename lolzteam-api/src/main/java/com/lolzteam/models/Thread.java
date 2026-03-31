package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Thread {

    @JsonProperty("thread_id")
    private Long threadId;

    @JsonProperty("forum_id")
    private Long forumId;

    @JsonProperty("thread_title")
    private String threadTitle;

    @JsonProperty("thread_view_count")
    private Long threadViewCount;

    @JsonProperty("creator_user_id")
    private Long creatorUserId;

    @JsonProperty("creator_username")
    private String creatorUsername;

    @JsonProperty("creator_username_html")
    private String creatorUsernameHtml;

    @JsonProperty("thread_create_date")
    private Long threadCreateDate;

    @JsonProperty("thread_update_date")
    private Long threadUpdateDate;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("thread_post_count")
    private Long threadPostCount;

    @JsonProperty("thread_is_published")
    private Boolean threadIsPublished;

    @JsonProperty("thread_is_deleted")
    private Boolean threadIsDeleted;

    @JsonProperty("thread_is_sticky")
    private Boolean threadIsSticky;

    @JsonProperty("thread_is_closed")
    private Boolean threadIsClosed;

    @JsonProperty("thread_is_followed")
    private Boolean threadIsFollowed;

    @JsonProperty("thread_is_starred")
    private Boolean threadIsStarred;

    @JsonProperty("first_post")
    private JsonNode firstPost;

    @JsonProperty("thread_prefixes")
    private java.util.List<JsonNode> threadPrefixes;

    @JsonProperty("thread_tags")
    private JsonNode threadTags;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("node_title")
    private String nodeTitle;

    @JsonProperty("restrictions")
    private JsonNode restrictions;

    @JsonProperty("last_post")
    private JsonNode lastPost;

    @JsonProperty("contest")
    private JsonNode contest;

    public Thread() {}

    public Long getThreadId() {
        return threadId;
    }

    public void setThreadId(Long threadId) {
        this.threadId = threadId;
    }

    public Long getForumId() {
        return forumId;
    }

    public void setForumId(Long forumId) {
        this.forumId = forumId;
    }

    public String getThreadTitle() {
        return threadTitle;
    }

    public void setThreadTitle(String threadTitle) {
        this.threadTitle = threadTitle;
    }

    public Long getThreadViewCount() {
        return threadViewCount;
    }

    public void setThreadViewCount(Long threadViewCount) {
        this.threadViewCount = threadViewCount;
    }

    public Long getCreatorUserId() {
        return creatorUserId;
    }

    public void setCreatorUserId(Long creatorUserId) {
        this.creatorUserId = creatorUserId;
    }

    public String getCreatorUsername() {
        return creatorUsername;
    }

    public void setCreatorUsername(String creatorUsername) {
        this.creatorUsername = creatorUsername;
    }

    public String getCreatorUsernameHtml() {
        return creatorUsernameHtml;
    }

    public void setCreatorUsernameHtml(String creatorUsernameHtml) {
        this.creatorUsernameHtml = creatorUsernameHtml;
    }

    public Long getThreadCreateDate() {
        return threadCreateDate;
    }

    public void setThreadCreateDate(Long threadCreateDate) {
        this.threadCreateDate = threadCreateDate;
    }

    public Long getThreadUpdateDate() {
        return threadUpdateDate;
    }

    public void setThreadUpdateDate(Long threadUpdateDate) {
        this.threadUpdateDate = threadUpdateDate;
    }

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public Long getThreadPostCount() {
        return threadPostCount;
    }

    public void setThreadPostCount(Long threadPostCount) {
        this.threadPostCount = threadPostCount;
    }

    public Boolean getThreadIsPublished() {
        return threadIsPublished;
    }

    public void setThreadIsPublished(Boolean threadIsPublished) {
        this.threadIsPublished = threadIsPublished;
    }

    public Boolean getThreadIsDeleted() {
        return threadIsDeleted;
    }

    public void setThreadIsDeleted(Boolean threadIsDeleted) {
        this.threadIsDeleted = threadIsDeleted;
    }

    public Boolean getThreadIsSticky() {
        return threadIsSticky;
    }

    public void setThreadIsSticky(Boolean threadIsSticky) {
        this.threadIsSticky = threadIsSticky;
    }

    public Boolean getThreadIsClosed() {
        return threadIsClosed;
    }

    public void setThreadIsClosed(Boolean threadIsClosed) {
        this.threadIsClosed = threadIsClosed;
    }

    public Boolean getThreadIsFollowed() {
        return threadIsFollowed;
    }

    public void setThreadIsFollowed(Boolean threadIsFollowed) {
        this.threadIsFollowed = threadIsFollowed;
    }

    public Boolean getThreadIsStarred() {
        return threadIsStarred;
    }

    public void setThreadIsStarred(Boolean threadIsStarred) {
        this.threadIsStarred = threadIsStarred;
    }

    public JsonNode getFirstPost() {
        return firstPost;
    }

    public void setFirstPost(JsonNode firstPost) {
        this.firstPost = firstPost;
    }

    public java.util.List<JsonNode> getThreadPrefixes() {
        return threadPrefixes;
    }

    public void setThreadPrefixes(java.util.List<JsonNode> threadPrefixes) {
        this.threadPrefixes = threadPrefixes;
    }

    public JsonNode getThreadTags() {
        return threadTags;
    }

    public void setThreadTags(JsonNode threadTags) {
        this.threadTags = threadTags;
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

    public String getNodeTitle() {
        return nodeTitle;
    }

    public void setNodeTitle(String nodeTitle) {
        this.nodeTitle = nodeTitle;
    }

    public JsonNode getRestrictions() {
        return restrictions;
    }

    public void setRestrictions(JsonNode restrictions) {
        this.restrictions = restrictions;
    }

    public JsonNode getLastPost() {
        return lastPost;
    }

    public void setLastPost(JsonNode lastPost) {
        this.lastPost = lastPost;
    }

    public JsonNode getContest() {
        return contest;
    }

    public void setContest(JsonNode contest) {
        this.contest = contest;
    }

    @Override
    public String toString() {
        return "Thread{" +
            "threadId=" + threadId +
            ", forumId=" + forumId +
            ", threadTitle=" + threadTitle +
            ", threadViewCount=" + threadViewCount +
            ", creatorUserId=" + creatorUserId +
            ", creatorUsername=" + creatorUsername +
            ", creatorUsernameHtml=" + creatorUsernameHtml +
            ", threadCreateDate=" + threadCreateDate +
            ", threadUpdateDate=" + threadUpdateDate +
            ", userIsIgnored=" + userIsIgnored +
            ", threadPostCount=" + threadPostCount +
            ", threadIsPublished=" + threadIsPublished +
            ", threadIsDeleted=" + threadIsDeleted +
            ", threadIsSticky=" + threadIsSticky +
            ", threadIsClosed=" + threadIsClosed +
            ", threadIsFollowed=" + threadIsFollowed +
            ", threadIsStarred=" + threadIsStarred +
            ", firstPost=" + firstPost +
            ", threadPrefixes=" + threadPrefixes +
            ", threadTags=" + threadTags +
            ", links=" + links +
            ", permissions=" + permissions +
            ", nodeTitle=" + nodeTitle +
            ", restrictions=" + restrictions +
            ", lastPost=" + lastPost +
            ", contest=" + contest +
            "}";
    }
}

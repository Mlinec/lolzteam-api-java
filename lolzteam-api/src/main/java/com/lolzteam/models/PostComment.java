package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostComment {

    @JsonProperty("post_comment_id")
    private Long postCommentId;

    @JsonProperty("post_id")
    private Long postId;

    @JsonProperty("thread_id")
    private Long threadId;

    @JsonProperty("poster_user_id")
    private Long posterUserId;

    @JsonProperty("poster_username")
    private String posterUsername;

    @JsonProperty("poster_username_html")
    private String posterUsernameHtml;

    @JsonProperty("post_comment_create_date")
    private Long postCommentCreateDate;

    @JsonProperty("post_comment_body")
    private String postCommentBody;

    @JsonProperty("post_comment_body_html")
    private String postCommentBodyHtml;

    @JsonProperty("post_comment_body_plain_text")
    private String postCommentBodyPlainText;

    @JsonProperty("post_comment_like_count")
    private Long postCommentLikeCount;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("post_comment_is_published")
    private Boolean postCommentIsPublished;

    @JsonProperty("post_comment_is_deleted")
    private Boolean postCommentIsDeleted;

    @JsonProperty("post_comment_update_date")
    private Long postCommentUpdateDate;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    public PostComment() {}

    public Long getPostCommentId() {
        return postCommentId;
    }

    public void setPostCommentId(Long postCommentId) {
        this.postCommentId = postCommentId;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public Long getThreadId() {
        return threadId;
    }

    public void setThreadId(Long threadId) {
        this.threadId = threadId;
    }

    public Long getPosterUserId() {
        return posterUserId;
    }

    public void setPosterUserId(Long posterUserId) {
        this.posterUserId = posterUserId;
    }

    public String getPosterUsername() {
        return posterUsername;
    }

    public void setPosterUsername(String posterUsername) {
        this.posterUsername = posterUsername;
    }

    public String getPosterUsernameHtml() {
        return posterUsernameHtml;
    }

    public void setPosterUsernameHtml(String posterUsernameHtml) {
        this.posterUsernameHtml = posterUsernameHtml;
    }

    public Long getPostCommentCreateDate() {
        return postCommentCreateDate;
    }

    public void setPostCommentCreateDate(Long postCommentCreateDate) {
        this.postCommentCreateDate = postCommentCreateDate;
    }

    public String getPostCommentBody() {
        return postCommentBody;
    }

    public void setPostCommentBody(String postCommentBody) {
        this.postCommentBody = postCommentBody;
    }

    public String getPostCommentBodyHtml() {
        return postCommentBodyHtml;
    }

    public void setPostCommentBodyHtml(String postCommentBodyHtml) {
        this.postCommentBodyHtml = postCommentBodyHtml;
    }

    public String getPostCommentBodyPlainText() {
        return postCommentBodyPlainText;
    }

    public void setPostCommentBodyPlainText(String postCommentBodyPlainText) {
        this.postCommentBodyPlainText = postCommentBodyPlainText;
    }

    public Long getPostCommentLikeCount() {
        return postCommentLikeCount;
    }

    public void setPostCommentLikeCount(Long postCommentLikeCount) {
        this.postCommentLikeCount = postCommentLikeCount;
    }

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public Boolean getPostCommentIsPublished() {
        return postCommentIsPublished;
    }

    public void setPostCommentIsPublished(Boolean postCommentIsPublished) {
        this.postCommentIsPublished = postCommentIsPublished;
    }

    public Boolean getPostCommentIsDeleted() {
        return postCommentIsDeleted;
    }

    public void setPostCommentIsDeleted(Boolean postCommentIsDeleted) {
        this.postCommentIsDeleted = postCommentIsDeleted;
    }

    public Long getPostCommentUpdateDate() {
        return postCommentUpdateDate;
    }

    public void setPostCommentUpdateDate(Long postCommentUpdateDate) {
        this.postCommentUpdateDate = postCommentUpdateDate;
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

    @Override
    public String toString() {
        return "PostComment{" +
            "postCommentId=" + postCommentId +
            ", postId=" + postId +
            ", threadId=" + threadId +
            ", posterUserId=" + posterUserId +
            ", posterUsername=" + posterUsername +
            ", posterUsernameHtml=" + posterUsernameHtml +
            ", postCommentCreateDate=" + postCommentCreateDate +
            ", postCommentBody=" + postCommentBody +
            ", postCommentBodyHtml=" + postCommentBodyHtml +
            ", postCommentBodyPlainText=" + postCommentBodyPlainText +
            ", postCommentLikeCount=" + postCommentLikeCount +
            ", userIsIgnored=" + userIsIgnored +
            ", postCommentIsPublished=" + postCommentIsPublished +
            ", postCommentIsDeleted=" + postCommentIsDeleted +
            ", postCommentUpdateDate=" + postCommentUpdateDate +
            ", links=" + links +
            ", permissions=" + permissions +
            "}";
    }
}

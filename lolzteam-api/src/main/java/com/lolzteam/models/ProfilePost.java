package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePost {

    @JsonProperty("profile_post_id")
    private Long profilePostId;

    @JsonProperty("timeline_user_id")
    private Long timelineUserId;

    @JsonProperty("poster_user_id")
    private Long posterUserId;

    @JsonProperty("poster_username")
    private String posterUsername;

    @JsonProperty("poster_username_html")
    private String posterUsernameHtml;

    @JsonProperty("post_create_date")
    private Long postCreateDate;

    @JsonProperty("post_body")
    private String postBody;

    @JsonProperty("post_body_html")
    private String postBodyHtml;

    @JsonProperty("post_body_plain_text")
    private String postBodyPlainText;

    @JsonProperty("post_like_count")
    private Long postLikeCount;

    @JsonProperty("post_comment_count")
    private Long postCommentCount;

    @JsonProperty("post_comments_is_disabled")
    private Long postCommentsIsDisabled;

    @JsonProperty("timeline_username")
    private String timelineUsername;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("post_is_published")
    private Boolean postIsPublished;

    @JsonProperty("post_is_deleted")
    private Boolean postIsDeleted;

    @JsonProperty("post_is_liked")
    private Boolean postIsLiked;

    @JsonProperty("post_is_sticked")
    private Boolean postIsSticked;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("timeline_user")
    private User timelineUser;

    public ProfilePost() {}

    public Long getProfilePostId() {
        return profilePostId;
    }

    public void setProfilePostId(Long profilePostId) {
        this.profilePostId = profilePostId;
    }

    public Long getTimelineUserId() {
        return timelineUserId;
    }

    public void setTimelineUserId(Long timelineUserId) {
        this.timelineUserId = timelineUserId;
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

    public Long getPostCreateDate() {
        return postCreateDate;
    }

    public void setPostCreateDate(Long postCreateDate) {
        this.postCreateDate = postCreateDate;
    }

    public String getPostBody() {
        return postBody;
    }

    public void setPostBody(String postBody) {
        this.postBody = postBody;
    }

    public String getPostBodyHtml() {
        return postBodyHtml;
    }

    public void setPostBodyHtml(String postBodyHtml) {
        this.postBodyHtml = postBodyHtml;
    }

    public String getPostBodyPlainText() {
        return postBodyPlainText;
    }

    public void setPostBodyPlainText(String postBodyPlainText) {
        this.postBodyPlainText = postBodyPlainText;
    }

    public Long getPostLikeCount() {
        return postLikeCount;
    }

    public void setPostLikeCount(Long postLikeCount) {
        this.postLikeCount = postLikeCount;
    }

    public Long getPostCommentCount() {
        return postCommentCount;
    }

    public void setPostCommentCount(Long postCommentCount) {
        this.postCommentCount = postCommentCount;
    }

    public Long getPostCommentsIsDisabled() {
        return postCommentsIsDisabled;
    }

    public void setPostCommentsIsDisabled(Long postCommentsIsDisabled) {
        this.postCommentsIsDisabled = postCommentsIsDisabled;
    }

    public String getTimelineUsername() {
        return timelineUsername;
    }

    public void setTimelineUsername(String timelineUsername) {
        this.timelineUsername = timelineUsername;
    }

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public Boolean getPostIsPublished() {
        return postIsPublished;
    }

    public void setPostIsPublished(Boolean postIsPublished) {
        this.postIsPublished = postIsPublished;
    }

    public Boolean getPostIsDeleted() {
        return postIsDeleted;
    }

    public void setPostIsDeleted(Boolean postIsDeleted) {
        this.postIsDeleted = postIsDeleted;
    }

    public Boolean getPostIsLiked() {
        return postIsLiked;
    }

    public void setPostIsLiked(Boolean postIsLiked) {
        this.postIsLiked = postIsLiked;
    }

    public Boolean getPostIsSticked() {
        return postIsSticked;
    }

    public void setPostIsSticked(Boolean postIsSticked) {
        this.postIsSticked = postIsSticked;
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

    public User getTimelineUser() {
        return timelineUser;
    }

    public void setTimelineUser(User timelineUser) {
        this.timelineUser = timelineUser;
    }

    @Override
    public String toString() {
        return "ProfilePost{" +
            "profilePostId=" + profilePostId +
            ", timelineUserId=" + timelineUserId +
            ", posterUserId=" + posterUserId +
            ", posterUsername=" + posterUsername +
            ", posterUsernameHtml=" + posterUsernameHtml +
            ", postCreateDate=" + postCreateDate +
            ", postBody=" + postBody +
            ", postBodyHtml=" + postBodyHtml +
            ", postBodyPlainText=" + postBodyPlainText +
            ", postLikeCount=" + postLikeCount +
            ", postCommentCount=" + postCommentCount +
            ", postCommentsIsDisabled=" + postCommentsIsDisabled +
            ", timelineUsername=" + timelineUsername +
            ", userIsIgnored=" + userIsIgnored +
            ", postIsPublished=" + postIsPublished +
            ", postIsDeleted=" + postIsDeleted +
            ", postIsLiked=" + postIsLiked +
            ", postIsSticked=" + postIsSticked +
            ", links=" + links +
            ", permissions=" + permissions +
            ", timelineUser=" + timelineUser +
            "}";
    }
}

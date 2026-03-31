package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePostComment {

    @JsonProperty("comment_id")
    private Long commentId;

    @JsonProperty("profile_post_id")
    private Long profilePostId;

    @JsonProperty("comment_user_id")
    private Long commentUserId;

    @JsonProperty("comment_username")
    private String commentUsername;

    @JsonProperty("comment_username_html")
    private String commentUsernameHtml;

    @JsonProperty("comment_create_date")
    private Long commentCreateDate;

    @JsonProperty("comment_body")
    private String commentBody;

    @JsonProperty("comment_body_html")
    private String commentBodyHtml;

    @JsonProperty("comment_body_plain_text")
    private String commentBodyPlainText;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("timeline_user_id")
    private Long timelineUserId;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    public ProfilePostComment() {}

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }

    public Long getProfilePostId() {
        return profilePostId;
    }

    public void setProfilePostId(Long profilePostId) {
        this.profilePostId = profilePostId;
    }

    public Long getCommentUserId() {
        return commentUserId;
    }

    public void setCommentUserId(Long commentUserId) {
        this.commentUserId = commentUserId;
    }

    public String getCommentUsername() {
        return commentUsername;
    }

    public void setCommentUsername(String commentUsername) {
        this.commentUsername = commentUsername;
    }

    public String getCommentUsernameHtml() {
        return commentUsernameHtml;
    }

    public void setCommentUsernameHtml(String commentUsernameHtml) {
        this.commentUsernameHtml = commentUsernameHtml;
    }

    public Long getCommentCreateDate() {
        return commentCreateDate;
    }

    public void setCommentCreateDate(Long commentCreateDate) {
        this.commentCreateDate = commentCreateDate;
    }

    public String getCommentBody() {
        return commentBody;
    }

    public void setCommentBody(String commentBody) {
        this.commentBody = commentBody;
    }

    public String getCommentBodyHtml() {
        return commentBodyHtml;
    }

    public void setCommentBodyHtml(String commentBodyHtml) {
        this.commentBodyHtml = commentBodyHtml;
    }

    public String getCommentBodyPlainText() {
        return commentBodyPlainText;
    }

    public void setCommentBodyPlainText(String commentBodyPlainText) {
        this.commentBodyPlainText = commentBodyPlainText;
    }

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public Long getTimelineUserId() {
        return timelineUserId;
    }

    public void setTimelineUserId(Long timelineUserId) {
        this.timelineUserId = timelineUserId;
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
        return "ProfilePostComment{" +
            "commentId=" + commentId +
            ", profilePostId=" + profilePostId +
            ", commentUserId=" + commentUserId +
            ", commentUsername=" + commentUsername +
            ", commentUsernameHtml=" + commentUsernameHtml +
            ", commentCreateDate=" + commentCreateDate +
            ", commentBody=" + commentBody +
            ", commentBodyHtml=" + commentBodyHtml +
            ", commentBodyPlainText=" + commentBodyPlainText +
            ", userIsIgnored=" + userIsIgnored +
            ", timelineUserId=" + timelineUserId +
            ", links=" + links +
            ", permissions=" + permissions +
            "}";
    }
}

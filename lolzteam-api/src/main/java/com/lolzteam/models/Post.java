package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {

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

    @JsonProperty("post_create_date")
    private Long postCreateDate;

    @JsonProperty("post_body")
    private String postBody;

    @JsonProperty("post_body_html")
    private String postBodyHtml;

    @JsonProperty("post_body_plain_text")
    private String postBodyPlainText;

    @JsonProperty("signature")
    private String signature;

    @JsonProperty("signature_html")
    private String signatureHtml;

    @JsonProperty("signature_plain_text")
    private String signaturePlainText;

    @JsonProperty("post_like_count")
    private Long postLikeCount;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("post_is_published")
    private Boolean postIsPublished;

    @JsonProperty("post_is_deleted")
    private Boolean postIsDeleted;

    @JsonProperty("post_update_date")
    private Long postUpdateDate;

    @JsonProperty("post_is_first_post")
    private Boolean postIsFirstPost;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("thread_is_deleted")
    private Boolean threadIsDeleted;

    public Post() {}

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

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getSignatureHtml() {
        return signatureHtml;
    }

    public void setSignatureHtml(String signatureHtml) {
        this.signatureHtml = signatureHtml;
    }

    public String getSignaturePlainText() {
        return signaturePlainText;
    }

    public void setSignaturePlainText(String signaturePlainText) {
        this.signaturePlainText = signaturePlainText;
    }

    public Long getPostLikeCount() {
        return postLikeCount;
    }

    public void setPostLikeCount(Long postLikeCount) {
        this.postLikeCount = postLikeCount;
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

    public Long getPostUpdateDate() {
        return postUpdateDate;
    }

    public void setPostUpdateDate(Long postUpdateDate) {
        this.postUpdateDate = postUpdateDate;
    }

    public Boolean getPostIsFirstPost() {
        return postIsFirstPost;
    }

    public void setPostIsFirstPost(Boolean postIsFirstPost) {
        this.postIsFirstPost = postIsFirstPost;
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

    public Boolean getThreadIsDeleted() {
        return threadIsDeleted;
    }

    public void setThreadIsDeleted(Boolean threadIsDeleted) {
        this.threadIsDeleted = threadIsDeleted;
    }

    @Override
    public String toString() {
        return "Post{" +
            "postId=" + postId +
            ", threadId=" + threadId +
            ", posterUserId=" + posterUserId +
            ", posterUsername=" + posterUsername +
            ", posterUsernameHtml=" + posterUsernameHtml +
            ", postCreateDate=" + postCreateDate +
            ", postBody=" + postBody +
            ", postBodyHtml=" + postBodyHtml +
            ", postBodyPlainText=" + postBodyPlainText +
            ", signature=" + signature +
            ", signatureHtml=" + signatureHtml +
            ", signaturePlainText=" + signaturePlainText +
            ", postLikeCount=" + postLikeCount +
            ", userIsIgnored=" + userIsIgnored +
            ", postIsPublished=" + postIsPublished +
            ", postIsDeleted=" + postIsDeleted +
            ", postUpdateDate=" + postUpdateDate +
            ", postIsFirstPost=" + postIsFirstPost +
            ", links=" + links +
            ", permissions=" + permissions +
            ", threadIsDeleted=" + threadIsDeleted +
            "}";
    }
}

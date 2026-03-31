package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("username")
    private String username;

    @JsonProperty("username_html")
    private String usernameHtml;

    @JsonProperty("user_message_count")
    private Long userMessageCount;

    @JsonProperty("user_register_date")
    private Long userRegisterDate;

    @JsonProperty("user_like_count")
    private Long userLikeCount;

    @JsonProperty("user_like2_count")
    private Long userLike2Count;

    @JsonProperty("contest_count")
    private Long contestCount;

    @JsonProperty("trophy_count")
    private Long trophyCount;

    @JsonProperty("short_link")
    private String shortLink;

    @JsonProperty("custom_title")
    private String customTitle;

    @JsonProperty("is_banned")
    private Long isBanned;

    @JsonProperty("display_banner_id")
    private Long displayBannerId;

    @JsonProperty("display_icon_group_id")
    private Long displayIconGroupId;

    @JsonProperty("balance")
    private String balance;

    @JsonProperty("hold")
    private String hold;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("user_email")
    private String userEmail;

    @JsonProperty("user_unread_notification_count")
    private Long userUnreadNotificationCount;

    @JsonProperty("user_unread_conversation_count")
    private Long userUnreadConversationCount;

    @JsonProperty("conv_welcome_message")
    private String convWelcomeMessage;

    @JsonProperty("user_title")
    private String userTitle;

    @JsonProperty("user_deposit")
    private Long userDeposit;

    @JsonProperty("user_is_valid")
    private Boolean userIsValid;

    @JsonProperty("user_is_verified")
    private Boolean userIsVerified;

    @JsonProperty("user_is_followed")
    private Boolean userIsFollowed;

    @JsonProperty("user_last_seen_date")
    private Long userLastSeenDate;

    @JsonProperty("links")
    private JsonNode links;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("user_is_ignored")
    private Boolean userIsIgnored;

    @JsonProperty("user_is_visitor")
    private Boolean userIsVisitor;

    @JsonProperty("user_group_id")
    private Long userGroupId;

    @JsonProperty("curator_titles")
    private java.util.List<String> curatorTitles;

    @JsonProperty("user_groups")
    private java.util.List<JsonNode> userGroups;

    @JsonProperty("fields")
    private java.util.List<JsonNode> fields;

    @JsonProperty("user_timezone_offset")
    private Long userTimezoneOffset;

    @JsonProperty("user_external_authentications")
    private java.util.List<JsonNode> userExternalAuthentications;

    @JsonProperty("self_permissions")
    private JsonNode selfPermissions;

    @JsonProperty("edit_permissions")
    private JsonNode editPermissions;

    @JsonProperty("birthday")
    private JsonNode birthday;

    @JsonProperty("secret_answer_rendered")
    private String secretAnswerRendered;

    @JsonProperty("secret_answer_first_letter")
    private String secretAnswerFirstLetter;

    @JsonProperty("user_following")
    private JsonNode userFollowing;

    @JsonProperty("user_followers")
    private JsonNode userFollowers;

    @JsonProperty("banner")
    private String banner;

    public User() {}

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsernameHtml() {
        return usernameHtml;
    }

    public void setUsernameHtml(String usernameHtml) {
        this.usernameHtml = usernameHtml;
    }

    public Long getUserMessageCount() {
        return userMessageCount;
    }

    public void setUserMessageCount(Long userMessageCount) {
        this.userMessageCount = userMessageCount;
    }

    public Long getUserRegisterDate() {
        return userRegisterDate;
    }

    public void setUserRegisterDate(Long userRegisterDate) {
        this.userRegisterDate = userRegisterDate;
    }

    public Long getUserLikeCount() {
        return userLikeCount;
    }

    public void setUserLikeCount(Long userLikeCount) {
        this.userLikeCount = userLikeCount;
    }

    public Long getUserLike2Count() {
        return userLike2Count;
    }

    public void setUserLike2Count(Long userLike2Count) {
        this.userLike2Count = userLike2Count;
    }

    public Long getContestCount() {
        return contestCount;
    }

    public void setContestCount(Long contestCount) {
        this.contestCount = contestCount;
    }

    public Long getTrophyCount() {
        return trophyCount;
    }

    public void setTrophyCount(Long trophyCount) {
        this.trophyCount = trophyCount;
    }

    public String getShortLink() {
        return shortLink;
    }

    public void setShortLink(String shortLink) {
        this.shortLink = shortLink;
    }

    public String getCustomTitle() {
        return customTitle;
    }

    public void setCustomTitle(String customTitle) {
        this.customTitle = customTitle;
    }

    public Long getIsBanned() {
        return isBanned;
    }

    public void setIsBanned(Long isBanned) {
        this.isBanned = isBanned;
    }

    public Long getDisplayBannerId() {
        return displayBannerId;
    }

    public void setDisplayBannerId(Long displayBannerId) {
        this.displayBannerId = displayBannerId;
    }

    public Long getDisplayIconGroupId() {
        return displayIconGroupId;
    }

    public void setDisplayIconGroupId(Long displayIconGroupId) {
        this.displayIconGroupId = displayIconGroupId;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getHold() {
        return hold;
    }

    public void setHold(String hold) {
        this.hold = hold;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Long getUserUnreadNotificationCount() {
        return userUnreadNotificationCount;
    }

    public void setUserUnreadNotificationCount(Long userUnreadNotificationCount) {
        this.userUnreadNotificationCount = userUnreadNotificationCount;
    }

    public Long getUserUnreadConversationCount() {
        return userUnreadConversationCount;
    }

    public void setUserUnreadConversationCount(Long userUnreadConversationCount) {
        this.userUnreadConversationCount = userUnreadConversationCount;
    }

    public String getConvWelcomeMessage() {
        return convWelcomeMessage;
    }

    public void setConvWelcomeMessage(String convWelcomeMessage) {
        this.convWelcomeMessage = convWelcomeMessage;
    }

    public String getUserTitle() {
        return userTitle;
    }

    public void setUserTitle(String userTitle) {
        this.userTitle = userTitle;
    }

    public Long getUserDeposit() {
        return userDeposit;
    }

    public void setUserDeposit(Long userDeposit) {
        this.userDeposit = userDeposit;
    }

    public Boolean getUserIsValid() {
        return userIsValid;
    }

    public void setUserIsValid(Boolean userIsValid) {
        this.userIsValid = userIsValid;
    }

    public Boolean getUserIsVerified() {
        return userIsVerified;
    }

    public void setUserIsVerified(Boolean userIsVerified) {
        this.userIsVerified = userIsVerified;
    }

    public Boolean getUserIsFollowed() {
        return userIsFollowed;
    }

    public void setUserIsFollowed(Boolean userIsFollowed) {
        this.userIsFollowed = userIsFollowed;
    }

    public Long getUserLastSeenDate() {
        return userLastSeenDate;
    }

    public void setUserLastSeenDate(Long userLastSeenDate) {
        this.userLastSeenDate = userLastSeenDate;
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

    public Boolean getUserIsIgnored() {
        return userIsIgnored;
    }

    public void setUserIsIgnored(Boolean userIsIgnored) {
        this.userIsIgnored = userIsIgnored;
    }

    public Boolean getUserIsVisitor() {
        return userIsVisitor;
    }

    public void setUserIsVisitor(Boolean userIsVisitor) {
        this.userIsVisitor = userIsVisitor;
    }

    public Long getUserGroupId() {
        return userGroupId;
    }

    public void setUserGroupId(Long userGroupId) {
        this.userGroupId = userGroupId;
    }

    public java.util.List<String> getCuratorTitles() {
        return curatorTitles;
    }

    public void setCuratorTitles(java.util.List<String> curatorTitles) {
        this.curatorTitles = curatorTitles;
    }

    public java.util.List<JsonNode> getUserGroups() {
        return userGroups;
    }

    public void setUserGroups(java.util.List<JsonNode> userGroups) {
        this.userGroups = userGroups;
    }

    public java.util.List<JsonNode> getFields() {
        return fields;
    }

    public void setFields(java.util.List<JsonNode> fields) {
        this.fields = fields;
    }

    public Long getUserTimezoneOffset() {
        return userTimezoneOffset;
    }

    public void setUserTimezoneOffset(Long userTimezoneOffset) {
        this.userTimezoneOffset = userTimezoneOffset;
    }

    public java.util.List<JsonNode> getUserExternalAuthentications() {
        return userExternalAuthentications;
    }

    public void setUserExternalAuthentications(java.util.List<JsonNode> userExternalAuthentications) {
        this.userExternalAuthentications = userExternalAuthentications;
    }

    public JsonNode getSelfPermissions() {
        return selfPermissions;
    }

    public void setSelfPermissions(JsonNode selfPermissions) {
        this.selfPermissions = selfPermissions;
    }

    public JsonNode getEditPermissions() {
        return editPermissions;
    }

    public void setEditPermissions(JsonNode editPermissions) {
        this.editPermissions = editPermissions;
    }

    public JsonNode getBirthday() {
        return birthday;
    }

    public void setBirthday(JsonNode birthday) {
        this.birthday = birthday;
    }

    public String getSecretAnswerRendered() {
        return secretAnswerRendered;
    }

    public void setSecretAnswerRendered(String secretAnswerRendered) {
        this.secretAnswerRendered = secretAnswerRendered;
    }

    public String getSecretAnswerFirstLetter() {
        return secretAnswerFirstLetter;
    }

    public void setSecretAnswerFirstLetter(String secretAnswerFirstLetter) {
        this.secretAnswerFirstLetter = secretAnswerFirstLetter;
    }

    public JsonNode getUserFollowing() {
        return userFollowing;
    }

    public void setUserFollowing(JsonNode userFollowing) {
        this.userFollowing = userFollowing;
    }

    public JsonNode getUserFollowers() {
        return userFollowers;
    }

    public void setUserFollowers(JsonNode userFollowers) {
        this.userFollowers = userFollowers;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    @Override
    public String toString() {
        return "User{" +
            "userId=" + userId +
            ", username=" + username +
            ", usernameHtml=" + usernameHtml +
            ", userMessageCount=" + userMessageCount +
            ", userRegisterDate=" + userRegisterDate +
            ", userLikeCount=" + userLikeCount +
            ", userLike2Count=" + userLike2Count +
            ", contestCount=" + contestCount +
            ", trophyCount=" + trophyCount +
            ", shortLink=" + shortLink +
            ", customTitle=" + customTitle +
            ", isBanned=" + isBanned +
            ", displayBannerId=" + displayBannerId +
            ", displayIconGroupId=" + displayIconGroupId +
            ", balance=" + balance +
            ", hold=" + hold +
            ", currency=" + currency +
            ", userEmail=" + userEmail +
            ", userUnreadNotificationCount=" + userUnreadNotificationCount +
            ", userUnreadConversationCount=" + userUnreadConversationCount +
            ", convWelcomeMessage=" + convWelcomeMessage +
            ", userTitle=" + userTitle +
            ", userDeposit=" + userDeposit +
            ", userIsValid=" + userIsValid +
            ", userIsVerified=" + userIsVerified +
            ", userIsFollowed=" + userIsFollowed +
            ", userLastSeenDate=" + userLastSeenDate +
            ", links=" + links +
            ", permissions=" + permissions +
            ", userIsIgnored=" + userIsIgnored +
            ", userIsVisitor=" + userIsVisitor +
            ", userGroupId=" + userGroupId +
            ", curatorTitles=" + curatorTitles +
            ", userGroups=" + userGroups +
            ", fields=" + fields +
            ", userTimezoneOffset=" + userTimezoneOffset +
            ", userExternalAuthentications=" + userExternalAuthentications +
            ", selfPermissions=" + selfPermissions +
            ", editPermissions=" + editPermissions +
            ", birthday=" + birthday +
            ", secretAnswerRendered=" + secretAnswerRendered +
            ", secretAnswerFirstLetter=" + secretAnswerFirstLetter +
            ", userFollowing=" + userFollowing +
            ", userFollowers=" + userFollowers +
            ", banner=" + banner +
            "}";
    }
}

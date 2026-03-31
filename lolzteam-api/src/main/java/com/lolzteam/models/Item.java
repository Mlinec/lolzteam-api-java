package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Item {

    @JsonProperty("item_id")
    private Long itemId;

    @JsonProperty("item_state")
    private String itemState;

    @JsonProperty("category_id")
    private Long categoryId;

    @JsonProperty("published_date")
    private Long publishedDate;

    @JsonProperty("title")
    private String title;

    @JsonProperty("description")
    private String description;

    @JsonProperty("price")
    private Long price;

    @JsonProperty("update_stat_date")
    private Long updateStatDate;

    @JsonProperty("refreshed_date")
    private Long refreshedDate;

    @JsonProperty("edit_date")
    private Long editDate;

    @JsonProperty("pending_deletion_date")
    private Long pendingDeletionDate;

    @JsonProperty("login")
    private String login;

    @JsonProperty("temp_email")
    private String tempEmail;

    @JsonProperty("view_count")
    private Long viewCount;

    @JsonProperty("is_sticky")
    private Long isSticky;

    @JsonProperty("information")
    private String information;

    @JsonProperty("item_origin")
    private String itemOrigin;

    @JsonProperty("extended_guarantee")
    private Long extendedGuarantee;

    @JsonProperty("nsb")
    private Long nsb;

    @JsonProperty("allow_ask_discount")
    private Long allowAskDiscount;

    @JsonProperty("title_en")
    private String titleEn;

    @JsonProperty("description_en")
    private String descriptionEn;

    @JsonProperty("information_en")
    private String informationEn;

    @JsonProperty("email_type")
    private String emailType;

    @JsonProperty("email_provider")
    private String emailProvider;

    @JsonProperty("item_domain")
    private String itemDomain;

    @JsonProperty("resale_item_origin")
    private String resaleItemOrigin;

    @JsonProperty("note_text")
    private String noteText;

    @JsonProperty("content_type")
    private JsonNode contentType;

    @JsonProperty("content_id")
    private JsonNode contentId;

    @JsonProperty("delete_date")
    private Long deleteDate;

    @JsonProperty("delete_user_id")
    private Long deleteUserId;

    @JsonProperty("delete_username")
    private String deleteUsername;

    @JsonProperty("delete_reason")
    private String deleteReason;

    @JsonProperty("user_allow_ask_discount")
    private Long userAllowAskDiscount;

    @JsonProperty("max_discount_percent")
    private Long maxDiscountPercent;

    @JsonProperty("market_custom_title")
    private String marketCustomTitle;

    @JsonProperty("feedback_data")
    private String feedbackData;

    @JsonProperty("buyer_display_icon_group_id")
    private Long buyerDisplayIconGroupId;

    @JsonProperty("buyer_uniq_banner")
    private String buyerUniqBanner;

    @JsonProperty("buyer_avatar_date")
    private Long buyerAvatarDate;

    @JsonProperty("buyer_user_group_id")
    private Long buyerUserGroupId;

    @JsonProperty("is_fave")
    private JsonNode isFave;

    @JsonProperty("in_cart")
    private JsonNode inCart;

    @JsonProperty("cart_price")
    private JsonNode cartPrice;

    @JsonProperty("canResellItem")
    private Boolean canResellItem;

    @JsonProperty("priceWithSellerFee")
    private Double priceWithSellerFee;

    @JsonProperty("guarantee")
    private JsonNode guarantee;

    @JsonProperty("canViewLoginData")
    private Boolean canViewLoginData;

    @JsonProperty("canUpdateItemStats")
    private Boolean canUpdateItemStats;

    @JsonProperty("canReportItem")
    private Boolean canReportItem;

    @JsonProperty("canViewItemViews")
    private Boolean canViewItemViews;

    @JsonProperty("loginData")
    private JsonNode loginData;

    @JsonProperty("canViewEmailLoginData")
    private Boolean canViewEmailLoginData;

    @JsonProperty("copyFormatData")
    private JsonNode copyFormatData;

    @JsonProperty("showGetEmailCodeButton")
    private Boolean showGetEmailCodeButton;

    @JsonProperty("getEmailCodeDisplayLogin")
    private JsonNode getEmailCodeDisplayLogin;

    @JsonProperty("buyer")
    private JsonNode buyer;

    @JsonProperty("isPersonalAccount")
    private Boolean isPersonalAccount;

    @JsonProperty("rub_price")
    private Long rubPrice;

    @JsonProperty("price_currency")
    private String priceCurrency;

    @JsonProperty("priceWithSellerFeeLabel")
    private String priceWithSellerFeeLabel;

    @JsonProperty("canValidateAccount")
    private Boolean canValidateAccount;

    @JsonProperty("canResellItemAfterPurchase")
    private Boolean canResellItemAfterPurchase;

    @JsonProperty("isSmallExf")
    private Boolean isSmallExf;

    @JsonProperty("account_last_activity")
    private Long accountLastActivity;

    @JsonProperty("canViewAccountLink")
    private Boolean canViewAccountLink;

    @JsonProperty("accountLinks")
    private java.util.List<JsonNode> accountLinks;

    @JsonProperty("accountLink")
    private String accountLink;

    @JsonProperty("imagePreviewLinks")
    private java.util.List<String> imagePreviewLinks;

    @JsonProperty("canChangePassword")
    private Boolean canChangePassword;

    @JsonProperty("canChangeEmailPassword")
    private Boolean canChangeEmailPassword;

    @JsonProperty("uniqueKeyExists")
    private Boolean uniqueKeyExists;

    @JsonProperty("itemOriginPhrase")
    private String itemOriginPhrase;

    @JsonProperty("visitorIsAuthor")
    private Boolean visitorIsAuthor;

    @JsonProperty("canAskDiscount")
    private Boolean canAskDiscount;

    @JsonProperty("tags")
    private JsonNode tags;

    @JsonProperty("customFields")
    private JsonNode customFields;

    @JsonProperty("externalAuth")
    private java.util.List<JsonNode> externalAuth;

    @JsonProperty("isTrusted")
    private Boolean isTrusted;

    @JsonProperty("isBirthdayToday")
    private Boolean isBirthdayToday;

    @JsonProperty("isIgnored")
    private Boolean isIgnored;

    @JsonProperty("deposit")
    private Long deposit;

    @JsonProperty("extraPrices")
    private java.util.List<JsonNode> extraPrices;

    @JsonProperty("canViewAccountLoginAndTempEmail")
    private Boolean canViewAccountLoginAndTempEmail;

    @JsonProperty("bumpSettings")
    private JsonNode bumpSettings;

    @JsonProperty("canCheckGuarantee")
    private Boolean canCheckGuarantee;

    @JsonProperty("canShareItem")
    private Boolean canShareItem;

    @JsonProperty("canCheckAiPrice")
    private Boolean canCheckAiPrice;

    @JsonProperty("aiPrice")
    private Long aiPrice;

    @JsonProperty("aiPriceCheckDate")
    private Long aiPriceCheckDate;

    @JsonProperty("needToRequireVideoToViewLoginData")
    private Boolean needToRequireVideoToViewLoginData;

    @JsonProperty("canCheckAutoBuyPrice")
    private Boolean canCheckAutoBuyPrice;

    @JsonProperty("autoBuyPrice")
    private Long autoBuyPrice;

    @JsonProperty("autoBuyPriceCheckDate")
    private Long autoBuyPriceCheckDate;

    @JsonProperty("descriptionHtml")
    private String descriptionHtml;

    @JsonProperty("descriptionEnHtml")
    private String descriptionEnHtml;

    @JsonProperty("descriptionPlain")
    private String descriptionPlain;

    @JsonProperty("descriptionEnPlain")
    private String descriptionEnPlain;

    @JsonProperty("seller")
    private JsonNode seller;

    public Item() {}

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getItemState() {
        return itemState;
    }

    public void setItemState(String itemState) {
        this.itemState = itemState;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(Long publishedDate) {
        this.publishedDate = publishedDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getUpdateStatDate() {
        return updateStatDate;
    }

    public void setUpdateStatDate(Long updateStatDate) {
        this.updateStatDate = updateStatDate;
    }

    public Long getRefreshedDate() {
        return refreshedDate;
    }

    public void setRefreshedDate(Long refreshedDate) {
        this.refreshedDate = refreshedDate;
    }

    public Long getEditDate() {
        return editDate;
    }

    public void setEditDate(Long editDate) {
        this.editDate = editDate;
    }

    public Long getPendingDeletionDate() {
        return pendingDeletionDate;
    }

    public void setPendingDeletionDate(Long pendingDeletionDate) {
        this.pendingDeletionDate = pendingDeletionDate;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getTempEmail() {
        return tempEmail;
    }

    public void setTempEmail(String tempEmail) {
        this.tempEmail = tempEmail;
    }

    public Long getViewCount() {
        return viewCount;
    }

    public void setViewCount(Long viewCount) {
        this.viewCount = viewCount;
    }

    public Long getIsSticky() {
        return isSticky;
    }

    public void setIsSticky(Long isSticky) {
        this.isSticky = isSticky;
    }

    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    public String getItemOrigin() {
        return itemOrigin;
    }

    public void setItemOrigin(String itemOrigin) {
        this.itemOrigin = itemOrigin;
    }

    public Long getExtendedGuarantee() {
        return extendedGuarantee;
    }

    public void setExtendedGuarantee(Long extendedGuarantee) {
        this.extendedGuarantee = extendedGuarantee;
    }

    public Long getNsb() {
        return nsb;
    }

    public void setNsb(Long nsb) {
        this.nsb = nsb;
    }

    public Long getAllowAskDiscount() {
        return allowAskDiscount;
    }

    public void setAllowAskDiscount(Long allowAskDiscount) {
        this.allowAskDiscount = allowAskDiscount;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public String getDescriptionEn() {
        return descriptionEn;
    }

    public void setDescriptionEn(String descriptionEn) {
        this.descriptionEn = descriptionEn;
    }

    public String getInformationEn() {
        return informationEn;
    }

    public void setInformationEn(String informationEn) {
        this.informationEn = informationEn;
    }

    public String getEmailType() {
        return emailType;
    }

    public void setEmailType(String emailType) {
        this.emailType = emailType;
    }

    public String getEmailProvider() {
        return emailProvider;
    }

    public void setEmailProvider(String emailProvider) {
        this.emailProvider = emailProvider;
    }

    public String getItemDomain() {
        return itemDomain;
    }

    public void setItemDomain(String itemDomain) {
        this.itemDomain = itemDomain;
    }

    public String getResaleItemOrigin() {
        return resaleItemOrigin;
    }

    public void setResaleItemOrigin(String resaleItemOrigin) {
        this.resaleItemOrigin = resaleItemOrigin;
    }

    public String getNoteText() {
        return noteText;
    }

    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }

    public JsonNode getContentType() {
        return contentType;
    }

    public void setContentType(JsonNode contentType) {
        this.contentType = contentType;
    }

    public JsonNode getContentId() {
        return contentId;
    }

    public void setContentId(JsonNode contentId) {
        this.contentId = contentId;
    }

    public Long getDeleteDate() {
        return deleteDate;
    }

    public void setDeleteDate(Long deleteDate) {
        this.deleteDate = deleteDate;
    }

    public Long getDeleteUserId() {
        return deleteUserId;
    }

    public void setDeleteUserId(Long deleteUserId) {
        this.deleteUserId = deleteUserId;
    }

    public String getDeleteUsername() {
        return deleteUsername;
    }

    public void setDeleteUsername(String deleteUsername) {
        this.deleteUsername = deleteUsername;
    }

    public String getDeleteReason() {
        return deleteReason;
    }

    public void setDeleteReason(String deleteReason) {
        this.deleteReason = deleteReason;
    }

    public Long getUserAllowAskDiscount() {
        return userAllowAskDiscount;
    }

    public void setUserAllowAskDiscount(Long userAllowAskDiscount) {
        this.userAllowAskDiscount = userAllowAskDiscount;
    }

    public Long getMaxDiscountPercent() {
        return maxDiscountPercent;
    }

    public void setMaxDiscountPercent(Long maxDiscountPercent) {
        this.maxDiscountPercent = maxDiscountPercent;
    }

    public String getMarketCustomTitle() {
        return marketCustomTitle;
    }

    public void setMarketCustomTitle(String marketCustomTitle) {
        this.marketCustomTitle = marketCustomTitle;
    }

    public String getFeedbackData() {
        return feedbackData;
    }

    public void setFeedbackData(String feedbackData) {
        this.feedbackData = feedbackData;
    }

    public Long getBuyerDisplayIconGroupId() {
        return buyerDisplayIconGroupId;
    }

    public void setBuyerDisplayIconGroupId(Long buyerDisplayIconGroupId) {
        this.buyerDisplayIconGroupId = buyerDisplayIconGroupId;
    }

    public String getBuyerUniqBanner() {
        return buyerUniqBanner;
    }

    public void setBuyerUniqBanner(String buyerUniqBanner) {
        this.buyerUniqBanner = buyerUniqBanner;
    }

    public Long getBuyerAvatarDate() {
        return buyerAvatarDate;
    }

    public void setBuyerAvatarDate(Long buyerAvatarDate) {
        this.buyerAvatarDate = buyerAvatarDate;
    }

    public Long getBuyerUserGroupId() {
        return buyerUserGroupId;
    }

    public void setBuyerUserGroupId(Long buyerUserGroupId) {
        this.buyerUserGroupId = buyerUserGroupId;
    }

    public JsonNode getIsFave() {
        return isFave;
    }

    public void setIsFave(JsonNode isFave) {
        this.isFave = isFave;
    }

    public JsonNode getInCart() {
        return inCart;
    }

    public void setInCart(JsonNode inCart) {
        this.inCart = inCart;
    }

    public JsonNode getCartPrice() {
        return cartPrice;
    }

    public void setCartPrice(JsonNode cartPrice) {
        this.cartPrice = cartPrice;
    }

    public Boolean getCanResellItem() {
        return canResellItem;
    }

    public void setCanResellItem(Boolean canResellItem) {
        this.canResellItem = canResellItem;
    }

    public Double getPriceWithSellerFee() {
        return priceWithSellerFee;
    }

    public void setPriceWithSellerFee(Double priceWithSellerFee) {
        this.priceWithSellerFee = priceWithSellerFee;
    }

    public JsonNode getGuarantee() {
        return guarantee;
    }

    public void setGuarantee(JsonNode guarantee) {
        this.guarantee = guarantee;
    }

    public Boolean getCanViewLoginData() {
        return canViewLoginData;
    }

    public void setCanViewLoginData(Boolean canViewLoginData) {
        this.canViewLoginData = canViewLoginData;
    }

    public Boolean getCanUpdateItemStats() {
        return canUpdateItemStats;
    }

    public void setCanUpdateItemStats(Boolean canUpdateItemStats) {
        this.canUpdateItemStats = canUpdateItemStats;
    }

    public Boolean getCanReportItem() {
        return canReportItem;
    }

    public void setCanReportItem(Boolean canReportItem) {
        this.canReportItem = canReportItem;
    }

    public Boolean getCanViewItemViews() {
        return canViewItemViews;
    }

    public void setCanViewItemViews(Boolean canViewItemViews) {
        this.canViewItemViews = canViewItemViews;
    }

    public JsonNode getLoginData() {
        return loginData;
    }

    public void setLoginData(JsonNode loginData) {
        this.loginData = loginData;
    }

    public Boolean getCanViewEmailLoginData() {
        return canViewEmailLoginData;
    }

    public void setCanViewEmailLoginData(Boolean canViewEmailLoginData) {
        this.canViewEmailLoginData = canViewEmailLoginData;
    }

    public JsonNode getCopyFormatData() {
        return copyFormatData;
    }

    public void setCopyFormatData(JsonNode copyFormatData) {
        this.copyFormatData = copyFormatData;
    }

    public Boolean getShowGetEmailCodeButton() {
        return showGetEmailCodeButton;
    }

    public void setShowGetEmailCodeButton(Boolean showGetEmailCodeButton) {
        this.showGetEmailCodeButton = showGetEmailCodeButton;
    }

    public JsonNode getGetEmailCodeDisplayLogin() {
        return getEmailCodeDisplayLogin;
    }

    public void setGetEmailCodeDisplayLogin(JsonNode getEmailCodeDisplayLogin) {
        this.getEmailCodeDisplayLogin = getEmailCodeDisplayLogin;
    }

    public JsonNode getBuyer() {
        return buyer;
    }

    public void setBuyer(JsonNode buyer) {
        this.buyer = buyer;
    }

    public Boolean getIsPersonalAccount() {
        return isPersonalAccount;
    }

    public void setIsPersonalAccount(Boolean isPersonalAccount) {
        this.isPersonalAccount = isPersonalAccount;
    }

    public Long getRubPrice() {
        return rubPrice;
    }

    public void setRubPrice(Long rubPrice) {
        this.rubPrice = rubPrice;
    }

    public String getPriceCurrency() {
        return priceCurrency;
    }

    public void setPriceCurrency(String priceCurrency) {
        this.priceCurrency = priceCurrency;
    }

    public String getPriceWithSellerFeeLabel() {
        return priceWithSellerFeeLabel;
    }

    public void setPriceWithSellerFeeLabel(String priceWithSellerFeeLabel) {
        this.priceWithSellerFeeLabel = priceWithSellerFeeLabel;
    }

    public Boolean getCanValidateAccount() {
        return canValidateAccount;
    }

    public void setCanValidateAccount(Boolean canValidateAccount) {
        this.canValidateAccount = canValidateAccount;
    }

    public Boolean getCanResellItemAfterPurchase() {
        return canResellItemAfterPurchase;
    }

    public void setCanResellItemAfterPurchase(Boolean canResellItemAfterPurchase) {
        this.canResellItemAfterPurchase = canResellItemAfterPurchase;
    }

    public Boolean getIsSmallExf() {
        return isSmallExf;
    }

    public void setIsSmallExf(Boolean isSmallExf) {
        this.isSmallExf = isSmallExf;
    }

    public Long getAccountLastActivity() {
        return accountLastActivity;
    }

    public void setAccountLastActivity(Long accountLastActivity) {
        this.accountLastActivity = accountLastActivity;
    }

    public Boolean getCanViewAccountLink() {
        return canViewAccountLink;
    }

    public void setCanViewAccountLink(Boolean canViewAccountLink) {
        this.canViewAccountLink = canViewAccountLink;
    }

    public java.util.List<JsonNode> getAccountLinks() {
        return accountLinks;
    }

    public void setAccountLinks(java.util.List<JsonNode> accountLinks) {
        this.accountLinks = accountLinks;
    }

    public String getAccountLink() {
        return accountLink;
    }

    public void setAccountLink(String accountLink) {
        this.accountLink = accountLink;
    }

    public java.util.List<String> getImagePreviewLinks() {
        return imagePreviewLinks;
    }

    public void setImagePreviewLinks(java.util.List<String> imagePreviewLinks) {
        this.imagePreviewLinks = imagePreviewLinks;
    }

    public Boolean getCanChangePassword() {
        return canChangePassword;
    }

    public void setCanChangePassword(Boolean canChangePassword) {
        this.canChangePassword = canChangePassword;
    }

    public Boolean getCanChangeEmailPassword() {
        return canChangeEmailPassword;
    }

    public void setCanChangeEmailPassword(Boolean canChangeEmailPassword) {
        this.canChangeEmailPassword = canChangeEmailPassword;
    }

    public Boolean getUniqueKeyExists() {
        return uniqueKeyExists;
    }

    public void setUniqueKeyExists(Boolean uniqueKeyExists) {
        this.uniqueKeyExists = uniqueKeyExists;
    }

    public String getItemOriginPhrase() {
        return itemOriginPhrase;
    }

    public void setItemOriginPhrase(String itemOriginPhrase) {
        this.itemOriginPhrase = itemOriginPhrase;
    }

    public Boolean getVisitorIsAuthor() {
        return visitorIsAuthor;
    }

    public void setVisitorIsAuthor(Boolean visitorIsAuthor) {
        this.visitorIsAuthor = visitorIsAuthor;
    }

    public Boolean getCanAskDiscount() {
        return canAskDiscount;
    }

    public void setCanAskDiscount(Boolean canAskDiscount) {
        this.canAskDiscount = canAskDiscount;
    }

    public JsonNode getTags() {
        return tags;
    }

    public void setTags(JsonNode tags) {
        this.tags = tags;
    }

    public JsonNode getCustomFields() {
        return customFields;
    }

    public void setCustomFields(JsonNode customFields) {
        this.customFields = customFields;
    }

    public java.util.List<JsonNode> getExternalAuth() {
        return externalAuth;
    }

    public void setExternalAuth(java.util.List<JsonNode> externalAuth) {
        this.externalAuth = externalAuth;
    }

    public Boolean getIsTrusted() {
        return isTrusted;
    }

    public void setIsTrusted(Boolean isTrusted) {
        this.isTrusted = isTrusted;
    }

    public Boolean getIsBirthdayToday() {
        return isBirthdayToday;
    }

    public void setIsBirthdayToday(Boolean isBirthdayToday) {
        this.isBirthdayToday = isBirthdayToday;
    }

    public Boolean getIsIgnored() {
        return isIgnored;
    }

    public void setIsIgnored(Boolean isIgnored) {
        this.isIgnored = isIgnored;
    }

    public Long getDeposit() {
        return deposit;
    }

    public void setDeposit(Long deposit) {
        this.deposit = deposit;
    }

    public java.util.List<JsonNode> getExtraPrices() {
        return extraPrices;
    }

    public void setExtraPrices(java.util.List<JsonNode> extraPrices) {
        this.extraPrices = extraPrices;
    }

    public Boolean getCanViewAccountLoginAndTempEmail() {
        return canViewAccountLoginAndTempEmail;
    }

    public void setCanViewAccountLoginAndTempEmail(Boolean canViewAccountLoginAndTempEmail) {
        this.canViewAccountLoginAndTempEmail = canViewAccountLoginAndTempEmail;
    }

    public JsonNode getBumpSettings() {
        return bumpSettings;
    }

    public void setBumpSettings(JsonNode bumpSettings) {
        this.bumpSettings = bumpSettings;
    }

    public Boolean getCanCheckGuarantee() {
        return canCheckGuarantee;
    }

    public void setCanCheckGuarantee(Boolean canCheckGuarantee) {
        this.canCheckGuarantee = canCheckGuarantee;
    }

    public Boolean getCanShareItem() {
        return canShareItem;
    }

    public void setCanShareItem(Boolean canShareItem) {
        this.canShareItem = canShareItem;
    }

    public Boolean getCanCheckAiPrice() {
        return canCheckAiPrice;
    }

    public void setCanCheckAiPrice(Boolean canCheckAiPrice) {
        this.canCheckAiPrice = canCheckAiPrice;
    }

    public Long getAiPrice() {
        return aiPrice;
    }

    public void setAiPrice(Long aiPrice) {
        this.aiPrice = aiPrice;
    }

    public Long getAiPriceCheckDate() {
        return aiPriceCheckDate;
    }

    public void setAiPriceCheckDate(Long aiPriceCheckDate) {
        this.aiPriceCheckDate = aiPriceCheckDate;
    }

    public Boolean getNeedToRequireVideoToViewLoginData() {
        return needToRequireVideoToViewLoginData;
    }

    public void setNeedToRequireVideoToViewLoginData(Boolean needToRequireVideoToViewLoginData) {
        this.needToRequireVideoToViewLoginData = needToRequireVideoToViewLoginData;
    }

    public Boolean getCanCheckAutoBuyPrice() {
        return canCheckAutoBuyPrice;
    }

    public void setCanCheckAutoBuyPrice(Boolean canCheckAutoBuyPrice) {
        this.canCheckAutoBuyPrice = canCheckAutoBuyPrice;
    }

    public Long getAutoBuyPrice() {
        return autoBuyPrice;
    }

    public void setAutoBuyPrice(Long autoBuyPrice) {
        this.autoBuyPrice = autoBuyPrice;
    }

    public Long getAutoBuyPriceCheckDate() {
        return autoBuyPriceCheckDate;
    }

    public void setAutoBuyPriceCheckDate(Long autoBuyPriceCheckDate) {
        this.autoBuyPriceCheckDate = autoBuyPriceCheckDate;
    }

    public String getDescriptionHtml() {
        return descriptionHtml;
    }

    public void setDescriptionHtml(String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
    }

    public String getDescriptionEnHtml() {
        return descriptionEnHtml;
    }

    public void setDescriptionEnHtml(String descriptionEnHtml) {
        this.descriptionEnHtml = descriptionEnHtml;
    }

    public String getDescriptionPlain() {
        return descriptionPlain;
    }

    public void setDescriptionPlain(String descriptionPlain) {
        this.descriptionPlain = descriptionPlain;
    }

    public String getDescriptionEnPlain() {
        return descriptionEnPlain;
    }

    public void setDescriptionEnPlain(String descriptionEnPlain) {
        this.descriptionEnPlain = descriptionEnPlain;
    }

    public JsonNode getSeller() {
        return seller;
    }

    public void setSeller(JsonNode seller) {
        this.seller = seller;
    }

    @Override
    public String toString() {
        return "Item{" +
            "itemId=" + itemId +
            ", itemState=" + itemState +
            ", categoryId=" + categoryId +
            ", publishedDate=" + publishedDate +
            ", title=" + title +
            ", description=" + description +
            ", price=" + price +
            ", updateStatDate=" + updateStatDate +
            ", refreshedDate=" + refreshedDate +
            ", editDate=" + editDate +
            ", pendingDeletionDate=" + pendingDeletionDate +
            ", login=" + login +
            ", tempEmail=" + tempEmail +
            ", viewCount=" + viewCount +
            ", isSticky=" + isSticky +
            ", information=" + information +
            ", itemOrigin=" + itemOrigin +
            ", extendedGuarantee=" + extendedGuarantee +
            ", nsb=" + nsb +
            ", allowAskDiscount=" + allowAskDiscount +
            ", titleEn=" + titleEn +
            ", descriptionEn=" + descriptionEn +
            ", informationEn=" + informationEn +
            ", emailType=" + emailType +
            ", emailProvider=" + emailProvider +
            ", itemDomain=" + itemDomain +
            ", resaleItemOrigin=" + resaleItemOrigin +
            ", noteText=" + noteText +
            ", contentType=" + contentType +
            ", contentId=" + contentId +
            ", deleteDate=" + deleteDate +
            ", deleteUserId=" + deleteUserId +
            ", deleteUsername=" + deleteUsername +
            ", deleteReason=" + deleteReason +
            ", userAllowAskDiscount=" + userAllowAskDiscount +
            ", maxDiscountPercent=" + maxDiscountPercent +
            ", marketCustomTitle=" + marketCustomTitle +
            ", feedbackData=" + feedbackData +
            ", buyerDisplayIconGroupId=" + buyerDisplayIconGroupId +
            ", buyerUniqBanner=" + buyerUniqBanner +
            ", buyerAvatarDate=" + buyerAvatarDate +
            ", buyerUserGroupId=" + buyerUserGroupId +
            ", isFave=" + isFave +
            ", inCart=" + inCart +
            ", cartPrice=" + cartPrice +
            ", canResellItem=" + canResellItem +
            ", priceWithSellerFee=" + priceWithSellerFee +
            ", guarantee=" + guarantee +
            ", canViewLoginData=" + canViewLoginData +
            ", canUpdateItemStats=" + canUpdateItemStats +
            ", canReportItem=" + canReportItem +
            ", canViewItemViews=" + canViewItemViews +
            ", loginData=" + loginData +
            ", canViewEmailLoginData=" + canViewEmailLoginData +
            ", copyFormatData=" + copyFormatData +
            ", showGetEmailCodeButton=" + showGetEmailCodeButton +
            ", getEmailCodeDisplayLogin=" + getEmailCodeDisplayLogin +
            ", buyer=" + buyer +
            ", isPersonalAccount=" + isPersonalAccount +
            ", rubPrice=" + rubPrice +
            ", priceCurrency=" + priceCurrency +
            ", priceWithSellerFeeLabel=" + priceWithSellerFeeLabel +
            ", canValidateAccount=" + canValidateAccount +
            ", canResellItemAfterPurchase=" + canResellItemAfterPurchase +
            ", isSmallExf=" + isSmallExf +
            ", accountLastActivity=" + accountLastActivity +
            ", canViewAccountLink=" + canViewAccountLink +
            ", accountLinks=" + accountLinks +
            ", accountLink=" + accountLink +
            ", imagePreviewLinks=" + imagePreviewLinks +
            ", canChangePassword=" + canChangePassword +
            ", canChangeEmailPassword=" + canChangeEmailPassword +
            ", uniqueKeyExists=" + uniqueKeyExists +
            ", itemOriginPhrase=" + itemOriginPhrase +
            ", visitorIsAuthor=" + visitorIsAuthor +
            ", canAskDiscount=" + canAskDiscount +
            ", tags=" + tags +
            ", customFields=" + customFields +
            ", externalAuth=" + externalAuth +
            ", isTrusted=" + isTrusted +
            ", isBirthdayToday=" + isBirthdayToday +
            ", isIgnored=" + isIgnored +
            ", deposit=" + deposit +
            ", extraPrices=" + extraPrices +
            ", canViewAccountLoginAndTempEmail=" + canViewAccountLoginAndTempEmail +
            ", bumpSettings=" + bumpSettings +
            ", canCheckGuarantee=" + canCheckGuarantee +
            ", canShareItem=" + canShareItem +
            ", canCheckAiPrice=" + canCheckAiPrice +
            ", aiPrice=" + aiPrice +
            ", aiPriceCheckDate=" + aiPriceCheckDate +
            ", needToRequireVideoToViewLoginData=" + needToRequireVideoToViewLoginData +
            ", canCheckAutoBuyPrice=" + canCheckAutoBuyPrice +
            ", autoBuyPrice=" + autoBuyPrice +
            ", autoBuyPriceCheckDate=" + autoBuyPriceCheckDate +
            ", descriptionHtml=" + descriptionHtml +
            ", descriptionEnHtml=" + descriptionEnHtml +
            ", descriptionPlain=" + descriptionPlain +
            ", descriptionEnPlain=" + descriptionEnPlain +
            ", seller=" + seller +
            "}";
    }
}

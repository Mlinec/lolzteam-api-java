package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemFromList {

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

    @JsonProperty("view_count")
    private Long viewCount;

    @JsonProperty("is_sticky")
    private Long isSticky;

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

    @JsonProperty("item_domain")
    private String itemDomain;

    @JsonProperty("resale_item_origin")
    private String resaleItemOrigin;

    @JsonProperty("isIgnored")
    private Long isIgnored;

    @JsonProperty("guarantee")
    private Boolean guarantee;

    @JsonProperty("canViewLoginData")
    private Boolean canViewLoginData;

    @JsonProperty("canUpdateItemStats")
    private Boolean canUpdateItemStats;

    @JsonProperty("canViewEmailLoginData")
    private Boolean canViewEmailLoginData;

    @JsonProperty("showGetEmailCodeButton")
    private Boolean showGetEmailCodeButton;

    @JsonProperty("canOpenItem")
    private Boolean canOpenItem;

    @JsonProperty("canCloseItem")
    private Boolean canCloseItem;

    @JsonProperty("canEditItem")
    private Boolean canEditItem;

    @JsonProperty("canDeleteItem")
    private Boolean canDeleteItem;

    @JsonProperty("canStickItem")
    private Boolean canStickItem;

    @JsonProperty("canUnstickItem")
    private Boolean canUnstickItem;

    @JsonProperty("bumpSettings")
    private JsonNode bumpSettings;

    @JsonProperty("canBumpItem")
    private Boolean canBumpItem;

    @JsonProperty("canBuyItem")
    private Boolean canBuyItem;

    @JsonProperty("rub_price")
    private Long rubPrice;

    @JsonProperty("price_currency")
    private String priceCurrency;

    @JsonProperty("canValidateAccount")
    private Boolean canValidateAccount;

    @JsonProperty("canResellItemAfterPurchase")
    private Boolean canResellItemAfterPurchase;

    @JsonProperty("canViewAccountLink")
    private Boolean canViewAccountLink;

    @JsonProperty("itemOriginPhrase")
    private String itemOriginPhrase;

    @JsonProperty("tags")
    private java.util.List<String> tags;

    @JsonProperty("note_text")
    private String noteText;

    @JsonProperty("description_html")
    private String descriptionHtml;

    @JsonProperty("description_html_en")
    private String descriptionHtmlEn;

    @JsonProperty("seller")
    private JsonNode seller;

    public ItemFromList() {}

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

    public Long getIsIgnored() {
        return isIgnored;
    }

    public void setIsIgnored(Long isIgnored) {
        this.isIgnored = isIgnored;
    }

    public Boolean getGuarantee() {
        return guarantee;
    }

    public void setGuarantee(Boolean guarantee) {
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

    public Boolean getCanViewEmailLoginData() {
        return canViewEmailLoginData;
    }

    public void setCanViewEmailLoginData(Boolean canViewEmailLoginData) {
        this.canViewEmailLoginData = canViewEmailLoginData;
    }

    public Boolean getShowGetEmailCodeButton() {
        return showGetEmailCodeButton;
    }

    public void setShowGetEmailCodeButton(Boolean showGetEmailCodeButton) {
        this.showGetEmailCodeButton = showGetEmailCodeButton;
    }

    public Boolean getCanOpenItem() {
        return canOpenItem;
    }

    public void setCanOpenItem(Boolean canOpenItem) {
        this.canOpenItem = canOpenItem;
    }

    public Boolean getCanCloseItem() {
        return canCloseItem;
    }

    public void setCanCloseItem(Boolean canCloseItem) {
        this.canCloseItem = canCloseItem;
    }

    public Boolean getCanEditItem() {
        return canEditItem;
    }

    public void setCanEditItem(Boolean canEditItem) {
        this.canEditItem = canEditItem;
    }

    public Boolean getCanDeleteItem() {
        return canDeleteItem;
    }

    public void setCanDeleteItem(Boolean canDeleteItem) {
        this.canDeleteItem = canDeleteItem;
    }

    public Boolean getCanStickItem() {
        return canStickItem;
    }

    public void setCanStickItem(Boolean canStickItem) {
        this.canStickItem = canStickItem;
    }

    public Boolean getCanUnstickItem() {
        return canUnstickItem;
    }

    public void setCanUnstickItem(Boolean canUnstickItem) {
        this.canUnstickItem = canUnstickItem;
    }

    public JsonNode getBumpSettings() {
        return bumpSettings;
    }

    public void setBumpSettings(JsonNode bumpSettings) {
        this.bumpSettings = bumpSettings;
    }

    public Boolean getCanBumpItem() {
        return canBumpItem;
    }

    public void setCanBumpItem(Boolean canBumpItem) {
        this.canBumpItem = canBumpItem;
    }

    public Boolean getCanBuyItem() {
        return canBuyItem;
    }

    public void setCanBuyItem(Boolean canBuyItem) {
        this.canBuyItem = canBuyItem;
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

    public Boolean getCanViewAccountLink() {
        return canViewAccountLink;
    }

    public void setCanViewAccountLink(Boolean canViewAccountLink) {
        this.canViewAccountLink = canViewAccountLink;
    }

    public String getItemOriginPhrase() {
        return itemOriginPhrase;
    }

    public void setItemOriginPhrase(String itemOriginPhrase) {
        this.itemOriginPhrase = itemOriginPhrase;
    }

    public java.util.List<String> getTags() {
        return tags;
    }

    public void setTags(java.util.List<String> tags) {
        this.tags = tags;
    }

    public String getNoteText() {
        return noteText;
    }

    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }

    public String getDescriptionHtml() {
        return descriptionHtml;
    }

    public void setDescriptionHtml(String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
    }

    public String getDescriptionHtmlEn() {
        return descriptionHtmlEn;
    }

    public void setDescriptionHtmlEn(String descriptionHtmlEn) {
        this.descriptionHtmlEn = descriptionHtmlEn;
    }

    public JsonNode getSeller() {
        return seller;
    }

    public void setSeller(JsonNode seller) {
        this.seller = seller;
    }

    @Override
    public String toString() {
        return "ItemFromList{" +
            "itemId=" + itemId +
            ", itemState=" + itemState +
            ", categoryId=" + categoryId +
            ", publishedDate=" + publishedDate +
            ", title=" + title +
            ", description=" + description +
            ", price=" + price +
            ", updateStatDate=" + updateStatDate +
            ", refreshedDate=" + refreshedDate +
            ", viewCount=" + viewCount +
            ", isSticky=" + isSticky +
            ", itemOrigin=" + itemOrigin +
            ", extendedGuarantee=" + extendedGuarantee +
            ", nsb=" + nsb +
            ", allowAskDiscount=" + allowAskDiscount +
            ", titleEn=" + titleEn +
            ", descriptionEn=" + descriptionEn +
            ", itemDomain=" + itemDomain +
            ", resaleItemOrigin=" + resaleItemOrigin +
            ", isIgnored=" + isIgnored +
            ", guarantee=" + guarantee +
            ", canViewLoginData=" + canViewLoginData +
            ", canUpdateItemStats=" + canUpdateItemStats +
            ", canViewEmailLoginData=" + canViewEmailLoginData +
            ", showGetEmailCodeButton=" + showGetEmailCodeButton +
            ", canOpenItem=" + canOpenItem +
            ", canCloseItem=" + canCloseItem +
            ", canEditItem=" + canEditItem +
            ", canDeleteItem=" + canDeleteItem +
            ", canStickItem=" + canStickItem +
            ", canUnstickItem=" + canUnstickItem +
            ", bumpSettings=" + bumpSettings +
            ", canBumpItem=" + canBumpItem +
            ", canBuyItem=" + canBuyItem +
            ", rubPrice=" + rubPrice +
            ", priceCurrency=" + priceCurrency +
            ", canValidateAccount=" + canValidateAccount +
            ", canResellItemAfterPurchase=" + canResellItemAfterPurchase +
            ", canViewAccountLink=" + canViewAccountLink +
            ", itemOriginPhrase=" + itemOriginPhrase +
            ", tags=" + tags +
            ", noteText=" + noteText +
            ", descriptionHtml=" + descriptionHtml +
            ", descriptionHtmlEn=" + descriptionHtmlEn +
            ", seller=" + seller +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingGetResponse {

    @JsonProperty("item")
    private Item item;

    @JsonProperty("canStickItem")
    private Boolean canStickItem;

    @JsonProperty("canUnstickItem")
    private Boolean canUnstickItem;

    @JsonProperty("canBuyItem")
    private Boolean canBuyItem;

    @JsonProperty("cannotBuyItemError")
    private String cannotBuyItemError;

    @JsonProperty("canCloseItem")
    private Boolean canCloseItem;

    @JsonProperty("canOpenItem")
    private Boolean canOpenItem;

    @JsonProperty("canReportItem")
    private Boolean canReportItem;

    @JsonProperty("canEditItem")
    private Boolean canEditItem;

    @JsonProperty("canDeleteItem")
    private Boolean canDeleteItem;

    @JsonProperty("canCancelConfirmedBuy")
    private Boolean canCancelConfirmedBuy;

    @JsonProperty("canViewItemHistory")
    private Boolean canViewItemHistory;

    @JsonProperty("faveCount")
    private Boolean faveCount;

    @JsonProperty("isVisibleItem")
    private Boolean isVisibleItem;

    @JsonProperty("canViewLoginData")
    private Boolean canViewLoginData;

    @JsonProperty("showToFavouritesButton")
    private Boolean showToFavouritesButton;

    @JsonProperty("itemLink")
    private String itemLink;

    @JsonProperty("canChangeOwner")
    private Boolean canChangeOwner;

    @JsonProperty("sameItemsIds")
    private java.util.List<Long> sameItemsIds;

    @JsonProperty("sameItemsCount")
    private Long sameItemsCount;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ManagingGetResponse() {}

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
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

    public Boolean getCanBuyItem() {
        return canBuyItem;
    }

    public void setCanBuyItem(Boolean canBuyItem) {
        this.canBuyItem = canBuyItem;
    }

    public String getCannotBuyItemError() {
        return cannotBuyItemError;
    }

    public void setCannotBuyItemError(String cannotBuyItemError) {
        this.cannotBuyItemError = cannotBuyItemError;
    }

    public Boolean getCanCloseItem() {
        return canCloseItem;
    }

    public void setCanCloseItem(Boolean canCloseItem) {
        this.canCloseItem = canCloseItem;
    }

    public Boolean getCanOpenItem() {
        return canOpenItem;
    }

    public void setCanOpenItem(Boolean canOpenItem) {
        this.canOpenItem = canOpenItem;
    }

    public Boolean getCanReportItem() {
        return canReportItem;
    }

    public void setCanReportItem(Boolean canReportItem) {
        this.canReportItem = canReportItem;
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

    public Boolean getCanCancelConfirmedBuy() {
        return canCancelConfirmedBuy;
    }

    public void setCanCancelConfirmedBuy(Boolean canCancelConfirmedBuy) {
        this.canCancelConfirmedBuy = canCancelConfirmedBuy;
    }

    public Boolean getCanViewItemHistory() {
        return canViewItemHistory;
    }

    public void setCanViewItemHistory(Boolean canViewItemHistory) {
        this.canViewItemHistory = canViewItemHistory;
    }

    public Boolean getFaveCount() {
        return faveCount;
    }

    public void setFaveCount(Boolean faveCount) {
        this.faveCount = faveCount;
    }

    public Boolean getIsVisibleItem() {
        return isVisibleItem;
    }

    public void setIsVisibleItem(Boolean isVisibleItem) {
        this.isVisibleItem = isVisibleItem;
    }

    public Boolean getCanViewLoginData() {
        return canViewLoginData;
    }

    public void setCanViewLoginData(Boolean canViewLoginData) {
        this.canViewLoginData = canViewLoginData;
    }

    public Boolean getShowToFavouritesButton() {
        return showToFavouritesButton;
    }

    public void setShowToFavouritesButton(Boolean showToFavouritesButton) {
        this.showToFavouritesButton = showToFavouritesButton;
    }

    public String getItemLink() {
        return itemLink;
    }

    public void setItemLink(String itemLink) {
        this.itemLink = itemLink;
    }

    public Boolean getCanChangeOwner() {
        return canChangeOwner;
    }

    public void setCanChangeOwner(Boolean canChangeOwner) {
        this.canChangeOwner = canChangeOwner;
    }

    public java.util.List<Long> getSameItemsIds() {
        return sameItemsIds;
    }

    public void setSameItemsIds(java.util.List<Long> sameItemsIds) {
        this.sameItemsIds = sameItemsIds;
    }

    public Long getSameItemsCount() {
        return sameItemsCount;
    }

    public void setSameItemsCount(Long sameItemsCount) {
        this.sameItemsCount = sameItemsCount;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ManagingGetResponse{" +
            "item=" + item +
            ", canStickItem=" + canStickItem +
            ", canUnstickItem=" + canUnstickItem +
            ", canBuyItem=" + canBuyItem +
            ", cannotBuyItemError=" + cannotBuyItemError +
            ", canCloseItem=" + canCloseItem +
            ", canOpenItem=" + canOpenItem +
            ", canReportItem=" + canReportItem +
            ", canEditItem=" + canEditItem +
            ", canDeleteItem=" + canDeleteItem +
            ", canCancelConfirmedBuy=" + canCancelConfirmedBuy +
            ", canViewItemHistory=" + canViewItemHistory +
            ", faveCount=" + faveCount +
            ", isVisibleItem=" + isVisibleItem +
            ", canViewLoginData=" + canViewLoginData +
            ", showToFavouritesButton=" + showToFavouritesButton +
            ", itemLink=" + itemLink +
            ", canChangeOwner=" + canChangeOwner +
            ", sameItemsIds=" + sameItemsIds +
            ", sameItemsCount=" + sameItemsCount +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

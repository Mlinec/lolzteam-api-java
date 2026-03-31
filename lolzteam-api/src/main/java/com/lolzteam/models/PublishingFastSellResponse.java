package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PublishingFastSellResponse {

    @JsonProperty("item")
    private Item item;

    @JsonProperty("itemLink")
    private String itemLink;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public PublishingFastSellResponse() {}

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public String getItemLink() {
        return itemLink;
    }

    public void setItemLink(String itemLink) {
        this.itemLink = itemLink;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "PublishingFastSellResponse{" +
            "item=" + item +
            ", itemLink=" + itemLink +
            ", systemInfo=" + systemInfo +
            "}";
    }
}

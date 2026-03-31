package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingTelegramCodeResponse {

    @JsonProperty("item")
    private Item item;

    @JsonProperty("codes")
    private JsonNode codes;

    public ManagingTelegramCodeResponse() {}

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public JsonNode getCodes() {
        return codes;
    }

    public void setCodes(JsonNode codes) {
        this.codes = codes;
    }

    @Override
    public String toString() {
        return "ManagingTelegramCodeResponse{" +
            "item=" + item +
            ", codes=" + codes +
            "}";
    }
}

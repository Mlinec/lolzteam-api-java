package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConfirmationCode {

    @JsonProperty("item")
    private Item item;

    @JsonProperty("codeData")
    private JsonNode codeData;

    public ConfirmationCode() {}

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public JsonNode getCodeData() {
        return codeData;
    }

    public void setCodeData(JsonNode codeData) {
        this.codeData = codeData;
    }

    @Override
    public String toString() {
        return "ConfirmationCode{" +
            "item=" + item +
            ", codeData=" + codeData +
            "}";
    }
}

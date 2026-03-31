package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManagingTempEmailPasswordResponse {

    @JsonProperty("item")
    private JsonNode item;

    public ManagingTempEmailPasswordResponse() {}

    public JsonNode getItem() {
        return item;
    }

    public void setItem(JsonNode item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "ManagingTempEmailPasswordResponse{" +
            "item=" + item +
            "}";
    }
}

package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Discount {

    @JsonProperty("category_id")
    private Long categoryId;

    @JsonProperty("discount_id")
    private Long discountId;

    @JsonProperty("discount_percent")
    private Long discountPercent;

    @JsonProperty("discount_user_id")
    private Long discountUserId;

    @JsonProperty("max_price")
    private Long maxPrice;

    @JsonProperty("min_price")
    private Long minPrice;

    @JsonProperty("user_id")
    private Long userId;

    public Discount() {}

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getDiscountId() {
        return discountId;
    }

    public void setDiscountId(Long discountId) {
        this.discountId = discountId;
    }

    public Long getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Long discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Long getDiscountUserId() {
        return discountUserId;
    }

    public void setDiscountUserId(Long discountUserId) {
        this.discountUserId = discountUserId;
    }

    public Long getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(Long maxPrice) {
        this.maxPrice = maxPrice;
    }

    public Long getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(Long minPrice) {
        this.minPrice = minPrice;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Discount{" +
            "categoryId=" + categoryId +
            ", discountId=" + discountId +
            ", discountPercent=" + discountPercent +
            ", discountUserId=" + discountUserId +
            ", maxPrice=" + maxPrice +
            ", minPrice=" + minPrice +
            ", userId=" + userId +
            "}";
    }
}

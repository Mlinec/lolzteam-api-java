package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OAuthTokenResponse {

    /** The access token issued by the authorization server */
    @JsonProperty("access_token")
    private String accessToken;

    /** The type of the token */
    @JsonProperty("token_type")
    private String tokenType;

    /** The lifetime in seconds of the access token */
    @JsonProperty("expires_in")
    private Long expiresIn;

    /** The refresh token, which can be used to obtain new access tokens */
    @JsonProperty("refresh_token")
    private String refreshToken;

    /** The scope of the access token */
    @JsonProperty("scope")
    private String scope;

    public OAuthTokenResponse() {}

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    @Override
    public String toString() {
        return "OAuthTokenResponse{" +
            "accessToken=" + accessToken +
            ", tokenType=" + tokenType +
            ", expiresIn=" + expiresIn +
            ", refreshToken=" + refreshToken +
            ", scope=" + scope +
            "}";
    }
}

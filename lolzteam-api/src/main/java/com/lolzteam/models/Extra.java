package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Extra {

    /** Proxy line format ip:port:user:pass (prioritize over proxy_id parameter). */
    @JsonProperty("proxy")
    private String proxy;

    /** If set, the item will be closed **item_state = closed**. */
    @JsonProperty("close_item")
    private Boolean closeItem;

    /** Region. Required if you want to upload WoT account. Optional if you want to upload miHoYo or Riot account. */
    @JsonProperty("region")
    private String region;

    /** Service. Required if you want to upload VPN, Cinema account or gift. */
    @JsonProperty("service")
    private String service;

    /** Supercell system. Required if you want to upload Supercell account. */
    @JsonProperty("system")
    private String system;

    /** Code from email (in case of problems). Optional if you want to upload Supercell account. */
    @JsonProperty("confirmationCode")
    private String confirmationCode;

    /** Cookies. Required if you want to upload Fortnite, Epic Games, Social Club, Instagram or TikTok account. */
    @JsonProperty("cookies")
    private String cookies;

    /** Login without cookies. Optional if you want to upload Instagram account. */
    @JsonProperty("login_without_cookies")
    private Boolean loginWithoutCookies;

    /** Cookie login. Optional. Used only if you want to upload TikTok account. */
    @JsonProperty("cookie_login")
    private Boolean cookieLogin;

    /** Steam mafile. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("mfa_file")
    private String mfaFile;

    /** Dota 2 MMR. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("dota2_mmr")
    private Long dota2Mmr;

    /** EA Games. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("ea_games")
    private Boolean eaGames;

    /** Uplay Games. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("uplay_games")
    private Boolean uplayGames;

    /** The quarry. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("the_quarry")
    private Boolean theQuarry;

    /** Warframe. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("warframe")
    private Boolean warframe;

    /** Ark. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("ark")
    private Boolean ark;

    /** Ark Ascended. Optional. Used only if you want to upload Steam account. */
    @JsonProperty("ark_ascended")
    private Boolean arkAscended;

    /** Genshin Impact Primogems count. Optional. Used only if you want to upload miHoYo account. */
    @JsonProperty("genshin_currency")
    private Long genshinCurrency;

    /** Honkai Star Rail Stellar Jade count. Optional. Used only if you want to upload miHoYo account. */
    @JsonProperty("honkai_currency")
    private Long honkaiCurrency;

    /** Zenless Zone Zero Polychrome count. Optional. Used only if you want to upload miHoYo account. */
    @JsonProperty("zenless_currency")
    private Long zenlessCurrency;

    /** Telegram 2FA Password. Optional. Used only if you want to upload Telegram account. */
    @JsonProperty("password")
    private String password;

    /** Telegram client. Optional. Used only if you want to upload Telegram account. */
    @JsonProperty("telegramClient")
    private String telegramClient;

    /** Contents of session.json file. Optional. Used only if you want to upload Telegram account. */
    @JsonProperty("telegramJson")
    private String telegramJson;

    /** Check channels. Optional. Used only if you want to upload Telegram account. */
    @JsonProperty("checkChannels")
    private Boolean checkChannels;

    /** Check spam. Optional. Used only if you want to upload Telegram account. */
    @JsonProperty("checkSpam")
    private Boolean checkSpam;

    /** Check ban on Hypixel. Optional. Used only if you want to upload Minecraft account. */
    @JsonProperty("checkHypixelBan")
    private Boolean checkHypixelBan;

    public Extra() {}

    public String getProxy() {
        return proxy;
    }

    public void setProxy(String proxy) {
        this.proxy = proxy;
    }

    public Boolean getCloseItem() {
        return closeItem;
    }

    public void setCloseItem(Boolean closeItem) {
        this.closeItem = closeItem;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getConfirmationCode() {
        return confirmationCode;
    }

    public void setConfirmationCode(String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }

    public String getCookies() {
        return cookies;
    }

    public void setCookies(String cookies) {
        this.cookies = cookies;
    }

    public Boolean getLoginWithoutCookies() {
        return loginWithoutCookies;
    }

    public void setLoginWithoutCookies(Boolean loginWithoutCookies) {
        this.loginWithoutCookies = loginWithoutCookies;
    }

    public Boolean getCookieLogin() {
        return cookieLogin;
    }

    public void setCookieLogin(Boolean cookieLogin) {
        this.cookieLogin = cookieLogin;
    }

    public String getMfaFile() {
        return mfaFile;
    }

    public void setMfaFile(String mfaFile) {
        this.mfaFile = mfaFile;
    }

    public Long getDota2Mmr() {
        return dota2Mmr;
    }

    public void setDota2Mmr(Long dota2Mmr) {
        this.dota2Mmr = dota2Mmr;
    }

    public Boolean getEaGames() {
        return eaGames;
    }

    public void setEaGames(Boolean eaGames) {
        this.eaGames = eaGames;
    }

    public Boolean getUplayGames() {
        return uplayGames;
    }

    public void setUplayGames(Boolean uplayGames) {
        this.uplayGames = uplayGames;
    }

    public Boolean getTheQuarry() {
        return theQuarry;
    }

    public void setTheQuarry(Boolean theQuarry) {
        this.theQuarry = theQuarry;
    }

    public Boolean getWarframe() {
        return warframe;
    }

    public void setWarframe(Boolean warframe) {
        this.warframe = warframe;
    }

    public Boolean getArk() {
        return ark;
    }

    public void setArk(Boolean ark) {
        this.ark = ark;
    }

    public Boolean getArkAscended() {
        return arkAscended;
    }

    public void setArkAscended(Boolean arkAscended) {
        this.arkAscended = arkAscended;
    }

    public Long getGenshinCurrency() {
        return genshinCurrency;
    }

    public void setGenshinCurrency(Long genshinCurrency) {
        this.genshinCurrency = genshinCurrency;
    }

    public Long getHonkaiCurrency() {
        return honkaiCurrency;
    }

    public void setHonkaiCurrency(Long honkaiCurrency) {
        this.honkaiCurrency = honkaiCurrency;
    }

    public Long getZenlessCurrency() {
        return zenlessCurrency;
    }

    public void setZenlessCurrency(Long zenlessCurrency) {
        this.zenlessCurrency = zenlessCurrency;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTelegramClient() {
        return telegramClient;
    }

    public void setTelegramClient(String telegramClient) {
        this.telegramClient = telegramClient;
    }

    public String getTelegramJson() {
        return telegramJson;
    }

    public void setTelegramJson(String telegramJson) {
        this.telegramJson = telegramJson;
    }

    public Boolean getCheckChannels() {
        return checkChannels;
    }

    public void setCheckChannels(Boolean checkChannels) {
        this.checkChannels = checkChannels;
    }

    public Boolean getCheckSpam() {
        return checkSpam;
    }

    public void setCheckSpam(Boolean checkSpam) {
        this.checkSpam = checkSpam;
    }

    public Boolean getCheckHypixelBan() {
        return checkHypixelBan;
    }

    public void setCheckHypixelBan(Boolean checkHypixelBan) {
        this.checkHypixelBan = checkHypixelBan;
    }

    @Override
    public String toString() {
        return "Extra{" +
            "proxy=" + proxy +
            ", closeItem=" + closeItem +
            ", region=" + region +
            ", service=" + service +
            ", system=" + system +
            ", confirmationCode=" + confirmationCode +
            ", cookies=" + cookies +
            ", loginWithoutCookies=" + loginWithoutCookies +
            ", cookieLogin=" + cookieLogin +
            ", mfaFile=" + mfaFile +
            ", dota2Mmr=" + dota2Mmr +
            ", eaGames=" + eaGames +
            ", uplayGames=" + uplayGames +
            ", theQuarry=" + theQuarry +
            ", warframe=" + warframe +
            ", ark=" + ark +
            ", arkAscended=" + arkAscended +
            ", genshinCurrency=" + genshinCurrency +
            ", honkaiCurrency=" + honkaiCurrency +
            ", zenlessCurrency=" + zenlessCurrency +
            ", password=" + password +
            ", telegramClient=" + telegramClient +
            ", telegramJson=" + telegramJson +
            ", checkChannels=" + checkChannels +
            ", checkSpam=" + checkSpam +
            ", checkHypixelBan=" + checkHypixelBan +
            "}";
    }
}

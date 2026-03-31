package com.lolzteam.market;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.ApiClient;
import com.lolzteam.LolzteamException;
import com.lolzteam.models.*;
import okhttp3.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Auto-generated market API methods.
 * DO NOT EDIT — regenerate with codegen.
 */
public class MarketApi {
    private final ApiClient client;

    public MarketApi(ApiClient client) {
        this.client = client;
    }

    public ApiClient getClient() {
        return client;
    }

    // ── Payments ──

    /**
     * Create Auto Payment
     * <p>{@code POST /auto-payment}</p>
     * @param usernameReceiver Username of the payment receiver.
     * @param day Day of the month for the payment. (Use &quot;0&quot; for the last day of the month)
     * @param amount Amount to be transferred.
     * @param secretAnswer Secret answer. (optional)
     * @param currency Currency for the payment. (optional)
     * @param description Payment description. (optional)
     * @return API response as AutoPaymentsCreateResponse
     * @throws LolzteamException on API errors
     */
    public AutoPaymentsCreateResponse autoPaymentsCreate(String usernameReceiver, Long day, Double amount, String secretAnswer, JsonNode currency, String description) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (secretAnswer != null) {
            bodyMap.put("secret_answer", secretAnswer);
        }
        bodyMap.put("username_receiver", usernameReceiver);
        bodyMap.put("day", day);
        bodyMap.put("amount", amount);
        if (currency != null) {
            bodyMap.put("currency", currency);
        }
        if (description != null) {
            bodyMap.put("description", description);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/auto-payment",
            null,
            body,
            AutoPaymentsCreateResponse.class);
    }

    /**
     * Delete Auto Payment
     * <p>{@code DELETE /auto-payment}</p>
     * @param autoPaymentId Auto payment ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode autoPaymentsDelete(Long autoPaymentId) throws LolzteamException {
        return client.request(
            "delete",
            "/auto-payment",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Auto Payments
     * <p>{@code GET /auto-payments}</p>
     * @return API response as AutoPaymentsListResponse
     * @throws LolzteamException on API errors
     */
    public AutoPaymentsListResponse autoPaymentsList() throws LolzteamException {
        return client.request(
            "get",
            "/auto-payments",
            null,
            null,
            AutoPaymentsListResponse.class);
    }

    /**
     * Get List Of Balances
     * <p>{@code GET /balance/exchange}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsBalanceList() throws LolzteamException {
        return client.request(
            "get",
            "/balance/exchange",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Exchange Balance
     * <p>{@code POST /balance/exchange}</p>
     * @param fromBalance Source balance type
     * @param toBalance Target balance type
     * @param amount Amount to exchange
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsBalanceExchange(String fromBalance, String toBalance, Long amount) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("from_balance", fromBalance);
        bodyMap.put("to_balance", toBalance);
        bodyMap.put("amount", amount);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/balance/exchange",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Cancel Transfer
     * <p>{@code POST /balance/transfer/cancel}</p>
     * @param paymentId Payment id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsCancel(Long paymentId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("payment_id", paymentId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/balance/transfer/cancel",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Currency
     * <p>{@code GET /currency}</p>
     * @return API response as PaymentsCurrencyResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsCurrencyResponse paymentsCurrency() throws LolzteamException {
        return client.request(
            "get",
            "/currency",
            null,
            null,
            PaymentsCurrencyResponse.class);
    }

    /**
     * Check Transfer Fee
     * <p>{@code GET /balance/transfer/fee}</p>
     * @param amount Amount you want to send in your currency. (optional)
     * @return API response as PaymentsFeeResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsFeeResponse paymentsFee(Double amount) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (amount != null) {
            query.add(new String[]{"amount", String.valueOf(amount)});
        }
        return client.request(
            "get",
            "/balance/transfer/fee",
            query,
            null,
            PaymentsFeeResponse.class);
    }

    /**
     * Payments History
     * <p>{@code GET /user/payments}</p>
     * @param type Type of operation. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param currency Currency. (optional)
     * @param page The number of the page to display results from. (optional)
     * @param operationIdLt Id of the operation from which the result begins. (optional)
     * @param receiver Username of user, which receive money from you. (optional)
     * @param sender Username of user, which sent money to you. (optional)
     * @param isApi Returns payments that are done via API. (optional)
     * @param startDate Start date of operation (RFC 3339 date format). (optional)
     * @param endDate End date of operation (RFC 3339 date format). (optional)
     * @param wallet Wallet, which used for money payouts. (optional)
     * @param comment Comment for money transfers. (optional)
     * @param isHold Display hold operations. (optional)
     * @param showPaymentStats Display payment stats for selected period (outgoing value, incoming value). (optional)
     * @return API response as PaymentsHistoryResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsHistoryResponse paymentsHistory(String type, Long pmin, Long pmax, JsonNode currency, Long page, Long operationIdLt, String receiver, String sender, Boolean isApi, String startDate, String endDate, String wallet, String comment, Boolean isHold, Boolean showPaymentStats) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (operationIdLt != null) {
            query.add(new String[]{"operation_id_lt", String.valueOf(operationIdLt)});
        }
        if (receiver != null) {
            query.add(new String[]{"receiver", String.valueOf(receiver)});
        }
        if (sender != null) {
            query.add(new String[]{"sender", String.valueOf(sender)});
        }
        if (isApi != null) {
            query.add(new String[]{"is_api", String.valueOf(isApi)});
        }
        if (startDate != null) {
            query.add(new String[]{"startDate", String.valueOf(startDate)});
        }
        if (endDate != null) {
            query.add(new String[]{"endDate", String.valueOf(endDate)});
        }
        if (wallet != null) {
            query.add(new String[]{"wallet", String.valueOf(wallet)});
        }
        if (comment != null) {
            query.add(new String[]{"comment", String.valueOf(comment)});
        }
        if (isHold != null) {
            query.add(new String[]{"is_hold", String.valueOf(isHold)});
        }
        if (showPaymentStats != null) {
            query.add(new String[]{"show_payment_stats", String.valueOf(showPaymentStats)});
        }
        return client.request(
            "get",
            "/user/payments",
            query,
            null,
            PaymentsHistoryResponse.class);
    }

    /**
     * Create Payout
     * <p>{@code POST /balance/payout}</p>
     * @param paymentSystem
     * @param wallet
     * @param amount
     * @param currency
     * @param includeFee (optional)
     * @param extra (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsPayout(String paymentSystem, String wallet, Double amount, JsonNode currency, Boolean includeFee, JsonNode extra) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("payment_system", paymentSystem);
        bodyMap.put("wallet", wallet);
        bodyMap.put("amount", amount);
        bodyMap.put("currency", currency);
        if (includeFee != null) {
            bodyMap.put("include_fee", includeFee);
        }
        if (extra != null) {
            bodyMap.put("extra", extra);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/balance/payout",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Payout Services
     * <p>{@code GET /balance/payout/services}</p>
     * @return API response as PaymentsPayoutServicesResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsPayoutServicesResponse paymentsPayoutServices() throws LolzteamException {
        return client.request(
            "get",
            "/balance/payout/services",
            null,
            null,
            PaymentsPayoutServicesResponse.class);
    }

    /**
     * Transfer Money
     * <p>{@code POST /balance/transfer}</p>
     * @param amount Amount to send in your currency.
     * @param currency Using currency for amount.
     * @param userId User id of receiver. If **user_id** specified, **username** is not required. (optional)
     * @param username Username of receiver. If **username** specified, **user_id** is not required. (optional)
     * @param comment Transfer comment. (optional)
     * @param telegramDeal Is the deal happening on Telegram?  (optional)
     * @param telegramUsername Telegram username of the user you are dialoguing with. (optional)
     * @param transferHold Hold transfer or not. (optional)
     * @param holdLengthValue Hold length value. (optional)
     * @param holdLengthOption Hold length option. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsTransfer(Long amount, JsonNode currency, Long userId, String username, String comment, Boolean telegramDeal, String telegramUsername, Boolean transferHold, Long holdLengthValue, String holdLengthOption) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (userId != null) {
            bodyMap.put("user_id", userId);
        }
        if (username != null) {
            bodyMap.put("username", username);
        }
        bodyMap.put("amount", amount);
        bodyMap.put("currency", currency);
        if (comment != null) {
            bodyMap.put("comment", comment);
        }
        if (telegramDeal != null) {
            bodyMap.put("telegram_deal", telegramDeal);
        }
        if (telegramUsername != null) {
            bodyMap.put("telegram_username", telegramUsername);
        }
        if (transferHold != null) {
            bodyMap.put("transfer_hold", transferHold);
        }
        if (holdLengthValue != null) {
            bodyMap.put("hold_length_value", holdLengthValue);
        }
        if (holdLengthOption != null) {
            bodyMap.put("hold_length_option", holdLengthOption);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/balance/transfer",
            null,
            body,
            JsonNode.class);
    }

    // ── Batch requests ──

    /**
     * Batch
     * <p>{@code POST /batch}</p>
     * @return API response as BatchResponse
     * @throws LolzteamException on API errors
     */
    public BatchResponse batch() throws LolzteamException {
        return client.request(
            "post",
            "/batch",
            null,
            null,
            BatchResponse.class);
    }

    // ── Cart ──

    /**
     * Add Item to Cart
     * <p>{@code POST /cart}</p>
     * @param itemId
     * @return API response as CartAddResponse
     * @throws LolzteamException on API errors
     */
    public CartAddResponse cartAdd(JsonNode itemId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("item_id", itemId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/cart",
            null,
            body,
            CartAddResponse.class);
    }

    /**
     * Delete Item From Cart
     * <p>{@code DELETE /cart}</p>
     * @param itemId (optional)
     * @return API response as CartDeleteResponse
     * @throws LolzteamException on API errors
     */
    public CartDeleteResponse cartDelete(JsonNode itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/cart",
            null,
            null,
            CartDeleteResponse.class);
    }

    /**
     * Get Cart Items
     * <p>{@code GET /cart}</p>
     * @param categoryId Accounts category. (optional)
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode cartGet(JsonNode categoryId, Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (categoryId != null) {
            query.add(new String[]{"category_id", String.valueOf(categoryId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        return client.request(
            "get",
            "/cart",
            query,
            null,
            JsonNode.class);
    }

    // ── Category Search ──

    /**
     * Get Last Accounts
     * <p>{@code GET /}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryAll(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        return client.requestSearch(
            "get",
            "/",
            query,
            null,
            JsonNode.class);
    }

    /**
     * BattleNet
     * <p>{@code GET /battlenet}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param eg Guarantee type. (optional)
     * @param game List of games. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param tel Has linked mobile. (optional)
     * @param editBtag Can edit BattleTag. (optional)
     * @param changeableFn Can edit full name. (optional)
     * @param realId Real id. (optional)
     * @param parentControl Has disabled parent control. (optional)
     * @param noBans Has no bans. (optional)
     * @param balanceMin Minimum balance. (optional)
     * @param balanceMax Maximum balance. (optional)
     * @return API response as CategoryBattleNetResponse
     * @throws LolzteamException on API errors
     */
    public CategoryBattleNetResponse categoryBattleNet(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, Long eg, java.util.List<Long> game, Long daybreak, java.util.List<String> country, java.util.List<String> notCountry, String tel, JsonNode editBtag, JsonNode changeableFn, JsonNode realId, JsonNode parentControl, JsonNode noBans, Long balanceMin, Long balanceMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (eg != null) {
            query.add(new String[]{"eg", String.valueOf(eg)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (editBtag != null) {
            query.add(new String[]{"edit_btag", String.valueOf(editBtag)});
        }
        if (changeableFn != null) {
            query.add(new String[]{"changeable_fn", String.valueOf(changeableFn)});
        }
        if (realId != null) {
            query.add(new String[]{"real_id", String.valueOf(realId)});
        }
        if (parentControl != null) {
            query.add(new String[]{"parent_control", String.valueOf(parentControl)});
        }
        if (noBans != null) {
            query.add(new String[]{"no_bans", String.valueOf(noBans)});
        }
        if (balanceMin != null) {
            query.add(new String[]{"balance_min", String.valueOf(balanceMin)});
        }
        if (balanceMax != null) {
            query.add(new String[]{"balance_max", String.valueOf(balanceMax)});
        }
        return client.requestSearch(
            "get",
            "/battlenet",
            query,
            null,
            CategoryBattleNetResponse.class);
    }

    /**
     * ChatGPT
     * <p>{@code GET /chatgpt}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param subscription List of allowed subscriptions. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param autorenewal Is auto renewal enabled. (optional)
     * @param tel Has linked mobile. (optional)
     * @param transactions Has transactions. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param openaiTier List of allowed tiers. (optional)
     * @param openaiBalanceMin Minimum OpenAI credit balance. (optional)
     * @param openaiBalanceMax Maximum OpenAI credit balance. (optional)
     * @return API response as CategoryChatGPTResponse
     * @throws LolzteamException on API errors
     */
    public CategoryChatGPTResponse categoryChatGPT(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, java.util.List<String> subscription, Long subscriptionLength, String subscriptionPeriod, String autorenewal, String tel, JsonNode transactions, Long reg, String regPeriod, java.util.List<String> openaiTier, Long openaiBalanceMin, Long openaiBalanceMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (subscription != null) {
            for (Object item : subscription) {
                query.add(new String[]{"subscription[]", String.valueOf(item)});
            }
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (autorenewal != null) {
            query.add(new String[]{"autorenewal", String.valueOf(autorenewal)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (transactions != null) {
            query.add(new String[]{"transactions", String.valueOf(transactions)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (openaiTier != null) {
            for (Object item : openaiTier) {
                query.add(new String[]{"openai_tier[]", String.valueOf(item)});
            }
        }
        if (openaiBalanceMin != null) {
            query.add(new String[]{"openai_balance_min", String.valueOf(openaiBalanceMin)});
        }
        if (openaiBalanceMax != null) {
            query.add(new String[]{"openai_balance_max", String.valueOf(openaiBalanceMax)});
        }
        return client.requestSearch(
            "get",
            "/chatgpt",
            query,
            null,
            CategoryChatGPTResponse.class);
    }

    /**
     * Discord
     * <p>{@code GET /discord}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param nitro Has nitro. (optional)
     * @param nitroType Nitro type. (optional)
     * @param nitroLength Length of nitro. (optional)
     * @param nitroPeriod In what notation is time measured. (optional)
     * @param boostsMin Minimum number of boosts. (optional)
     * @param boostsMax Maximum number of boosts. (optional)
     * @param billing Has billing. (optional)
     * @param gifts Has gifts. (optional)
     * @param transactions Has transactions. (optional)
     * @param badge List of badges. (optional)
     * @param condition List of account conditions. (optional)
     * @param chatMin Minimum number of chats. (optional)
     * @param chatMax Maximum number of chats. (optional)
     * @param minAdminMembers Minimum number of subscribers in server, where account is administrator/owner. (optional)
     * @param maxAdminMembers Maximum number of subscribers in server, where account is administrator/owner. (optional)
     * @param minAdmin Minimum number of servers, where account is administrator/owner. (optional)
     * @param maxAdmin Maximum number of servers, where account is administrator/owner. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param language List of languages. (optional)
     * @param notLanguage List of languages that won't be included. (optional)
     * @param clans Has clans. (optional)
     * @param minAdminClans Minimum number of clans, where account is administrator. (optional)
     * @param maxAdminClans Maximum number of clans, where account is administrator. (optional)
     * @param minOwnerClans Minimum number of clans, where account is owner. (optional)
     * @param maxOwnerClans Maximum number of clans, where account is owner. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param minServers Minimum count of servers. (optional)
     * @param maxServers Maximum count of servers. (optional)
     * @param _2fa Has two-factor authentication. (optional)
     * @param minFullCredits Minimum number of Nitro full credits. (optional)
     * @param maxFullCredits Maximum number of Nitro full credits. (optional)
     * @param minBasicCredits Minimum number of Nitro basic credits. (optional)
     * @param maxBasicCredits Maximum number of Nitro basic credits. (optional)
     * @param minOrbs Minimum number of Discord Orbs. (optional)
     * @param maxOrbs Maximum number of Discord Orbs. (optional)
     * @return API response as CategoryDiscordResponse
     * @throws LolzteamException on API errors
     */
    public CategoryDiscordResponse categoryDiscord(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String tel, JsonNode nitro, java.util.List<String> nitroType, Long nitroLength, String nitroPeriod, Long boostsMin, Long boostsMax, JsonNode billing, JsonNode gifts, JsonNode transactions, java.util.List<String> badge, java.util.List<String> condition, Long chatMin, Long chatMax, Long minAdminMembers, Long maxAdminMembers, Long minAdmin, Long maxAdmin, Long reg, String regPeriod, java.util.List<String> language, java.util.List<String> notLanguage, JsonNode clans, Long minAdminClans, Long maxAdminClans, Long minOwnerClans, Long maxOwnerClans, java.util.List<String> country, java.util.List<String> notCountry, Long minServers, Long maxServers, JsonNode _2fa, Long minFullCredits, Long maxFullCredits, Long minBasicCredits, Long maxBasicCredits, Long minOrbs, Long maxOrbs) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (nitro != null) {
            query.add(new String[]{"nitro", String.valueOf(nitro)});
        }
        if (nitroType != null) {
            for (Object item : nitroType) {
                query.add(new String[]{"nitro_type[]", String.valueOf(item)});
            }
        }
        if (nitroLength != null) {
            query.add(new String[]{"nitro_length", String.valueOf(nitroLength)});
        }
        if (nitroPeriod != null) {
            query.add(new String[]{"nitro_period", String.valueOf(nitroPeriod)});
        }
        if (boostsMin != null) {
            query.add(new String[]{"boosts_min", String.valueOf(boostsMin)});
        }
        if (boostsMax != null) {
            query.add(new String[]{"boosts_max", String.valueOf(boostsMax)});
        }
        if (billing != null) {
            query.add(new String[]{"billing", String.valueOf(billing)});
        }
        if (gifts != null) {
            query.add(new String[]{"gifts", String.valueOf(gifts)});
        }
        if (transactions != null) {
            query.add(new String[]{"transactions", String.valueOf(transactions)});
        }
        if (badge != null) {
            for (Object item : badge) {
                query.add(new String[]{"badge[]", String.valueOf(item)});
            }
        }
        if (condition != null) {
            for (Object item : condition) {
                query.add(new String[]{"condition[]", String.valueOf(item)});
            }
        }
        if (chatMin != null) {
            query.add(new String[]{"chat_min", String.valueOf(chatMin)});
        }
        if (chatMax != null) {
            query.add(new String[]{"chat_max", String.valueOf(chatMax)});
        }
        if (minAdminMembers != null) {
            query.add(new String[]{"min_admin_members", String.valueOf(minAdminMembers)});
        }
        if (maxAdminMembers != null) {
            query.add(new String[]{"max_admin_members", String.valueOf(maxAdminMembers)});
        }
        if (minAdmin != null) {
            query.add(new String[]{"min_admin", String.valueOf(minAdmin)});
        }
        if (maxAdmin != null) {
            query.add(new String[]{"max_admin", String.valueOf(maxAdmin)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (language != null) {
            for (Object item : language) {
                query.add(new String[]{"language[]", String.valueOf(item)});
            }
        }
        if (notLanguage != null) {
            for (Object item : notLanguage) {
                query.add(new String[]{"not_language[]", String.valueOf(item)});
            }
        }
        if (clans != null) {
            query.add(new String[]{"clans", String.valueOf(clans)});
        }
        if (minAdminClans != null) {
            query.add(new String[]{"min_admin_clans", String.valueOf(minAdminClans)});
        }
        if (maxAdminClans != null) {
            query.add(new String[]{"max_admin_clans", String.valueOf(maxAdminClans)});
        }
        if (minOwnerClans != null) {
            query.add(new String[]{"min_owner_clans", String.valueOf(minOwnerClans)});
        }
        if (maxOwnerClans != null) {
            query.add(new String[]{"max_owner_clans", String.valueOf(maxOwnerClans)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (minServers != null) {
            query.add(new String[]{"min_servers", String.valueOf(minServers)});
        }
        if (maxServers != null) {
            query.add(new String[]{"max_servers", String.valueOf(maxServers)});
        }
        if (_2fa != null) {
            query.add(new String[]{"2fa", String.valueOf(_2fa)});
        }
        if (minFullCredits != null) {
            query.add(new String[]{"min_full_credits", String.valueOf(minFullCredits)});
        }
        if (maxFullCredits != null) {
            query.add(new String[]{"max_full_credits", String.valueOf(maxFullCredits)});
        }
        if (minBasicCredits != null) {
            query.add(new String[]{"min_basic_credits", String.valueOf(minBasicCredits)});
        }
        if (maxBasicCredits != null) {
            query.add(new String[]{"max_basic_credits", String.valueOf(maxBasicCredits)});
        }
        if (minOrbs != null) {
            query.add(new String[]{"min_orbs", String.valueOf(minOrbs)});
        }
        if (maxOrbs != null) {
            query.add(new String[]{"max_orbs", String.valueOf(maxOrbs)});
        }
        return client.requestSearch(
            "get",
            "/discord",
            query,
            null,
            CategoryDiscordResponse.class);
    }

    /**
     * EA (Origin)
     * <p>{@code GET /ea}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param game List of games. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param gmin Minimum count of games. (optional)
     * @param gmax Maximum count of games. (optional)
     * @param alRankMin Minimum rank points in Apex Legends. (optional)
     * @param alRankMax Maximum rank points in Apex Legends. (optional)
     * @param alLevelMin Minimum level in Apex Legends. (optional)
     * @param alLevelMax Maximum level in Apex Legends. (optional)
     * @param hasBan Has a ban in any game. (optional)
     * @param xboxConnected Xbox connected to account. (optional)
     * @param steamConnected Steam connected to account. (optional)
     * @param psnConnected PSN connected to account. (optional)
     * @param subscription Name of subscription. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param hoursPlayed List of minimum hours played by game. (optional)
     * @param hoursPlayedMax List of maximum hours played by game. (optional)
     * @param transactions Has transactions. (optional)
     * @return API response as CategoryEAResponse
     * @throws LolzteamException on API errors
     */
    public CategoryEAResponse categoryEA(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, java.util.List<String> game, java.util.List<String> country, java.util.List<String> notCountry, Long gmin, Long gmax, Long alRankMin, Long alRankMax, Long alLevelMin, Long alLevelMax, JsonNode hasBan, JsonNode xboxConnected, JsonNode steamConnected, JsonNode psnConnected, String subscription, Long subscriptionLength, String subscriptionPeriod, JsonNode hoursPlayed, JsonNode hoursPlayedMax, JsonNode transactions) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (gmin != null) {
            query.add(new String[]{"gmin", String.valueOf(gmin)});
        }
        if (gmax != null) {
            query.add(new String[]{"gmax", String.valueOf(gmax)});
        }
        if (alRankMin != null) {
            query.add(new String[]{"al_rank_min", String.valueOf(alRankMin)});
        }
        if (alRankMax != null) {
            query.add(new String[]{"al_rank_max", String.valueOf(alRankMax)});
        }
        if (alLevelMin != null) {
            query.add(new String[]{"al_level_min", String.valueOf(alLevelMin)});
        }
        if (alLevelMax != null) {
            query.add(new String[]{"al_level_max", String.valueOf(alLevelMax)});
        }
        if (hasBan != null) {
            query.add(new String[]{"has_ban", String.valueOf(hasBan)});
        }
        if (xboxConnected != null) {
            query.add(new String[]{"xbox_connected", String.valueOf(xboxConnected)});
        }
        if (steamConnected != null) {
            query.add(new String[]{"steam_connected", String.valueOf(steamConnected)});
        }
        if (psnConnected != null) {
            query.add(new String[]{"psn_connected", String.valueOf(psnConnected)});
        }
        if (subscription != null) {
            query.add(new String[]{"subscription", String.valueOf(subscription)});
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (hoursPlayed != null) {
            query.add(new String[]{"hours_played", String.valueOf(hoursPlayed)});
        }
        if (hoursPlayedMax != null) {
            query.add(new String[]{"hours_played_max", String.valueOf(hoursPlayedMax)});
        }
        if (transactions != null) {
            query.add(new String[]{"transactions", String.valueOf(transactions)});
        }
        return client.requestSearch(
            "get",
            "/ea",
            query,
            null,
            CategoryEAResponse.class);
    }

    /**
     * Epic Games
     * <p>{@code GET /epicgames}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param eg Guarantee type. (optional)
     * @param game List of games. (optional)
     * @param changeEmail Can change email. (optional)
     * @param rlPurchases Has Rocket League purchases. (optional)
     * @param balanceMin Minimum epic wallet balance. (optional)
     * @param balanceMax Maximum epic wallet balance. (optional)
     * @param rewardsBalanceMin Minimum rewards balance. (optional)
     * @param rewardsBalanceMax Maximum rewards balance. (optional)
     * @param gmin Minimum number of games. (optional)
     * @param gmax Maximum number of games. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param hoursPlayed List of minimum hours played by game. (optional)
     * @param hoursPlayedMax List of maximum hours played by game. (optional)
     * @return API response as CategoryEpicGamesResponse
     * @throws LolzteamException on API errors
     */
    public CategoryEpicGamesResponse categoryEpicGames(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, Long eg, java.util.List<String> game, String changeEmail, Boolean rlPurchases, Double balanceMin, Double balanceMax, Double rewardsBalanceMin, Double rewardsBalanceMax, Long gmin, Long gmax, java.util.List<String> country, java.util.List<String> notCountry, Long daybreak, JsonNode hoursPlayed, JsonNode hoursPlayedMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (eg != null) {
            query.add(new String[]{"eg", String.valueOf(eg)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        if (changeEmail != null) {
            query.add(new String[]{"change_email", String.valueOf(changeEmail)});
        }
        if (rlPurchases != null) {
            query.add(new String[]{"rl_purchases", String.valueOf(rlPurchases)});
        }
        if (balanceMin != null) {
            query.add(new String[]{"balance_min", String.valueOf(balanceMin)});
        }
        if (balanceMax != null) {
            query.add(new String[]{"balance_max", String.valueOf(balanceMax)});
        }
        if (rewardsBalanceMin != null) {
            query.add(new String[]{"rewards_balance_min", String.valueOf(rewardsBalanceMin)});
        }
        if (rewardsBalanceMax != null) {
            query.add(new String[]{"rewards_balance_max", String.valueOf(rewardsBalanceMax)});
        }
        if (gmin != null) {
            query.add(new String[]{"gmin", String.valueOf(gmin)});
        }
        if (gmax != null) {
            query.add(new String[]{"gmax", String.valueOf(gmax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (hoursPlayed != null) {
            query.add(new String[]{"hours_played", String.valueOf(hoursPlayed)});
        }
        if (hoursPlayedMax != null) {
            query.add(new String[]{"hours_played_max", String.valueOf(hoursPlayedMax)});
        }
        return client.requestSearch(
            "get",
            "/epicgames",
            query,
            null,
            CategoryEpicGamesResponse.class);
    }

    /**
     * Escape from Tarkov
     * <p>{@code GET /escape-from-tarkov}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param region Region. (optional)
     * @param version List of versions. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param levelMin Minimum level. (optional)
     * @param levelMax Maximum level. (optional)
     * @param pve Access to pve. (optional)
     * @param side Side in current wipe. (optional)
     * @return API response as CategoryEscapeFromTarkovResponse
     * @throws LolzteamException on API errors
     */
    public CategoryEscapeFromTarkovResponse categoryEscapeFromTarkov(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String region, java.util.List<String> version, Long reg, String regPeriod, Long levelMin, Long levelMax, JsonNode pve, String side) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (region != null) {
            query.add(new String[]{"region", String.valueOf(region)});
        }
        if (version != null) {
            for (Object item : version) {
                query.add(new String[]{"version[]", String.valueOf(item)});
            }
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (levelMin != null) {
            query.add(new String[]{"level_min", String.valueOf(levelMin)});
        }
        if (levelMax != null) {
            query.add(new String[]{"level_max", String.valueOf(levelMax)});
        }
        if (pve != null) {
            query.add(new String[]{"pve", String.valueOf(pve)});
        }
        if (side != null) {
            query.add(new String[]{"side", String.valueOf(side)});
        }
        return client.requestSearch(
            "get",
            "/escape-from-tarkov",
            query,
            null,
            CategoryEscapeFromTarkovResponse.class);
    }

    /**
     * Fortnite
     * <p>{@code GET /fortnite}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param emailType Email type. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param tempEmail Access to market temp mail. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param eg Guarantee type. (optional)
     * @param smin Minimum number of skins. (optional)
     * @param smax Maximum number of skins. (optional)
     * @param vbmin Minimum number of V-Bucks. (optional)
     * @param vbmax Maximum number of V-Bucks. (optional)
     * @param skin Skins. (optional)
     * @param pickaxe Pickaxes. (optional)
     * @param glider Gliders. (optional)
     * @param dance Dances. (optional)
     * @param changeEmail Can change email. (optional)
     * @param platform Platform. (optional)
     * @param skinsShopMin Minimum number of shop skins. (optional)
     * @param skinsShopMax Maximum number of shop skins. (optional)
     * @param pickaxesShopMin Minimum number of shop pickaxes. (optional)
     * @param pickaxesShopMax Maximum number of shop pickaxes. (optional)
     * @param dancesShopMin Minimum number of shop dances. (optional)
     * @param dancesShopMax Maximum number of shop dances. (optional)
     * @param glidersShopMin Minimum number of shop gliders. (optional)
     * @param glidersShopMax Maximum number of shop gliders. (optional)
     * @param skinsShopVbmin Minimum total cost of all skins in the shop in V-Bucks. (optional)
     * @param skinsShopVbmax Maximum total cost of all skins in the shop in V-Bucks. (optional)
     * @param pickaxesShopVbmin Minimum total cost of all pickaxes in the shop in V-Bucks. (optional)
     * @param pickaxesShopVbmax Maximum total cost of all pickaxes in the shop in V-Bucks. (optional)
     * @param dancesShopVbmin Minimum total cost of all dances in the shop in V-Bucks. (optional)
     * @param dancesShopVbmax Maximum total cost of all dances in the shop in V-Bucks. (optional)
     * @param glidersShopVbmin Minimum total cost of all gliders in the shop in V-Bucks. (optional)
     * @param glidersShopVbmax Maximum total cost of all gliders in the shop in V-Bucks. (optional)
     * @param bp Has Battle Pass. (optional)
     * @param lmin Minimum level. (optional)
     * @param lmax Maximum level. (optional)
     * @param bpLmin Minimum level of Battle Pass. (optional)
     * @param bpLmax Maximum level of Battle Pass. (optional)
     * @param lastTransDate How old is last transaction. (optional)
     * @param lastTransDatePeriod In what notation is time measured. (optional)
     * @param noTrans Has no transactions. (optional)
     * @param xboxLinkable Can be linked to Xbox. (optional)
     * @param psnLinkable Can be linked to PSN. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param rlPurchases Has Rocket League purchases. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param refundCreditsMin Minimum number of available refund credits. (optional)
     * @param refundCreditsMax Maximum number of available refund credits. (optional)
     * @param pickaxeMin Minimum number of pickaxes. (optional)
     * @param pickaxeMax Maximum number of pickaxes. (optional)
     * @param dmin Minimum number of dances. (optional)
     * @param dmax Maximum number of dances. (optional)
     * @param gmin Minimum number of gliders. (optional)
     * @param gmax Maximum number of gliders. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @return API response as CategoryFortniteResponse
     * @throws LolzteamException on API errors
     */
    public CategoryFortniteResponse categoryFortnite(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, java.util.List<String> emailType, String notEmailProvider, Boolean parseSameItemIds, String tempEmail, String itemDomain, Long eg, Long smin, Long smax, Long vbmin, Long vbmax, java.util.List<String> skin, java.util.List<String> pickaxe, java.util.List<String> glider, java.util.List<String> dance, String changeEmail, java.util.List<String> platform, Long skinsShopMin, Long skinsShopMax, Long pickaxesShopMin, Long pickaxesShopMax, Long dancesShopMin, Long dancesShopMax, Long glidersShopMin, Long glidersShopMax, Long skinsShopVbmin, Long skinsShopVbmax, Long pickaxesShopVbmin, Long pickaxesShopVbmax, Long dancesShopVbmin, Long dancesShopVbmax, Long glidersShopVbmin, Long glidersShopVbmax, JsonNode bp, Long lmin, Long lmax, Long bpLmin, Long bpLmax, Long lastTransDate, String lastTransDatePeriod, Boolean noTrans, JsonNode xboxLinkable, JsonNode psnLinkable, Long daybreak, Boolean rlPurchases, Long reg, String regPeriod, Long refundCreditsMin, Long refundCreditsMax, Long pickaxeMin, Long pickaxeMax, Long dmin, Long dmax, Long gmin, Long gmax, java.util.List<String> country, java.util.List<String> notCountry) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (tempEmail != null) {
            query.add(new String[]{"temp_email", String.valueOf(tempEmail)});
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (eg != null) {
            query.add(new String[]{"eg", String.valueOf(eg)});
        }
        if (smin != null) {
            query.add(new String[]{"smin", String.valueOf(smin)});
        }
        if (smax != null) {
            query.add(new String[]{"smax", String.valueOf(smax)});
        }
        if (vbmin != null) {
            query.add(new String[]{"vbmin", String.valueOf(vbmin)});
        }
        if (vbmax != null) {
            query.add(new String[]{"vbmax", String.valueOf(vbmax)});
        }
        if (skin != null) {
            for (Object item : skin) {
                query.add(new String[]{"skin[]", String.valueOf(item)});
            }
        }
        if (pickaxe != null) {
            for (Object item : pickaxe) {
                query.add(new String[]{"pickaxe[]", String.valueOf(item)});
            }
        }
        if (glider != null) {
            for (Object item : glider) {
                query.add(new String[]{"glider[]", String.valueOf(item)});
            }
        }
        if (dance != null) {
            for (Object item : dance) {
                query.add(new String[]{"dance[]", String.valueOf(item)});
            }
        }
        if (changeEmail != null) {
            query.add(new String[]{"change_email", String.valueOf(changeEmail)});
        }
        if (platform != null) {
            for (Object item : platform) {
                query.add(new String[]{"platform[]", String.valueOf(item)});
            }
        }
        if (skinsShopMin != null) {
            query.add(new String[]{"skins_shop_min", String.valueOf(skinsShopMin)});
        }
        if (skinsShopMax != null) {
            query.add(new String[]{"skins_shop_max", String.valueOf(skinsShopMax)});
        }
        if (pickaxesShopMin != null) {
            query.add(new String[]{"pickaxes_shop_min", String.valueOf(pickaxesShopMin)});
        }
        if (pickaxesShopMax != null) {
            query.add(new String[]{"pickaxes_shop_max", String.valueOf(pickaxesShopMax)});
        }
        if (dancesShopMin != null) {
            query.add(new String[]{"dances_shop_min", String.valueOf(dancesShopMin)});
        }
        if (dancesShopMax != null) {
            query.add(new String[]{"dances_shop_max", String.valueOf(dancesShopMax)});
        }
        if (glidersShopMin != null) {
            query.add(new String[]{"gliders_shop_min", String.valueOf(glidersShopMin)});
        }
        if (glidersShopMax != null) {
            query.add(new String[]{"gliders_shop_max", String.valueOf(glidersShopMax)});
        }
        if (skinsShopVbmin != null) {
            query.add(new String[]{"skins_shop_vbmin", String.valueOf(skinsShopVbmin)});
        }
        if (skinsShopVbmax != null) {
            query.add(new String[]{"skins_shop_vbmax", String.valueOf(skinsShopVbmax)});
        }
        if (pickaxesShopVbmin != null) {
            query.add(new String[]{"pickaxes_shop_vbmin", String.valueOf(pickaxesShopVbmin)});
        }
        if (pickaxesShopVbmax != null) {
            query.add(new String[]{"pickaxes_shop_vbmax", String.valueOf(pickaxesShopVbmax)});
        }
        if (dancesShopVbmin != null) {
            query.add(new String[]{"dances_shop_vbmin", String.valueOf(dancesShopVbmin)});
        }
        if (dancesShopVbmax != null) {
            query.add(new String[]{"dances_shop_vbmax", String.valueOf(dancesShopVbmax)});
        }
        if (glidersShopVbmin != null) {
            query.add(new String[]{"gliders_shop_vbmin", String.valueOf(glidersShopVbmin)});
        }
        if (glidersShopVbmax != null) {
            query.add(new String[]{"gliders_shop_vbmax", String.valueOf(glidersShopVbmax)});
        }
        if (bp != null) {
            query.add(new String[]{"bp", String.valueOf(bp)});
        }
        if (lmin != null) {
            query.add(new String[]{"lmin", String.valueOf(lmin)});
        }
        if (lmax != null) {
            query.add(new String[]{"lmax", String.valueOf(lmax)});
        }
        if (bpLmin != null) {
            query.add(new String[]{"bp_lmin", String.valueOf(bpLmin)});
        }
        if (bpLmax != null) {
            query.add(new String[]{"bp_lmax", String.valueOf(bpLmax)});
        }
        if (lastTransDate != null) {
            query.add(new String[]{"last_trans_date", String.valueOf(lastTransDate)});
        }
        if (lastTransDatePeriod != null) {
            query.add(new String[]{"last_trans_date_period", String.valueOf(lastTransDatePeriod)});
        }
        if (noTrans != null) {
            query.add(new String[]{"no_trans", String.valueOf(noTrans)});
        }
        if (xboxLinkable != null) {
            query.add(new String[]{"xbox_linkable", String.valueOf(xboxLinkable)});
        }
        if (psnLinkable != null) {
            query.add(new String[]{"psn_linkable", String.valueOf(psnLinkable)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (rlPurchases != null) {
            query.add(new String[]{"rl_purchases", String.valueOf(rlPurchases)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (refundCreditsMin != null) {
            query.add(new String[]{"refund_credits_min", String.valueOf(refundCreditsMin)});
        }
        if (refundCreditsMax != null) {
            query.add(new String[]{"refund_credits_max", String.valueOf(refundCreditsMax)});
        }
        if (pickaxeMin != null) {
            query.add(new String[]{"pickaxe_min", String.valueOf(pickaxeMin)});
        }
        if (pickaxeMax != null) {
            query.add(new String[]{"pickaxe_max", String.valueOf(pickaxeMax)});
        }
        if (dmin != null) {
            query.add(new String[]{"dmin", String.valueOf(dmin)});
        }
        if (dmax != null) {
            query.add(new String[]{"dmax", String.valueOf(dmax)});
        }
        if (gmin != null) {
            query.add(new String[]{"gmin", String.valueOf(gmin)});
        }
        if (gmax != null) {
            query.add(new String[]{"gmax", String.valueOf(gmax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/fortnite",
            query,
            null,
            CategoryFortniteResponse.class);
    }

    /**
     * Gifts
     * <p>{@code GET /gifts}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param subscription Name of subscription. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @return API response as CategoryGiftsResponse
     * @throws LolzteamException on API errors
     */
    public CategoryGiftsResponse categoryGifts(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, String subscription, Long subscriptionLength, String subscriptionPeriod) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (subscription != null) {
            query.add(new String[]{"subscription", String.valueOf(subscription)});
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        return client.requestSearch(
            "get",
            "/gifts",
            query,
            null,
            CategoryGiftsResponse.class);
    }

    /**
     * Hytale
     * <p>{@code GET /hytale}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param edition List of allowed editions. (optional)
     * @param profilesMin Minimum number of profiles with game. (optional)
     * @param profilesMax Maximum number of profiles with game. (optional)
     * @return API response as CategoryHytaleResponse
     * @throws LolzteamException on API errors
     */
    public CategoryHytaleResponse categoryHytale(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> edition, Long profilesMin, Long profilesMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (edition != null) {
            for (Object item : edition) {
                query.add(new String[]{"edition[]", String.valueOf(item)});
            }
        }
        if (profilesMin != null) {
            query.add(new String[]{"profiles_min", String.valueOf(profilesMin)});
        }
        if (profilesMax != null) {
            query.add(new String[]{"profiles_max", String.valueOf(profilesMax)});
        }
        return client.requestSearch(
            "get",
            "/hytale",
            query,
            null,
            CategoryHytaleResponse.class);
    }

    /**
     * Instagram
     * <p>{@code GET /instagram}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param cookies Login by cookies. (optional)
     * @param loginWithoutCookies Login without cookies. (optional)
     * @param followersMin Minimum number of followers. (optional)
     * @param followersMax Maximum number of followers. (optional)
     * @param postMin Minimum number of posts. (optional)
     * @param postMax Maximum number of posts. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @return API response as CategoryInstagramResponse
     * @throws LolzteamException on API errors
     */
    public CategoryInstagramResponse categoryInstagram(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String tel, java.util.List<String> country, java.util.List<String> notCountry, String cookies, JsonNode loginWithoutCookies, Long followersMin, Long followersMax, Long postMin, Long postMax, Long reg, String regPeriod) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (cookies != null) {
            query.add(new String[]{"cookies", String.valueOf(cookies)});
        }
        if (loginWithoutCookies != null) {
            query.add(new String[]{"login_without_cookies", String.valueOf(loginWithoutCookies)});
        }
        if (followersMin != null) {
            query.add(new String[]{"followers_min", String.valueOf(followersMin)});
        }
        if (followersMax != null) {
            query.add(new String[]{"followers_max", String.valueOf(followersMax)});
        }
        if (postMin != null) {
            query.add(new String[]{"post_min", String.valueOf(postMin)});
        }
        if (postMax != null) {
            query.add(new String[]{"post_max", String.valueOf(postMax)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        return client.requestSearch(
            "get",
            "/instagram",
            query,
            null,
            CategoryInstagramResponse.class);
    }

    /**
     * miHoYo
     * <p>{@code GET /mihoyo}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param emailType Email type. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param email Has linked email. (optional)
     * @param ea Has linked external accounts. (optional)
     * @param region Region. (optional)
     * @param notRegion List of disallowed regions. (optional)
     * @param genshinCharacter List of characters. (optional)
     * @param genshinCharacterConstellations List of minimum constellations on characters. (optional)
     * @param genshinCharacterConstellationsMax List of maximum constellations on characters. (optional)
     * @param genshinWeapon List of weapons. (optional)
     * @param genshinCharMin Minimum number of characters. (optional)
     * @param genshinCharMax Maximum number of characters. (optional)
     * @param genshinLegendaryMin Minimum number of legendary characters. (optional)
     * @param genshinLegendaryMax Maximum number of legendary characters. (optional)
     * @param genshinLevelMin Minimum level. (optional)
     * @param genshinLevelMax Maximum level. (optional)
     * @param genshinLegendaryWeaponMin Minimum number of legendary weapon characters. (optional)
     * @param genshinLegendaryWeaponMax Maximum number of legendary weapon characters. (optional)
     * @param constellationsMin Minimum number of constellations on legendary characters. (optional)
     * @param constellationsMax Maximum number of constellations on legendary characters. (optional)
     * @param genshinAchievementMin Minimum number of achievements. (optional)
     * @param genshinAchievementMax Maximum number of achievements. (optional)
     * @param genshinCurrencyMin Minimum number of primogems. (optional)
     * @param genshinCurrencyMax Maximum number of primogems. (optional)
     * @param honkaiCharacter List of characters. (optional)
     * @param honkaiCharacterEidolons List of minimum eidolons on characters. (optional)
     * @param honkaiCharacterEidolonsMax List of maximum eidolons on characters. (optional)
     * @param honkaiWeapon List of weapons. (optional)
     * @param honkaiCharMin Minimum number of characters. (optional)
     * @param honkaiCharMax Maximum number of characters. (optional)
     * @param honkaiLegendaryMin Minimum number of legendary characters. (optional)
     * @param honkaiLegendaryMax Maximum number of legendary characters. (optional)
     * @param honkaiLevelMin Minimum level. (optional)
     * @param honkaiLevelMax Maximum level. (optional)
     * @param honkaiLegendaryWeaponMin Minimum number of legendary weapon characters. (optional)
     * @param honkaiLegendaryWeaponMax Maximum number of legendary weapon characters. (optional)
     * @param eidolonsMin Minimum number of constellations on Honkai: Star Rail legendary characters. (optional)
     * @param eidolonsMax Maximum number of legendary Honkai: Star Rail weapon characters. (optional)
     * @param honkaiAchievementMin Minimum number of achievements. (optional)
     * @param honkaiAchievementMax Maximum number of achievements. (optional)
     * @param honkaiCurrencyMin Minimum number of Stellar Jade. (optional)
     * @param honkaiCurrencyMax Maximum number of Stellar Jade. (optional)
     * @param zenlessCharacter List of Zenless Zone Zero characters. (optional)
     * @param zenlessCharacterCinemas List of minimum cinemas on characters. (optional)
     * @param zenlessCharacterCinemasMax List of maximum cinemas on characters. (optional)
     * @param zenlessWeapon List of Zenless Zone Zero weapons. (optional)
     * @param zenlessLegendaryMin Minimum number of Zenless Zone Zero legendary characters. (optional)
     * @param zenlessLegendaryMax Maximum number of Zenless Zone Zero legendary characters. (optional)
     * @param cinemasMin Minimum number of cinemas on Zenless Zone Zero characters. (optional)
     * @param cinemasMax Maximum number of cinemas on Zenless Zone Zero characters. (optional)
     * @param zenlessLegendaryWeaponMin Minimum number of legendary Zenless Zone Zero weapon characters. (optional)
     * @param zenlessLegendaryWeaponMax Maximum number of legendary Zenless Zone Zero weapon characters. (optional)
     * @param zenlessCharMin Minimum number of Zenless Zone Zero characters. (optional)
     * @param zenlessCharMax Maximum number of Zenless Zone Zero characters. (optional)
     * @param zenlessLevelMin Minimum Zenless Zone Zero level. (optional)
     * @param zenlessLevelMax Maximum Zenless Zone Zero level. (optional)
     * @param zenlessAchievementMin Minimum count of Zenless Zone Zero achievements. (optional)
     * @param zenlessAchievementMax Maximum count of Zenless Zone Zero achievements. (optional)
     * @param zenlessCurrencyMin Minimum count of Zenless Zone Zero polychrome. (optional)
     * @param zenlessCurrencyMax Maximum count of Zenless Zone Zero polychrome. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @return API response as CategoryMihoyoResponse
     * @throws LolzteamException on API errors
     */
    public CategoryMihoyoResponse categoryMihoyo(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, java.util.List<String> emailType, Boolean parseSameItemIds, String itemDomain, String email, JsonNode ea, java.util.List<String> region, java.util.List<String> notRegion, java.util.List<Long> genshinCharacter, JsonNode genshinCharacterConstellations, JsonNode genshinCharacterConstellationsMax, java.util.List<Long> genshinWeapon, Long genshinCharMin, Long genshinCharMax, Long genshinLegendaryMin, Long genshinLegendaryMax, Long genshinLevelMin, Long genshinLevelMax, Long genshinLegendaryWeaponMin, Long genshinLegendaryWeaponMax, Long constellationsMin, Long constellationsMax, Long genshinAchievementMin, Long genshinAchievementMax, Long genshinCurrencyMin, Long genshinCurrencyMax, java.util.List<Long> honkaiCharacter, JsonNode honkaiCharacterEidolons, JsonNode honkaiCharacterEidolonsMax, java.util.List<Long> honkaiWeapon, Long honkaiCharMin, Long honkaiCharMax, Long honkaiLegendaryMin, Long honkaiLegendaryMax, Long honkaiLevelMin, Long honkaiLevelMax, Long honkaiLegendaryWeaponMin, Long honkaiLegendaryWeaponMax, Long eidolonsMin, Long eidolonsMax, Long honkaiAchievementMin, Long honkaiAchievementMax, Long honkaiCurrencyMin, Long honkaiCurrencyMax, java.util.List<Long> zenlessCharacter, JsonNode zenlessCharacterCinemas, JsonNode zenlessCharacterCinemasMax, java.util.List<Long> zenlessWeapon, Long zenlessLegendaryMin, Long zenlessLegendaryMax, Long cinemasMin, Long cinemasMax, Long zenlessLegendaryWeaponMin, Long zenlessLegendaryWeaponMax, Long zenlessCharMin, Long zenlessCharMax, Long zenlessLevelMin, Long zenlessLevelMax, Long zenlessAchievementMin, Long zenlessAchievementMax, Long zenlessCurrencyMin, Long zenlessCurrencyMax, Long daybreak) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        if (ea != null) {
            query.add(new String[]{"ea", String.valueOf(ea)});
        }
        if (region != null) {
            for (Object item : region) {
                query.add(new String[]{"region", String.valueOf(item)});
            }
        }
        if (notRegion != null) {
            for (Object item : notRegion) {
                query.add(new String[]{"not_region", String.valueOf(item)});
            }
        }
        if (genshinCharacter != null) {
            for (Object item : genshinCharacter) {
                query.add(new String[]{"genshin_character[]", String.valueOf(item)});
            }
        }
        if (genshinCharacterConstellations != null) {
            query.add(new String[]{"genshin_character_constellations", String.valueOf(genshinCharacterConstellations)});
        }
        if (genshinCharacterConstellationsMax != null) {
            query.add(new String[]{"genshin_character_constellations_max", String.valueOf(genshinCharacterConstellationsMax)});
        }
        if (genshinWeapon != null) {
            for (Object item : genshinWeapon) {
                query.add(new String[]{"genshin_weapon[]", String.valueOf(item)});
            }
        }
        if (genshinCharMin != null) {
            query.add(new String[]{"genshin_char_min", String.valueOf(genshinCharMin)});
        }
        if (genshinCharMax != null) {
            query.add(new String[]{"genshin_char_max", String.valueOf(genshinCharMax)});
        }
        if (genshinLegendaryMin != null) {
            query.add(new String[]{"genshin_legendary_min", String.valueOf(genshinLegendaryMin)});
        }
        if (genshinLegendaryMax != null) {
            query.add(new String[]{"genshin_legendary_max", String.valueOf(genshinLegendaryMax)});
        }
        if (genshinLevelMin != null) {
            query.add(new String[]{"genshin_level_min", String.valueOf(genshinLevelMin)});
        }
        if (genshinLevelMax != null) {
            query.add(new String[]{"genshin_level_max", String.valueOf(genshinLevelMax)});
        }
        if (genshinLegendaryWeaponMin != null) {
            query.add(new String[]{"genshin_legendary_weapon_min", String.valueOf(genshinLegendaryWeaponMin)});
        }
        if (genshinLegendaryWeaponMax != null) {
            query.add(new String[]{"genshin_legendary_weapon_max", String.valueOf(genshinLegendaryWeaponMax)});
        }
        if (constellationsMin != null) {
            query.add(new String[]{"constellations_min", String.valueOf(constellationsMin)});
        }
        if (constellationsMax != null) {
            query.add(new String[]{"constellations_max", String.valueOf(constellationsMax)});
        }
        if (genshinAchievementMin != null) {
            query.add(new String[]{"genshin_achievement_min", String.valueOf(genshinAchievementMin)});
        }
        if (genshinAchievementMax != null) {
            query.add(new String[]{"genshin_achievement_max", String.valueOf(genshinAchievementMax)});
        }
        if (genshinCurrencyMin != null) {
            query.add(new String[]{"genshin_currency_min", String.valueOf(genshinCurrencyMin)});
        }
        if (genshinCurrencyMax != null) {
            query.add(new String[]{"genshin_currency_max", String.valueOf(genshinCurrencyMax)});
        }
        if (honkaiCharacter != null) {
            for (Object item : honkaiCharacter) {
                query.add(new String[]{"honkai_character[]", String.valueOf(item)});
            }
        }
        if (honkaiCharacterEidolons != null) {
            query.add(new String[]{"honkai_character_eidolons", String.valueOf(honkaiCharacterEidolons)});
        }
        if (honkaiCharacterEidolonsMax != null) {
            query.add(new String[]{"honkai_character_eidolons_max", String.valueOf(honkaiCharacterEidolonsMax)});
        }
        if (honkaiWeapon != null) {
            for (Object item : honkaiWeapon) {
                query.add(new String[]{"honkai_weapon[]", String.valueOf(item)});
            }
        }
        if (honkaiCharMin != null) {
            query.add(new String[]{"honkai_char_min", String.valueOf(honkaiCharMin)});
        }
        if (honkaiCharMax != null) {
            query.add(new String[]{"honkai_char_max", String.valueOf(honkaiCharMax)});
        }
        if (honkaiLegendaryMin != null) {
            query.add(new String[]{"honkai_legendary_min", String.valueOf(honkaiLegendaryMin)});
        }
        if (honkaiLegendaryMax != null) {
            query.add(new String[]{"honkai_legendary_max", String.valueOf(honkaiLegendaryMax)});
        }
        if (honkaiLevelMin != null) {
            query.add(new String[]{"honkai_level_min", String.valueOf(honkaiLevelMin)});
        }
        if (honkaiLevelMax != null) {
            query.add(new String[]{"honkai_level_max", String.valueOf(honkaiLevelMax)});
        }
        if (honkaiLegendaryWeaponMin != null) {
            query.add(new String[]{"honkai_legendary_weapon_min", String.valueOf(honkaiLegendaryWeaponMin)});
        }
        if (honkaiLegendaryWeaponMax != null) {
            query.add(new String[]{"honkai_legendary_weapon_max", String.valueOf(honkaiLegendaryWeaponMax)});
        }
        if (eidolonsMin != null) {
            query.add(new String[]{"eidolons_min", String.valueOf(eidolonsMin)});
        }
        if (eidolonsMax != null) {
            query.add(new String[]{"eidolons_max", String.valueOf(eidolonsMax)});
        }
        if (honkaiAchievementMin != null) {
            query.add(new String[]{"honkai_achievement_min", String.valueOf(honkaiAchievementMin)});
        }
        if (honkaiAchievementMax != null) {
            query.add(new String[]{"honkai_achievement_max", String.valueOf(honkaiAchievementMax)});
        }
        if (honkaiCurrencyMin != null) {
            query.add(new String[]{"honkai_currency_min", String.valueOf(honkaiCurrencyMin)});
        }
        if (honkaiCurrencyMax != null) {
            query.add(new String[]{"honkai_currency_max", String.valueOf(honkaiCurrencyMax)});
        }
        if (zenlessCharacter != null) {
            for (Object item : zenlessCharacter) {
                query.add(new String[]{"zenless_character[]", String.valueOf(item)});
            }
        }
        if (zenlessCharacterCinemas != null) {
            query.add(new String[]{"zenless_character_cinemas", String.valueOf(zenlessCharacterCinemas)});
        }
        if (zenlessCharacterCinemasMax != null) {
            query.add(new String[]{"zenless_character_cinemas_max", String.valueOf(zenlessCharacterCinemasMax)});
        }
        if (zenlessWeapon != null) {
            for (Object item : zenlessWeapon) {
                query.add(new String[]{"zenless_weapon[]", String.valueOf(item)});
            }
        }
        if (zenlessLegendaryMin != null) {
            query.add(new String[]{"zenless_legendary_min", String.valueOf(zenlessLegendaryMin)});
        }
        if (zenlessLegendaryMax != null) {
            query.add(new String[]{"zenless_legendary_max", String.valueOf(zenlessLegendaryMax)});
        }
        if (cinemasMin != null) {
            query.add(new String[]{"cinemas_min", String.valueOf(cinemasMin)});
        }
        if (cinemasMax != null) {
            query.add(new String[]{"cinemas_max", String.valueOf(cinemasMax)});
        }
        if (zenlessLegendaryWeaponMin != null) {
            query.add(new String[]{"zenless_legendary_weapon_min", String.valueOf(zenlessLegendaryWeaponMin)});
        }
        if (zenlessLegendaryWeaponMax != null) {
            query.add(new String[]{"zenless_legendary_weapon_max", String.valueOf(zenlessLegendaryWeaponMax)});
        }
        if (zenlessCharMin != null) {
            query.add(new String[]{"zenless_char_min", String.valueOf(zenlessCharMin)});
        }
        if (zenlessCharMax != null) {
            query.add(new String[]{"zenless_char_max", String.valueOf(zenlessCharMax)});
        }
        if (zenlessLevelMin != null) {
            query.add(new String[]{"zenless_level_min", String.valueOf(zenlessLevelMin)});
        }
        if (zenlessLevelMax != null) {
            query.add(new String[]{"zenless_level_max", String.valueOf(zenlessLevelMax)});
        }
        if (zenlessAchievementMin != null) {
            query.add(new String[]{"zenless_achievement_min", String.valueOf(zenlessAchievementMin)});
        }
        if (zenlessAchievementMax != null) {
            query.add(new String[]{"zenless_achievement_max", String.valueOf(zenlessAchievementMax)});
        }
        if (zenlessCurrencyMin != null) {
            query.add(new String[]{"zenless_currency_min", String.valueOf(zenlessCurrencyMin)});
        }
        if (zenlessCurrencyMax != null) {
            query.add(new String[]{"zenless_currency_max", String.valueOf(zenlessCurrencyMax)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        return client.requestSearch(
            "get",
            "/mihoyo",
            query,
            null,
            CategoryMihoyoResponse.class);
    }

    /**
     * Minecraft
     * <p>{@code GET /minecraft}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param subscription Name of subscription. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param autorenewal Is auto renewal enabled. (optional)
     * @param java Has java edition. (optional)
     * @param bedrock Has bedrock edition. (optional)
     * @param dungeons Has Minecraft Dungeons. (optional)
     * @param legends Has Minecraft Legends. (optional)
     * @param changeNickname Can change nickname. (optional)
     * @param capes List of capes. (optional)
     * @param capesMin Minimum number of capes. (optional)
     * @param capesMax Maximum number of capes. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param hypixelBan Has active Hypixel ban. (optional)
     * @param hypixelSkyblockApiEnabled Is API enabled in Hypixel Skyblock. (optional)
     * @param rankHypixel Rank on hypixel. (optional)
     * @param levelHypixelMin Minimum number of level hypixel. (optional)
     * @param levelHypixelMax Maximum number of level hypixel. (optional)
     * @param achievementHypixelMin Minimum number of achievement hypixel. (optional)
     * @param achievementHypixelMax Maximum number of achievement hypixel. (optional)
     * @param levelHypixelSkyblockMin Minimum level on Hypixel SkyBlock. (optional)
     * @param levelHypixelSkyblockMax Maximum level on Hypixel SkyBlock. (optional)
     * @param netWorthHypixelSkyblockMin Minimum net worth on Hypixel SkyBlock. (optional)
     * @param netWorthHypixelSkyblockMax Maximum net worth on Hypixel SkyBlock. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param lastLoginHypixel How old is the last login account. (optional)
     * @param lastLoginHypixelPeriod In what notation is time measured. (optional)
     * @param canChangeDetails Can change details. (optional)
     * @param nicknameLengthMin Minimum number of characters in nickname. (optional)
     * @param nicknameLengthMax Maximum number of characters in nickname. (optional)
     * @param hypixelBanParsed Was Hypixel ban parsed by Market. (optional)
     * @param minecoinsMin Minimum number of Minecoins. (optional)
     * @param minecoinsMax Maximum number of Minecoins. (optional)
     * @return API response as CategoryMinecraftResponse
     * @throws LolzteamException on API errors
     */
    public CategoryMinecraftResponse categoryMinecraft(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, String subscription, Long subscriptionLength, String subscriptionPeriod, String autorenewal, JsonNode java, JsonNode bedrock, JsonNode dungeons, JsonNode legends, JsonNode changeNickname, java.util.List<String> capes, Long capesMin, Long capesMax, java.util.List<String> country, java.util.List<String> notCountry, JsonNode hypixelBan, JsonNode hypixelSkyblockApiEnabled, java.util.List<String> rankHypixel, Long levelHypixelMin, Long levelHypixelMax, Long achievementHypixelMin, Long achievementHypixelMax, Long levelHypixelSkyblockMin, Long levelHypixelSkyblockMax, Long netWorthHypixelSkyblockMin, Long netWorthHypixelSkyblockMax, Long reg, String regPeriod, Long lastLoginHypixel, String lastLoginHypixelPeriod, JsonNode canChangeDetails, Long nicknameLengthMin, Long nicknameLengthMax, JsonNode hypixelBanParsed, Long minecoinsMin, Long minecoinsMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (subscription != null) {
            query.add(new String[]{"subscription", String.valueOf(subscription)});
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (autorenewal != null) {
            query.add(new String[]{"autorenewal", String.valueOf(autorenewal)});
        }
        if (java != null) {
            query.add(new String[]{"java", String.valueOf(java)});
        }
        if (bedrock != null) {
            query.add(new String[]{"bedrock", String.valueOf(bedrock)});
        }
        if (dungeons != null) {
            query.add(new String[]{"dungeons", String.valueOf(dungeons)});
        }
        if (legends != null) {
            query.add(new String[]{"legends", String.valueOf(legends)});
        }
        if (changeNickname != null) {
            query.add(new String[]{"change_nickname", String.valueOf(changeNickname)});
        }
        if (capes != null) {
            for (Object item : capes) {
                query.add(new String[]{"capes[]", String.valueOf(item)});
            }
        }
        if (capesMin != null) {
            query.add(new String[]{"capes_min", String.valueOf(capesMin)});
        }
        if (capesMax != null) {
            query.add(new String[]{"capes_max", String.valueOf(capesMax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (hypixelBan != null) {
            query.add(new String[]{"hypixel_ban", String.valueOf(hypixelBan)});
        }
        if (hypixelSkyblockApiEnabled != null) {
            query.add(new String[]{"hypixel_skyblock_api_enabled", String.valueOf(hypixelSkyblockApiEnabled)});
        }
        if (rankHypixel != null) {
            for (Object item : rankHypixel) {
                query.add(new String[]{"rank_hypixel[]", String.valueOf(item)});
            }
        }
        if (levelHypixelMin != null) {
            query.add(new String[]{"level_hypixel_min", String.valueOf(levelHypixelMin)});
        }
        if (levelHypixelMax != null) {
            query.add(new String[]{"level_hypixel_max", String.valueOf(levelHypixelMax)});
        }
        if (achievementHypixelMin != null) {
            query.add(new String[]{"achievement_hypixel_min", String.valueOf(achievementHypixelMin)});
        }
        if (achievementHypixelMax != null) {
            query.add(new String[]{"achievement_hypixel_max", String.valueOf(achievementHypixelMax)});
        }
        if (levelHypixelSkyblockMin != null) {
            query.add(new String[]{"level_hypixel_skyblock_min", String.valueOf(levelHypixelSkyblockMin)});
        }
        if (levelHypixelSkyblockMax != null) {
            query.add(new String[]{"level_hypixel_skyblock_max", String.valueOf(levelHypixelSkyblockMax)});
        }
        if (netWorthHypixelSkyblockMin != null) {
            query.add(new String[]{"net_worth_hypixel_skyblock_min", String.valueOf(netWorthHypixelSkyblockMin)});
        }
        if (netWorthHypixelSkyblockMax != null) {
            query.add(new String[]{"net_worth_hypixel_skyblock_max", String.valueOf(netWorthHypixelSkyblockMax)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (lastLoginHypixel != null) {
            query.add(new String[]{"last_login_hypixel", String.valueOf(lastLoginHypixel)});
        }
        if (lastLoginHypixelPeriod != null) {
            query.add(new String[]{"last_login_hypixel_period", String.valueOf(lastLoginHypixelPeriod)});
        }
        if (canChangeDetails != null) {
            query.add(new String[]{"can_change_details", String.valueOf(canChangeDetails)});
        }
        if (nicknameLengthMin != null) {
            query.add(new String[]{"nickname_length_min", String.valueOf(nicknameLengthMin)});
        }
        if (nicknameLengthMax != null) {
            query.add(new String[]{"nickname_length_max", String.valueOf(nicknameLengthMax)});
        }
        if (hypixelBanParsed != null) {
            query.add(new String[]{"hypixel_ban_parsed", String.valueOf(hypixelBanParsed)});
        }
        if (minecoinsMin != null) {
            query.add(new String[]{"minecoins_min", String.valueOf(minecoinsMin)});
        }
        if (minecoinsMax != null) {
            query.add(new String[]{"minecoins_max", String.valueOf(minecoinsMax)});
        }
        return client.requestSearch(
            "get",
            "/minecraft",
            query,
            null,
            CategoryMinecraftResponse.class);
    }

    /**
     * Riot
     * <p>{@code GET /riot}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param rmin Minimum valorant rank. (optional)
     * @param rmax Maximum valorant rank. (optional)
     * @param lastRmin Last minimum valorant rank. (optional)
     * @param lastRmax Last maximum valorant rank. (optional)
     * @param previousRmin Previous minimum rank. (optional)
     * @param previousRmax Previous maximum rank. (optional)
     * @param weaponSkin List of weapon skins. (optional)
     * @param buddy List of buddies. (optional)
     * @param agent List of agents. (optional)
     * @param champion List of champions. (optional)
     * @param skin List of LoL skins. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param valorantLevelMin Minimum level in Valorant. (optional)
     * @param valorantLevelMax Maximum level in Valorant. (optional)
     * @param lolLevelMin Minimum level in LoL. (optional)
     * @param lolLevelMax Maximum level in LoL. (optional)
     * @param invMin Minimum inventory value. (optional)
     * @param invMax Maximum inventory value. (optional)
     * @param vpMin Minimum number of Valorant points. (optional)
     * @param vpMax Maximum number of Valorant points. (optional)
     * @param valorantSmin Minimum number of skins. (optional)
     * @param valorantSmax Maximum number of skins. (optional)
     * @param valorantRankType List of allowed rank types. (optional)
     * @param amin Minimum amount of agents. (optional)
     * @param amax Maximum amount of agents. (optional)
     * @param valorantRegion List of allowed regions in Valorant. (optional)
     * @param valorantNotRegion List of disallowed regions in Valorant. (optional)
     * @param lolRegion List of allowed regions in LoL. (optional)
     * @param lolNotRegion List of disallowed regions in LoL. (optional)
     * @param knife Has any knife. (optional)
     * @param lolSmin Minimum number of skins in LoL. (optional)
     * @param lolSmax Maximum number of skins in LoL. (optional)
     * @param championMin Minimum number of champions. (optional)
     * @param championMax Maximum number of champions. (optional)
     * @param winRateMin Minimum win-rate. (optional)
     * @param winRateMax Maximum win-rate. (optional)
     * @param blueMin Minimum wallet blue balance. (optional)
     * @param blueMax Maximum wallet blue balance. (optional)
     * @param orangeMin Minimum wallet orange balance. (optional)
     * @param orangeMax Maximum wallet orange balance. (optional)
     * @param mythicMin Minimum wallet mythic balance. (optional)
     * @param mythicMax Maximum wallet mythic balance. (optional)
     * @param riotMin Minimum wallet riot balance. (optional)
     * @param riotMax Maximum wallet riot balance. (optional)
     * @param email Has linked email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param valorantKnifeMin Minimum knifes in Valorant. (optional)
     * @param valorantKnifeMax Maximum knifes in Valorant. (optional)
     * @param rpMin Minimum number of Valorant Radiant Points. (optional)
     * @param rpMax Maximum number of Valorant Radiant Points. (optional)
     * @param faMin Minimum number of Valorant free agents. (optional)
     * @param faMax Maximum number of Valorant free agents. (optional)
     * @param lolRank List of allowed ranks in LoL. (optional)
     * @return API response as CategoryRiotResponse
     * @throws LolzteamException on API errors
     */
    public CategoryRiotResponse categoryRiot(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, Long rmin, Long rmax, Long lastRmin, Long lastRmax, Long previousRmin, Long previousRmax, java.util.List<String> weaponSkin, java.util.List<String> buddy, java.util.List<String> agent, java.util.List<String> champion, java.util.List<String> skin, java.util.List<String> country, java.util.List<String> notCountry, Long daybreak, Long valorantLevelMin, Long valorantLevelMax, Long lolLevelMin, Long lolLevelMax, Long invMin, Long invMax, Long vpMin, Long vpMax, Long valorantSmin, Long valorantSmax, java.util.List<String> valorantRankType, Long amin, Long amax, java.util.List<String> valorantRegion, java.util.List<String> valorantNotRegion, java.util.List<String> lolRegion, java.util.List<String> lolNotRegion, Boolean knife, Long lolSmin, Long lolSmax, Long championMin, Long championMax, Long winRateMin, Long winRateMax, Long blueMin, Long blueMax, Long orangeMin, Long orangeMax, Long mythicMin, Long mythicMax, Long riotMin, Long riotMax, String email, String tel, Long valorantKnifeMin, Long valorantKnifeMax, Long rpMin, Long rpMax, Long faMin, Long faMax, java.util.List<String> lolRank) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (rmin != null) {
            query.add(new String[]{"rmin", String.valueOf(rmin)});
        }
        if (rmax != null) {
            query.add(new String[]{"rmax", String.valueOf(rmax)});
        }
        if (lastRmin != null) {
            query.add(new String[]{"last_rmin", String.valueOf(lastRmin)});
        }
        if (lastRmax != null) {
            query.add(new String[]{"last_rmax", String.valueOf(lastRmax)});
        }
        if (previousRmin != null) {
            query.add(new String[]{"previous_rmin", String.valueOf(previousRmin)});
        }
        if (previousRmax != null) {
            query.add(new String[]{"previous_rmax", String.valueOf(previousRmax)});
        }
        if (weaponSkin != null) {
            for (Object item : weaponSkin) {
                query.add(new String[]{"weaponSkin[]", String.valueOf(item)});
            }
        }
        if (buddy != null) {
            for (Object item : buddy) {
                query.add(new String[]{"buddy[]", String.valueOf(item)});
            }
        }
        if (agent != null) {
            for (Object item : agent) {
                query.add(new String[]{"agent[]", String.valueOf(item)});
            }
        }
        if (champion != null) {
            for (Object item : champion) {
                query.add(new String[]{"champion[]", String.valueOf(item)});
            }
        }
        if (skin != null) {
            for (Object item : skin) {
                query.add(new String[]{"skin[]", String.valueOf(item)});
            }
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (valorantLevelMin != null) {
            query.add(new String[]{"valorant_level_min", String.valueOf(valorantLevelMin)});
        }
        if (valorantLevelMax != null) {
            query.add(new String[]{"valorant_level_max", String.valueOf(valorantLevelMax)});
        }
        if (lolLevelMin != null) {
            query.add(new String[]{"lol_level_min", String.valueOf(lolLevelMin)});
        }
        if (lolLevelMax != null) {
            query.add(new String[]{"lol_level_max", String.valueOf(lolLevelMax)});
        }
        if (invMin != null) {
            query.add(new String[]{"inv_min", String.valueOf(invMin)});
        }
        if (invMax != null) {
            query.add(new String[]{"inv_max", String.valueOf(invMax)});
        }
        if (vpMin != null) {
            query.add(new String[]{"vp_min", String.valueOf(vpMin)});
        }
        if (vpMax != null) {
            query.add(new String[]{"vp_max", String.valueOf(vpMax)});
        }
        if (valorantSmin != null) {
            query.add(new String[]{"valorant_smin", String.valueOf(valorantSmin)});
        }
        if (valorantSmax != null) {
            query.add(new String[]{"valorant_smax", String.valueOf(valorantSmax)});
        }
        if (valorantRankType != null) {
            for (Object item : valorantRankType) {
                query.add(new String[]{"valorant_rank_type[]", String.valueOf(item)});
            }
        }
        if (amin != null) {
            query.add(new String[]{"amin", String.valueOf(amin)});
        }
        if (amax != null) {
            query.add(new String[]{"amax", String.valueOf(amax)});
        }
        if (valorantRegion != null) {
            for (Object item : valorantRegion) {
                query.add(new String[]{"valorant_region[]", String.valueOf(item)});
            }
        }
        if (valorantNotRegion != null) {
            for (Object item : valorantNotRegion) {
                query.add(new String[]{"valorant_not_region[]", String.valueOf(item)});
            }
        }
        if (lolRegion != null) {
            for (Object item : lolRegion) {
                query.add(new String[]{"lol_region[]", String.valueOf(item)});
            }
        }
        if (lolNotRegion != null) {
            for (Object item : lolNotRegion) {
                query.add(new String[]{"lol_not_region[]", String.valueOf(item)});
            }
        }
        if (knife != null) {
            query.add(new String[]{"knife", String.valueOf(knife)});
        }
        if (lolSmin != null) {
            query.add(new String[]{"lol_smin", String.valueOf(lolSmin)});
        }
        if (lolSmax != null) {
            query.add(new String[]{"lol_smax", String.valueOf(lolSmax)});
        }
        if (championMin != null) {
            query.add(new String[]{"champion_min", String.valueOf(championMin)});
        }
        if (championMax != null) {
            query.add(new String[]{"champion_max", String.valueOf(championMax)});
        }
        if (winRateMin != null) {
            query.add(new String[]{"win_rate_min", String.valueOf(winRateMin)});
        }
        if (winRateMax != null) {
            query.add(new String[]{"win_rate_max", String.valueOf(winRateMax)});
        }
        if (blueMin != null) {
            query.add(new String[]{"blue_min", String.valueOf(blueMin)});
        }
        if (blueMax != null) {
            query.add(new String[]{"blue_max", String.valueOf(blueMax)});
        }
        if (orangeMin != null) {
            query.add(new String[]{"orange_min", String.valueOf(orangeMin)});
        }
        if (orangeMax != null) {
            query.add(new String[]{"orange_max", String.valueOf(orangeMax)});
        }
        if (mythicMin != null) {
            query.add(new String[]{"mythic_min", String.valueOf(mythicMin)});
        }
        if (mythicMax != null) {
            query.add(new String[]{"mythic_max", String.valueOf(mythicMax)});
        }
        if (riotMin != null) {
            query.add(new String[]{"riot_min", String.valueOf(riotMin)});
        }
        if (riotMax != null) {
            query.add(new String[]{"riot_max", String.valueOf(riotMax)});
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (valorantKnifeMin != null) {
            query.add(new String[]{"valorant_knife_min", String.valueOf(valorantKnifeMin)});
        }
        if (valorantKnifeMax != null) {
            query.add(new String[]{"valorant_knife_max", String.valueOf(valorantKnifeMax)});
        }
        if (rpMin != null) {
            query.add(new String[]{"rp_min", String.valueOf(rpMin)});
        }
        if (rpMax != null) {
            query.add(new String[]{"rp_max", String.valueOf(rpMax)});
        }
        if (faMin != null) {
            query.add(new String[]{"fa_min", String.valueOf(faMin)});
        }
        if (faMax != null) {
            query.add(new String[]{"fa_max", String.valueOf(faMax)});
        }
        if (lolRank != null) {
            for (Object item : lolRank) {
                query.add(new String[]{"lol_rank[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/riot",
            query,
            null,
            CategoryRiotResponse.class);
    }

    /**
     * Roblox
     * <p>{@code GET /roblox}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param email Has verified email. (optional)
     * @param robuxMin Minimum robux. (optional)
     * @param robuxMax Maximum robux. (optional)
     * @param friendsMin Minimum friends. (optional)
     * @param friendsMax Maximum friends. (optional)
     * @param followersMin Minimum number of followers. (optional)
     * @param followersMax Maximum number of followers. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param subscription Name of subscription. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param autorenewal Is auto renewal enabled. (optional)
     * @param xboxConnected Xbox connected to account. (optional)
     * @param psnConnected PSN connected to account. (optional)
     * @param verified Has verified. (optional)
     * @param ageVerified Account is age verified via documents. (optional)
     * @param incomingRobuxTotalMin Minimum amount of incoming robux. (optional)
     * @param incomingRobuxTotalMax Maximum amount of incoming robux. (optional)
     * @param limitedPriceMin Minimum limited items value. (optional)
     * @param limitedPriceMax Maximum limited items value. (optional)
     * @param gamepassMin Minimum total Robux cost of all game passes in popular Roblox games.. (optional)
     * @param gamepassMax Maximum total Robux cost of all game passes in popular Roblox games.. (optional)
     * @param gameDonations Has game donations. (optional)
     * @param invMin Minimum inventory value. (optional)
     * @param invMax Maximum inventory value. (optional)
     * @param ugcLimitedPriceMin Minimum UGC limited items value. (optional)
     * @param ugcLimitedPriceMax Maximum UGC limited items value. (optional)
     * @param creditBalanceMin Minimum credit balance. (optional)
     * @param creditBalanceMax Maximum credit balance. (optional)
     * @param offsaleMin Minimum offsale items count. (optional)
     * @param offsaleMax Maximum offsale items count. (optional)
     * @param voice Voice chat is available. (optional)
     * @param ageGroup List of allowed age groups. (optional)
     * @param notAgeGroup List of disallowed age groups. (optional)
     * @return API response as CategoryRobloxResponse
     * @throws LolzteamException on API errors
     */
    public CategoryRobloxResponse categoryRoblox(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, JsonNode email, Long robuxMin, Long robuxMax, Long friendsMin, Long friendsMax, Long followersMin, Long followersMax, java.util.List<String> country, java.util.List<String> notCountry, Long reg, String regPeriod, String subscription, Long subscriptionLength, String subscriptionPeriod, String autorenewal, JsonNode xboxConnected, JsonNode psnConnected, String verified, JsonNode ageVerified, Long incomingRobuxTotalMin, Long incomingRobuxTotalMax, Long limitedPriceMin, Long limitedPriceMax, Long gamepassMin, Long gamepassMax, JsonNode gameDonations, Long invMin, Long invMax, Long ugcLimitedPriceMin, Long ugcLimitedPriceMax, Long creditBalanceMin, Long creditBalanceMax, Long offsaleMin, Long offsaleMax, JsonNode voice, java.util.List<String> ageGroup, java.util.List<String> notAgeGroup) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        if (robuxMin != null) {
            query.add(new String[]{"robux_min", String.valueOf(robuxMin)});
        }
        if (robuxMax != null) {
            query.add(new String[]{"robux_max", String.valueOf(robuxMax)});
        }
        if (friendsMin != null) {
            query.add(new String[]{"friends_min", String.valueOf(friendsMin)});
        }
        if (friendsMax != null) {
            query.add(new String[]{"friends_max", String.valueOf(friendsMax)});
        }
        if (followersMin != null) {
            query.add(new String[]{"followers_min", String.valueOf(followersMin)});
        }
        if (followersMax != null) {
            query.add(new String[]{"followers_max", String.valueOf(followersMax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country", String.valueOf(item)});
            }
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (subscription != null) {
            query.add(new String[]{"subscription", String.valueOf(subscription)});
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (autorenewal != null) {
            query.add(new String[]{"autorenewal", String.valueOf(autorenewal)});
        }
        if (xboxConnected != null) {
            query.add(new String[]{"xbox_connected", String.valueOf(xboxConnected)});
        }
        if (psnConnected != null) {
            query.add(new String[]{"psn_connected", String.valueOf(psnConnected)});
        }
        if (verified != null) {
            query.add(new String[]{"verified", String.valueOf(verified)});
        }
        if (ageVerified != null) {
            query.add(new String[]{"age_verified", String.valueOf(ageVerified)});
        }
        if (incomingRobuxTotalMin != null) {
            query.add(new String[]{"incoming_robux_total_min", String.valueOf(incomingRobuxTotalMin)});
        }
        if (incomingRobuxTotalMax != null) {
            query.add(new String[]{"incoming_robux_total_max", String.valueOf(incomingRobuxTotalMax)});
        }
        if (limitedPriceMin != null) {
            query.add(new String[]{"limited_price_min", String.valueOf(limitedPriceMin)});
        }
        if (limitedPriceMax != null) {
            query.add(new String[]{"limited_price_max", String.valueOf(limitedPriceMax)});
        }
        if (gamepassMin != null) {
            query.add(new String[]{"gamepass_min", String.valueOf(gamepassMin)});
        }
        if (gamepassMax != null) {
            query.add(new String[]{"gamepass_max", String.valueOf(gamepassMax)});
        }
        if (gameDonations != null) {
            query.add(new String[]{"game_donations", String.valueOf(gameDonations)});
        }
        if (invMin != null) {
            query.add(new String[]{"inv_min", String.valueOf(invMin)});
        }
        if (invMax != null) {
            query.add(new String[]{"inv_max", String.valueOf(invMax)});
        }
        if (ugcLimitedPriceMin != null) {
            query.add(new String[]{"ugc_limited_price_min", String.valueOf(ugcLimitedPriceMin)});
        }
        if (ugcLimitedPriceMax != null) {
            query.add(new String[]{"ugc_limited_price_max", String.valueOf(ugcLimitedPriceMax)});
        }
        if (creditBalanceMin != null) {
            query.add(new String[]{"credit_balance_min", String.valueOf(creditBalanceMin)});
        }
        if (creditBalanceMax != null) {
            query.add(new String[]{"credit_balance_max", String.valueOf(creditBalanceMax)});
        }
        if (offsaleMin != null) {
            query.add(new String[]{"offsale_min", String.valueOf(offsaleMin)});
        }
        if (offsaleMax != null) {
            query.add(new String[]{"offsale_max", String.valueOf(offsaleMax)});
        }
        if (voice != null) {
            query.add(new String[]{"voice", String.valueOf(voice)});
        }
        if (ageGroup != null) {
            for (Object item : ageGroup) {
                query.add(new String[]{"age_group[]", String.valueOf(item)});
            }
        }
        if (notAgeGroup != null) {
            for (Object item : notAgeGroup) {
                query.add(new String[]{"not_age_group[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/roblox",
            query,
            null,
            CategoryRobloxResponse.class);
    }

    /**
     * Social Club
     * <p>{@code GET /socialclub}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param levelMin Minimum number of Social Club level. (optional)
     * @param levelMax Maximum number of Social Club level. (optional)
     * @param cashMin Minimum number of GTA V cash (optional)
     * @param cashMax Maximum number of GTA V cash (optional)
     * @param bankCashMin Minimum number of GTA V bank cash (optional)
     * @param bankCashMax Maximum number of GTA V bank cash (optional)
     * @param game List of games. (optional)
     * @return API response as CategorySocialClubResponse
     * @throws LolzteamException on API errors
     */
    public CategorySocialClubResponse categorySocialClub(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, Long daybreak, Long levelMin, Long levelMax, Long cashMin, Long cashMax, Long bankCashMin, Long bankCashMax, java.util.List<String> game) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (levelMin != null) {
            query.add(new String[]{"level_min", String.valueOf(levelMin)});
        }
        if (levelMax != null) {
            query.add(new String[]{"level_max", String.valueOf(levelMax)});
        }
        if (cashMin != null) {
            query.add(new String[]{"cash_min", String.valueOf(cashMin)});
        }
        if (cashMax != null) {
            query.add(new String[]{"cash_max", String.valueOf(cashMax)});
        }
        if (bankCashMin != null) {
            query.add(new String[]{"bank_cash_min", String.valueOf(bankCashMin)});
        }
        if (bankCashMax != null) {
            query.add(new String[]{"bank_cash_max", String.valueOf(bankCashMax)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/socialclub",
            query,
            null,
            CategorySocialClubResponse.class);
    }

    /**
     * Steam
     * <p>{@code GET /steam}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailType Email type. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param game List of games. (optional)
     * @param hoursPlayed List of minimum hours played by game. (optional)
     * @param hoursPlayedMax List of maximum hours played by game. (optional)
     * @param eg Guarantee type. (optional)
     * @param vac List of VAC bans by game. (optional)
     * @param vacSkipGameCheck Don't check game existence while checking for vac. (optional)
     * @param rt Has community ban. (optional)
     * @param tradeBan Has lifetime trade ban. (optional)
     * @param tradeLimit Has temporary trade limit. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param limit Has 5 $ limit. (optional)
     * @param mafile Has .mafile (Steam Guard Authenticator). (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param lmin Minimum level. (optional)
     * @param lmax Maximum level. (optional)
     * @param rmin Minimum rank in CS2 Matchmaking. (optional)
     * @param rmax Maximum rank in CS2 Matchmaking. (optional)
     * @param wingmanRmin Minimum rank in CS2 Wingman. (optional)
     * @param wingmanRmax Maximum rank in CS2 Wingman. (optional)
     * @param noVac Has no VAC ban. (optional)
     * @param mmBan Has CS2 Matchmaking ban. (optional)
     * @param balanceMin Minimum balance. (optional)
     * @param balanceMax Maximum balance. (optional)
     * @param invGame Game ID to check inventory price. (optional)
     * @param invMin Minimum inventory price for game. (optional)
     * @param invMax Maximum inventory price for game. (optional)
     * @param friendsMin Minimum number of friends. (optional)
     * @param friendsMax Maximum number of friends. (optional)
     * @param gmin Minimum number of games. (optional)
     * @param gmax Maximum number of games. (optional)
     * @param winCountMin Minimum number of wins. (optional)
     * @param winCountMax Maximum number of wins. (optional)
     * @param medalId List of medal IDs. (optional)
     * @param medalOperatorOr Search for medals using &quot;OR&quot; instead of &quot;AND&quot;. (optional)
     * @param medalMin Minimum number of medals. (optional)
     * @param medalMax Maximum number of medals. (optional)
     * @param gift List of gifts. (optional)
     * @param giftMin Minimum number of gifts. (optional)
     * @param giftMax Maximum number of gifts. (optional)
     * @param recentlyHoursMin Minimum number of recently played hours. (optional)
     * @param recentlyHoursMax Maximum number of recently played hours. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param cs2ProfileRankMin Minimum CS2 rank. (optional)
     * @param cs2ProfileRankMax Maximum CS2 rank. (optional)
     * @param solommrMin Minimum number of Dota 2 MMR. (optional)
     * @param solommrMax Maximum number of Dota 2 MMR. (optional)
     * @param d2GameCountMin Minimum number of Dota 2 games. (optional)
     * @param d2GameCountMax Maximum number of Dota 2 games. (optional)
     * @param d2WinCountMin Minimum number of Dota 2 wins. (optional)
     * @param d2WinCountMax Maximum number of Dota 2 wins. (optional)
     * @param d2BehaviorMin Minimum number of Dota 2 behavior. (optional)
     * @param d2BehaviorMax Maximum number of Dota 2 behavior. (optional)
     * @param faceitLvlMin Minimum FACEIT level. (optional)
     * @param faceitLvlMax Maximum FACEIT level. (optional)
     * @param pointsMin Minimum number of Steam points. (optional)
     * @param pointsMax Maximum number of Steam points. (optional)
     * @param relevantGmin Minimum number of relevant games. (optional)
     * @param relevantGmax Maximum number of relevant games. (optional)
     * @param lastTransDate How old is last transaction. (optional)
     * @param lastTransDatePeriod In what notation is time measured. (optional)
     * @param lastTransDateLater How new is last transaction. (optional)
     * @param lastTransDatePeriodLater In what notation is time measured. (optional)
     * @param noTrans Has no transactions. (optional)
     * @param trans Has transactions. (optional)
     * @param giftsPurchaseMin Minimum amount spent on gifts. (optional)
     * @param giftsPurchaseMax Maximum amount spent on gifts. (optional)
     * @param refundsPurchaseMin Minimum amount of refunds. (optional)
     * @param refundsPurchaseMax Minimum amount of refunds. (optional)
     * @param ingamePurchaseMin Minimum spend amount on in-game purchases. (optional)
     * @param ingamePurchaseMax Maximum spend amount on in-game purchases. (optional)
     * @param gamesPurchaseMin Minimum spend amount on all purchases. (optional)
     * @param gamesPurchaseMax Maximum spend amount on all purchases. (optional)
     * @param purchaseMin Minimum spend amount on all purchases. (optional)
     * @param purchaseMax Maximum spend amount on all purchases. (optional)
     * @param hasActivatedKeys Has activated keys. (optional)
     * @param eloMin Minimum Premier ELO in CS2. (optional)
     * @param eloMax Maximum Premier ELO in CS2. (optional)
     * @param cs2MapRank Map for rank in CS2. (optional)
     * @param cs2MapRmin Minimum rank in CS2 on a certain map. (optional)
     * @param cs2MapRmax Maximum rank in CS2 on a certain map. (optional)
     * @param hasFaceit Has FACEIT account. (optional)
     * @param faceitCsgoLvlMin Minimum FACEIT level. (optional)
     * @param faceitCsgoLvlMax Maximum FACEIT level. (optional)
     * @param rustDeathsMin Minimum number of Rust deaths (optional)
     * @param rustDeathsMax Maximum number of Rust deaths (optional)
     * @param rustKillsMin Minimum number of Rust kills (optional)
     * @param rustKillsMax Maximum number of Rust kills (optional)
     * @param d2LastMatchDate How old is last match of Dota 2. (optional)
     * @param d2LastMatchDatePeriod In what notation is time measured. (optional)
     * @param cardsMin Minimum number of available to collect trading cards. (optional)
     * @param cardsMax Maximum number of available to collect trading cards. (optional)
     * @param cardsGamesMin Minimum number of available games with available to collect trading cards. (optional)
     * @param cardsGamesMax Maximum number of available games with available to collect trading cards. (optional)
     * @param skipVacInv Ignore inventory value if game has VAC ban. (optional)
     * @return API response as CategorySteamResponse
     * @throws LolzteamException on API errors
     */
    public CategorySteamResponse categorySteam(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailType, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, String itemDomain, java.util.List<Long> game, JsonNode hoursPlayed, JsonNode hoursPlayedMax, Long eg, java.util.List<Long> vac, Boolean vacSkipGameCheck, String rt, JsonNode tradeBan, JsonNode tradeLimit, Long daybreak, JsonNode limit, JsonNode mafile, Long reg, String regPeriod, Long lmin, Long lmax, Long rmin, Long rmax, Long wingmanRmin, Long wingmanRmax, Boolean noVac, JsonNode mmBan, Long balanceMin, Long balanceMax, Long invGame, Double invMin, Double invMax, Long friendsMin, Long friendsMax, Long gmin, Long gmax, Long winCountMin, Long winCountMax, java.util.List<Long> medalId, Boolean medalOperatorOr, Long medalMin, Long medalMax, java.util.List<String> gift, Long giftMin, Long giftMax, Long recentlyHoursMin, Long recentlyHoursMax, java.util.List<String> country, java.util.List<String> notCountry, Long cs2ProfileRankMin, Long cs2ProfileRankMax, Long solommrMin, Long solommrMax, Long d2GameCountMin, Long d2GameCountMax, Long d2WinCountMin, Long d2WinCountMax, Long d2BehaviorMin, Long d2BehaviorMax, Long faceitLvlMin, Long faceitLvlMax, Long pointsMin, Long pointsMax, Long relevantGmin, Long relevantGmax, Long lastTransDate, String lastTransDatePeriod, Long lastTransDateLater, JsonNode lastTransDatePeriodLater, Boolean noTrans, Boolean trans, Double giftsPurchaseMin, Double giftsPurchaseMax, Double refundsPurchaseMin, Double refundsPurchaseMax, Double ingamePurchaseMin, Double ingamePurchaseMax, Double gamesPurchaseMin, Double gamesPurchaseMax, Double purchaseMin, Double purchaseMax, JsonNode hasActivatedKeys, Long eloMin, Long eloMax, Long cs2MapRank, Long cs2MapRmin, Long cs2MapRmax, JsonNode hasFaceit, Long faceitCsgoLvlMin, Long faceitCsgoLvlMax, Long rustDeathsMin, Long rustDeathsMax, Long rustKillsMin, Long rustKillsMax, Long d2LastMatchDate, String d2LastMatchDatePeriod, Long cardsMin, Long cardsMax, Long cardsGamesMin, Long cardsGamesMax, Boolean skipVacInv) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        if (hoursPlayed != null) {
            query.add(new String[]{"hours_played", String.valueOf(hoursPlayed)});
        }
        if (hoursPlayedMax != null) {
            query.add(new String[]{"hours_played_max", String.valueOf(hoursPlayedMax)});
        }
        if (eg != null) {
            query.add(new String[]{"eg", String.valueOf(eg)});
        }
        if (vac != null) {
            for (Object item : vac) {
                query.add(new String[]{"vac[]", String.valueOf(item)});
            }
        }
        if (vacSkipGameCheck != null) {
            query.add(new String[]{"vac_skip_game_check", String.valueOf(vacSkipGameCheck)});
        }
        if (rt != null) {
            query.add(new String[]{"rt", String.valueOf(rt)});
        }
        if (tradeBan != null) {
            query.add(new String[]{"trade_ban", String.valueOf(tradeBan)});
        }
        if (tradeLimit != null) {
            query.add(new String[]{"trade_limit", String.valueOf(tradeLimit)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        if (mafile != null) {
            query.add(new String[]{"mafile", String.valueOf(mafile)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (lmin != null) {
            query.add(new String[]{"lmin", String.valueOf(lmin)});
        }
        if (lmax != null) {
            query.add(new String[]{"lmax", String.valueOf(lmax)});
        }
        if (rmin != null) {
            query.add(new String[]{"rmin", String.valueOf(rmin)});
        }
        if (rmax != null) {
            query.add(new String[]{"rmax", String.valueOf(rmax)});
        }
        if (wingmanRmin != null) {
            query.add(new String[]{"wingman_rmin", String.valueOf(wingmanRmin)});
        }
        if (wingmanRmax != null) {
            query.add(new String[]{"wingman_rmax", String.valueOf(wingmanRmax)});
        }
        if (noVac != null) {
            query.add(new String[]{"no_vac", String.valueOf(noVac)});
        }
        if (mmBan != null) {
            query.add(new String[]{"mm_ban", String.valueOf(mmBan)});
        }
        if (balanceMin != null) {
            query.add(new String[]{"balance_min", String.valueOf(balanceMin)});
        }
        if (balanceMax != null) {
            query.add(new String[]{"balance_max", String.valueOf(balanceMax)});
        }
        if (invGame != null) {
            query.add(new String[]{"inv_game", String.valueOf(invGame)});
        }
        if (invMin != null) {
            query.add(new String[]{"inv_min", String.valueOf(invMin)});
        }
        if (invMax != null) {
            query.add(new String[]{"inv_max", String.valueOf(invMax)});
        }
        if (friendsMin != null) {
            query.add(new String[]{"friends_min", String.valueOf(friendsMin)});
        }
        if (friendsMax != null) {
            query.add(new String[]{"friends_max", String.valueOf(friendsMax)});
        }
        if (gmin != null) {
            query.add(new String[]{"gmin", String.valueOf(gmin)});
        }
        if (gmax != null) {
            query.add(new String[]{"gmax", String.valueOf(gmax)});
        }
        if (winCountMin != null) {
            query.add(new String[]{"win_count_min", String.valueOf(winCountMin)});
        }
        if (winCountMax != null) {
            query.add(new String[]{"win_count_max", String.valueOf(winCountMax)});
        }
        if (medalId != null) {
            for (Object item : medalId) {
                query.add(new String[]{"medal_id[]", String.valueOf(item)});
            }
        }
        if (medalOperatorOr != null) {
            query.add(new String[]{"medal_operator_or", String.valueOf(medalOperatorOr)});
        }
        if (medalMin != null) {
            query.add(new String[]{"medal_min", String.valueOf(medalMin)});
        }
        if (medalMax != null) {
            query.add(new String[]{"medal_max", String.valueOf(medalMax)});
        }
        if (gift != null) {
            for (Object item : gift) {
                query.add(new String[]{"gift[]", String.valueOf(item)});
            }
        }
        if (giftMin != null) {
            query.add(new String[]{"gift_min", String.valueOf(giftMin)});
        }
        if (giftMax != null) {
            query.add(new String[]{"gift_max", String.valueOf(giftMax)});
        }
        if (recentlyHoursMin != null) {
            query.add(new String[]{"recently_hours_min", String.valueOf(recentlyHoursMin)});
        }
        if (recentlyHoursMax != null) {
            query.add(new String[]{"recently_hours_max", String.valueOf(recentlyHoursMax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (cs2ProfileRankMin != null) {
            query.add(new String[]{"cs2_profile_rank_min", String.valueOf(cs2ProfileRankMin)});
        }
        if (cs2ProfileRankMax != null) {
            query.add(new String[]{"cs2_profile_rank_max", String.valueOf(cs2ProfileRankMax)});
        }
        if (solommrMin != null) {
            query.add(new String[]{"solommr_min", String.valueOf(solommrMin)});
        }
        if (solommrMax != null) {
            query.add(new String[]{"solommr_max", String.valueOf(solommrMax)});
        }
        if (d2GameCountMin != null) {
            query.add(new String[]{"d2_game_count_min", String.valueOf(d2GameCountMin)});
        }
        if (d2GameCountMax != null) {
            query.add(new String[]{"d2_game_count_max", String.valueOf(d2GameCountMax)});
        }
        if (d2WinCountMin != null) {
            query.add(new String[]{"d2_win_count_min", String.valueOf(d2WinCountMin)});
        }
        if (d2WinCountMax != null) {
            query.add(new String[]{"d2_win_count_max", String.valueOf(d2WinCountMax)});
        }
        if (d2BehaviorMin != null) {
            query.add(new String[]{"d2_behavior_min", String.valueOf(d2BehaviorMin)});
        }
        if (d2BehaviorMax != null) {
            query.add(new String[]{"d2_behavior_max", String.valueOf(d2BehaviorMax)});
        }
        if (faceitLvlMin != null) {
            query.add(new String[]{"faceit_lvl_min", String.valueOf(faceitLvlMin)});
        }
        if (faceitLvlMax != null) {
            query.add(new String[]{"faceit_lvl_max", String.valueOf(faceitLvlMax)});
        }
        if (pointsMin != null) {
            query.add(new String[]{"points_min", String.valueOf(pointsMin)});
        }
        if (pointsMax != null) {
            query.add(new String[]{"points_max", String.valueOf(pointsMax)});
        }
        if (relevantGmin != null) {
            query.add(new String[]{"relevant_gmin", String.valueOf(relevantGmin)});
        }
        if (relevantGmax != null) {
            query.add(new String[]{"relevant_gmax", String.valueOf(relevantGmax)});
        }
        if (lastTransDate != null) {
            query.add(new String[]{"last_trans_date", String.valueOf(lastTransDate)});
        }
        if (lastTransDatePeriod != null) {
            query.add(new String[]{"last_trans_date_period", String.valueOf(lastTransDatePeriod)});
        }
        if (lastTransDateLater != null) {
            query.add(new String[]{"last_trans_date_later", String.valueOf(lastTransDateLater)});
        }
        if (lastTransDatePeriodLater != null) {
            query.add(new String[]{"last_trans_date_period_later", String.valueOf(lastTransDatePeriodLater)});
        }
        if (noTrans != null) {
            query.add(new String[]{"no_trans", String.valueOf(noTrans)});
        }
        if (trans != null) {
            query.add(new String[]{"trans", String.valueOf(trans)});
        }
        if (giftsPurchaseMin != null) {
            query.add(new String[]{"gifts_purchase_min", String.valueOf(giftsPurchaseMin)});
        }
        if (giftsPurchaseMax != null) {
            query.add(new String[]{"gifts_purchase_max", String.valueOf(giftsPurchaseMax)});
        }
        if (refundsPurchaseMin != null) {
            query.add(new String[]{"refunds_purchase_min", String.valueOf(refundsPurchaseMin)});
        }
        if (refundsPurchaseMax != null) {
            query.add(new String[]{"refunds_purchase_max", String.valueOf(refundsPurchaseMax)});
        }
        if (ingamePurchaseMin != null) {
            query.add(new String[]{"ingame_purchase_min", String.valueOf(ingamePurchaseMin)});
        }
        if (ingamePurchaseMax != null) {
            query.add(new String[]{"ingame_purchase_max", String.valueOf(ingamePurchaseMax)});
        }
        if (gamesPurchaseMin != null) {
            query.add(new String[]{"games_purchase_min", String.valueOf(gamesPurchaseMin)});
        }
        if (gamesPurchaseMax != null) {
            query.add(new String[]{"games_purchase_max", String.valueOf(gamesPurchaseMax)});
        }
        if (purchaseMin != null) {
            query.add(new String[]{"purchase_min", String.valueOf(purchaseMin)});
        }
        if (purchaseMax != null) {
            query.add(new String[]{"purchase_max", String.valueOf(purchaseMax)});
        }
        if (hasActivatedKeys != null) {
            query.add(new String[]{"has_activated_keys", String.valueOf(hasActivatedKeys)});
        }
        if (eloMin != null) {
            query.add(new String[]{"elo_min", String.valueOf(eloMin)});
        }
        if (eloMax != null) {
            query.add(new String[]{"elo_max", String.valueOf(eloMax)});
        }
        if (cs2MapRank != null) {
            query.add(new String[]{"cs2_map_rank", String.valueOf(cs2MapRank)});
        }
        if (cs2MapRmin != null) {
            query.add(new String[]{"cs2_map_rmin", String.valueOf(cs2MapRmin)});
        }
        if (cs2MapRmax != null) {
            query.add(new String[]{"cs2_map_rmax", String.valueOf(cs2MapRmax)});
        }
        if (hasFaceit != null) {
            query.add(new String[]{"has_faceit", String.valueOf(hasFaceit)});
        }
        if (faceitCsgoLvlMin != null) {
            query.add(new String[]{"faceit_csgo_lvl_min", String.valueOf(faceitCsgoLvlMin)});
        }
        if (faceitCsgoLvlMax != null) {
            query.add(new String[]{"faceit_csgo_lvl_max", String.valueOf(faceitCsgoLvlMax)});
        }
        if (rustDeathsMin != null) {
            query.add(new String[]{"rust_deaths_min", String.valueOf(rustDeathsMin)});
        }
        if (rustDeathsMax != null) {
            query.add(new String[]{"rust_deaths_max", String.valueOf(rustDeathsMax)});
        }
        if (rustKillsMin != null) {
            query.add(new String[]{"rust_kills_min", String.valueOf(rustKillsMin)});
        }
        if (rustKillsMax != null) {
            query.add(new String[]{"rust_kills_max", String.valueOf(rustKillsMax)});
        }
        if (d2LastMatchDate != null) {
            query.add(new String[]{"d2_last_match_date", String.valueOf(d2LastMatchDate)});
        }
        if (d2LastMatchDatePeriod != null) {
            query.add(new String[]{"d2_last_match_date_period", String.valueOf(d2LastMatchDatePeriod)});
        }
        if (cardsMin != null) {
            query.add(new String[]{"cards_min", String.valueOf(cardsMin)});
        }
        if (cardsMax != null) {
            query.add(new String[]{"cards_max", String.valueOf(cardsMax)});
        }
        if (cardsGamesMin != null) {
            query.add(new String[]{"cards_games_min", String.valueOf(cardsGamesMin)});
        }
        if (cardsGamesMax != null) {
            query.add(new String[]{"cards_games_max", String.valueOf(cardsGamesMax)});
        }
        if (skipVacInv != null) {
            query.add(new String[]{"skip_vac_inv", String.valueOf(skipVacInv)});
        }
        return client.requestSearch(
            "get",
            "/steam",
            query,
            null,
            CategorySteamResponse.class);
    }

    /**
     * Supercell
     * <p>{@code GET /supercell}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param eg Guarantee type. (optional)
     * @param tel Has linked mobile. (optional)
     * @param brawlLevelMin Minimum Brawl Stars level. (optional)
     * @param brawlLevelMax Maximum Brawl Stars level. (optional)
     * @param brawlCupMin Minimum number of Brawl Stars trophies. (optional)
     * @param brawlCupMax Maximum number of Brawl Stars trophies. (optional)
     * @param brawlWinsMin Minimum number of Brawl Stars wins. (optional)
     * @param brawlWinsMax Maximum number of Brawl Stars wins. (optional)
     * @param brawlPass Has Brawl Pass. (optional)
     * @param brawler List of brawlers. (optional)
     * @param brawlersMin Minimum number of brawlers. (optional)
     * @param brawlersMax Maximum number of brawlers. (optional)
     * @param legendaryBrawlersMin Minimum number of legendary brawlers. (optional)
     * @param legendaryBrawlersMax Maximum number of legendary brawlers. (optional)
     * @param royaleLevelMin Minimum Clash Royale level. (optional)
     * @param royaleLevelMax Maximum Clash Royale level. (optional)
     * @param royaleCupMin Minimum number of Clash Royale trophies. (optional)
     * @param royaleCupMax Maximum number of Clash Royale trophies. (optional)
     * @param royaleWinsMin Minimum number of Clash Royale wins. (optional)
     * @param royaleWinsMax Maximum number of Clash Royale wins. (optional)
     * @param kingLevelMin Minimum King level in Clash Royale. (optional)
     * @param kingLevelMax Maximum King level in Clash Royale. (optional)
     * @param royalePass Has Royale Pass. (optional)
     * @param clashLevelMin Minimum Clash of Clans level. (optional)
     * @param clashLevelMax Maximum Clash of Clans level. (optional)
     * @param clashCupMin Minimum number of Clash of Clans trophies. (optional)
     * @param clashCupMax Maximum number of Clash of Clans trophies. (optional)
     * @param clashWinsMin Minimum number of Clash of Clans wins. (optional)
     * @param clashWinsMax Maximum number of Clash of Clans wins. (optional)
     * @param clashPass Has Battle Pass. (optional)
     * @param totalHeroesLevelMin Minimum total heroes level count in Clash of Clans. (optional)
     * @param totalHeroesLevelMax Maximum total heroes level count in Clash of Clans. (optional)
     * @param totalTroopsLevelMin Minimum total troops level count in Clash of Clans. (optional)
     * @param totalTroopsLevelMax Maximum total troops level count in Clash of Clans. (optional)
     * @param totalSpellsLevelMin Minimum total spells level count in Clash of Clans. (optional)
     * @param totalSpellsLevelMax Maximum total spells level count in Clash of Clans. (optional)
     * @param totalBuilderHeroesLevelMin Minimum total builder village heroes level count in Clash of Clans. (optional)
     * @param totalBuilderHeroesLevelMax Maximum total builder village heroes level count in Clash of Clans. (optional)
     * @param totalBuilderTroopsLevelMin Minimum total builder village troops level count in Clash of Clans. (optional)
     * @param totalBuilderTroopsLevelMax Maximum total builder village troops level count in Clash of Clans. (optional)
     * @param townHallLevelMin Minimum level of town hall. (optional)
     * @param townHallLevelMax Maximum level of town hall. (optional)
     * @param builderHallLevelMin Minimum level of builder hall. (optional)
     * @param builderHallLevelMax Maximum level of builder hall. (optional)
     * @param builderHallCupMin Minimum number of builder hall cups. (optional)
     * @param builderHallCupMax Maximum number of builder hall cups. (optional)
     * @param creationYearMin Minimum account creation year (e.g. 2023). (optional)
     * @param creationYearMax Maximum account creation year (e.g. 2024). (optional)
     * @return API response as CategorySupercellResponse
     * @throws LolzteamException on API errors
     */
    public CategorySupercellResponse categorySupercell(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, Long daybreak, java.util.List<String> emailType, String itemDomain, Long eg, JsonNode tel, Long brawlLevelMin, Long brawlLevelMax, Long brawlCupMin, Long brawlCupMax, Long brawlWinsMin, Long brawlWinsMax, JsonNode brawlPass, java.util.List<String> brawler, Long brawlersMin, Long brawlersMax, Long legendaryBrawlersMin, Long legendaryBrawlersMax, Long royaleLevelMin, Long royaleLevelMax, Long royaleCupMin, Long royaleCupMax, Long royaleWinsMin, Long royaleWinsMax, Long kingLevelMin, Long kingLevelMax, JsonNode royalePass, Long clashLevelMin, Long clashLevelMax, Long clashCupMin, Long clashCupMax, Long clashWinsMin, Long clashWinsMax, JsonNode clashPass, Long totalHeroesLevelMin, Long totalHeroesLevelMax, Long totalTroopsLevelMin, Long totalTroopsLevelMax, Long totalSpellsLevelMin, Long totalSpellsLevelMax, Long totalBuilderHeroesLevelMin, Long totalBuilderHeroesLevelMax, Long totalBuilderTroopsLevelMin, Long totalBuilderTroopsLevelMax, Long townHallLevelMin, Long townHallLevelMax, Long builderHallLevelMin, Long builderHallLevelMax, Long builderHallCupMin, Long builderHallCupMax, Long creationYearMin, Long creationYearMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (eg != null) {
            query.add(new String[]{"eg", String.valueOf(eg)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (brawlLevelMin != null) {
            query.add(new String[]{"brawl_level_min", String.valueOf(brawlLevelMin)});
        }
        if (brawlLevelMax != null) {
            query.add(new String[]{"brawl_level_max", String.valueOf(brawlLevelMax)});
        }
        if (brawlCupMin != null) {
            query.add(new String[]{"brawl_cup_min", String.valueOf(brawlCupMin)});
        }
        if (brawlCupMax != null) {
            query.add(new String[]{"brawl_cup_max", String.valueOf(brawlCupMax)});
        }
        if (brawlWinsMin != null) {
            query.add(new String[]{"brawl_wins_min", String.valueOf(brawlWinsMin)});
        }
        if (brawlWinsMax != null) {
            query.add(new String[]{"brawl_wins_max", String.valueOf(brawlWinsMax)});
        }
        if (brawlPass != null) {
            query.add(new String[]{"brawl_pass", String.valueOf(brawlPass)});
        }
        if (brawler != null) {
            for (Object item : brawler) {
                query.add(new String[]{"brawler[]", String.valueOf(item)});
            }
        }
        if (brawlersMin != null) {
            query.add(new String[]{"brawlers_min", String.valueOf(brawlersMin)});
        }
        if (brawlersMax != null) {
            query.add(new String[]{"brawlers_max", String.valueOf(brawlersMax)});
        }
        if (legendaryBrawlersMin != null) {
            query.add(new String[]{"legendary_brawlers_min", String.valueOf(legendaryBrawlersMin)});
        }
        if (legendaryBrawlersMax != null) {
            query.add(new String[]{"legendary_brawlers_max", String.valueOf(legendaryBrawlersMax)});
        }
        if (royaleLevelMin != null) {
            query.add(new String[]{"royale_level_min", String.valueOf(royaleLevelMin)});
        }
        if (royaleLevelMax != null) {
            query.add(new String[]{"royale_level_max", String.valueOf(royaleLevelMax)});
        }
        if (royaleCupMin != null) {
            query.add(new String[]{"royale_cup_min", String.valueOf(royaleCupMin)});
        }
        if (royaleCupMax != null) {
            query.add(new String[]{"royale_cup_max", String.valueOf(royaleCupMax)});
        }
        if (royaleWinsMin != null) {
            query.add(new String[]{"royale_wins_min", String.valueOf(royaleWinsMin)});
        }
        if (royaleWinsMax != null) {
            query.add(new String[]{"royale_wins_max", String.valueOf(royaleWinsMax)});
        }
        if (kingLevelMin != null) {
            query.add(new String[]{"king_level_min", String.valueOf(kingLevelMin)});
        }
        if (kingLevelMax != null) {
            query.add(new String[]{"king_level_max", String.valueOf(kingLevelMax)});
        }
        if (royalePass != null) {
            query.add(new String[]{"royale_pass", String.valueOf(royalePass)});
        }
        if (clashLevelMin != null) {
            query.add(new String[]{"clash_level_min", String.valueOf(clashLevelMin)});
        }
        if (clashLevelMax != null) {
            query.add(new String[]{"clash_level_max", String.valueOf(clashLevelMax)});
        }
        if (clashCupMin != null) {
            query.add(new String[]{"clash_cup_min", String.valueOf(clashCupMin)});
        }
        if (clashCupMax != null) {
            query.add(new String[]{"clash_cup_max", String.valueOf(clashCupMax)});
        }
        if (clashWinsMin != null) {
            query.add(new String[]{"clash_wins_min", String.valueOf(clashWinsMin)});
        }
        if (clashWinsMax != null) {
            query.add(new String[]{"clash_wins_max", String.valueOf(clashWinsMax)});
        }
        if (clashPass != null) {
            query.add(new String[]{"clash_pass", String.valueOf(clashPass)});
        }
        if (totalHeroesLevelMin != null) {
            query.add(new String[]{"total_heroes_level_min", String.valueOf(totalHeroesLevelMin)});
        }
        if (totalHeroesLevelMax != null) {
            query.add(new String[]{"total_heroes_level_max", String.valueOf(totalHeroesLevelMax)});
        }
        if (totalTroopsLevelMin != null) {
            query.add(new String[]{"total_troops_level_min", String.valueOf(totalTroopsLevelMin)});
        }
        if (totalTroopsLevelMax != null) {
            query.add(new String[]{"total_troops_level_max", String.valueOf(totalTroopsLevelMax)});
        }
        if (totalSpellsLevelMin != null) {
            query.add(new String[]{"total_spells_level_min", String.valueOf(totalSpellsLevelMin)});
        }
        if (totalSpellsLevelMax != null) {
            query.add(new String[]{"total_spells_level_max", String.valueOf(totalSpellsLevelMax)});
        }
        if (totalBuilderHeroesLevelMin != null) {
            query.add(new String[]{"total_builder_heroes_level_min", String.valueOf(totalBuilderHeroesLevelMin)});
        }
        if (totalBuilderHeroesLevelMax != null) {
            query.add(new String[]{"total_builder_heroes_level_max", String.valueOf(totalBuilderHeroesLevelMax)});
        }
        if (totalBuilderTroopsLevelMin != null) {
            query.add(new String[]{"total_builder_troops_level_min", String.valueOf(totalBuilderTroopsLevelMin)});
        }
        if (totalBuilderTroopsLevelMax != null) {
            query.add(new String[]{"total_builder_troops_level_max", String.valueOf(totalBuilderTroopsLevelMax)});
        }
        if (townHallLevelMin != null) {
            query.add(new String[]{"town_hall_level_min", String.valueOf(townHallLevelMin)});
        }
        if (townHallLevelMax != null) {
            query.add(new String[]{"town_hall_level_max", String.valueOf(townHallLevelMax)});
        }
        if (builderHallLevelMin != null) {
            query.add(new String[]{"builder_hall_level_min", String.valueOf(builderHallLevelMin)});
        }
        if (builderHallLevelMax != null) {
            query.add(new String[]{"builder_hall_level_max", String.valueOf(builderHallLevelMax)});
        }
        if (builderHallCupMin != null) {
            query.add(new String[]{"builder_hall_cup_min", String.valueOf(builderHallCupMin)});
        }
        if (builderHallCupMax != null) {
            query.add(new String[]{"builder_hall_cup_max", String.valueOf(builderHallCupMax)});
        }
        if (creationYearMin != null) {
            query.add(new String[]{"creation_year_min", String.valueOf(creationYearMin)});
        }
        if (creationYearMax != null) {
            query.add(new String[]{"creation_year_max", String.valueOf(creationYearMax)});
        }
        return client.requestSearch(
            "get",
            "/supercell",
            query,
            null,
            CategorySupercellResponse.class);
    }

    /**
     * Telegram
     * <p>{@code GET /telegram}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param spam Has a spam ban. (optional)
     * @param password Has a cloud password. (optional)
     * @param premium Has a premium subscription. (optional)
     * @param premiumExpiration When premium subscription will be active (optional)
     * @param premiumExpirationPeriod In what notation is time measured (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param minChannels Minimum number of channels. (optional)
     * @param maxChannels Maximum number of channels. (optional)
     * @param minChats Minimum number of chats. (optional)
     * @param maxChats Maximum number of chats. (optional)
     * @param minConversations Minimum number of conversations. (optional)
     * @param maxConversations Maximum number of conversations. (optional)
     * @param minAdmin Minimum number of channels, where account is administrator/owner. (optional)
     * @param maxAdmin Maximum number of channels, where account is administrator/owner. (optional)
     * @param minAdminSub Minimum number of subscribers in channel, where account is administrator/owner. (optional)
     * @param maxAdminSub Maximum number of subscribers in channel, where account is administrator/owner. (optional)
     * @param digMin Minimum number of digits in ID. (optional)
     * @param digMax Maximum number of digits in ID. (optional)
     * @param minContacts Minimum number of contacts. (optional)
     * @param maxContacts Maximum number of contacts. (optional)
     * @param minStars Minimum number of Telegram Stars. (optional)
     * @param maxStars Maximum number of Telegram Stars. (optional)
     * @param birthday Birthday was X time before. (optional)
     * @param birthdayPeriod In what notation is time measured. (optional)
     * @param birthdayAfter Birthday was X time after. (optional)
     * @param birthdayAfterPeriod In what notation is time measured. (optional)
     * @param minId Minimum ID of account, will be rounded down till nearest 10k. Available if your balance is higher than 100000 RUB. (optional)
     * @param maxId Maximum ID of account, will be rounded down till nearest 10k. Available if your balance is higher than 100000 RUB. (optional)
     * @param allowGeoSpamblock Allow geo spam block in search with spam=no. (optional)
     * @param minGifts Minimum number of Telegram gifts on account. (optional)
     * @param maxGifts Maximum number of Telegram gifts on account. (optional)
     * @param minNftGifts Minimum number of Telegram NFT gifts on account. (optional)
     * @param maxNftGifts Maximum number of Telegram NFT gifts on account. (optional)
     * @param minGiftsStars Minimum value of all Stars gifts. (optional)
     * @param maxGiftsStars Maximum value of all Stars gifts. (optional)
     * @param minGiftsConvertStars Minimum value of all Stars gifts after convert. (optional)
     * @param maxGiftsConvertStars Maximum value of all Stars gifts after convert. (optional)
     * @param dcId List of allowed DC ID. (optional)
     * @param notDcId List of disallowed DC ID. (optional)
     * @param email Has linked email. (optional)
     * @param minBots Minimum number of bots. (optional)
     * @param maxBots Maximum number of bots. (optional)
     * @param minBotActiveUsers Minimum active users in bot. (optional)
     * @param maxBotActiveUsers Maximum active users in bot. (optional)
     * @return API response as CategoryTelegramResponse
     * @throws LolzteamException on API errors
     */
    public CategoryTelegramResponse categoryTelegram(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, JsonNode spam, JsonNode password, String premium, Long premiumExpiration, String premiumExpirationPeriod, java.util.List<String> country, java.util.List<String> notCountry, Long daybreak, Long minChannels, Long maxChannels, Long minChats, Long maxChats, Long minConversations, Long maxConversations, Long minAdmin, Long maxAdmin, Long minAdminSub, Long maxAdminSub, Long digMin, Long digMax, Long minContacts, Long maxContacts, Long minStars, Long maxStars, Long birthday, String birthdayPeriod, Long birthdayAfter, String birthdayAfterPeriod, Long minId, Long maxId, Boolean allowGeoSpamblock, Long minGifts, Long maxGifts, Long minNftGifts, Long maxNftGifts, Long minGiftsStars, Long maxGiftsStars, Long minGiftsConvertStars, Long maxGiftsConvertStars, java.util.List<Long> dcId, java.util.List<Long> notDcId, String email, Long minBots, Long maxBots, Long minBotActiveUsers, Long maxBotActiveUsers) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (spam != null) {
            query.add(new String[]{"spam", String.valueOf(spam)});
        }
        if (password != null) {
            query.add(new String[]{"password", String.valueOf(password)});
        }
        if (premium != null) {
            query.add(new String[]{"premium", String.valueOf(premium)});
        }
        if (premiumExpiration != null) {
            query.add(new String[]{"premium_expiration", String.valueOf(premiumExpiration)});
        }
        if (premiumExpirationPeriod != null) {
            query.add(new String[]{"premium_expiration_period", String.valueOf(premiumExpirationPeriod)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (minChannels != null) {
            query.add(new String[]{"min_channels", String.valueOf(minChannels)});
        }
        if (maxChannels != null) {
            query.add(new String[]{"max_channels", String.valueOf(maxChannels)});
        }
        if (minChats != null) {
            query.add(new String[]{"min_chats", String.valueOf(minChats)});
        }
        if (maxChats != null) {
            query.add(new String[]{"max_chats", String.valueOf(maxChats)});
        }
        if (minConversations != null) {
            query.add(new String[]{"min_conversations", String.valueOf(minConversations)});
        }
        if (maxConversations != null) {
            query.add(new String[]{"max_conversations", String.valueOf(maxConversations)});
        }
        if (minAdmin != null) {
            query.add(new String[]{"min_admin", String.valueOf(minAdmin)});
        }
        if (maxAdmin != null) {
            query.add(new String[]{"max_admin", String.valueOf(maxAdmin)});
        }
        if (minAdminSub != null) {
            query.add(new String[]{"min_admin_sub", String.valueOf(minAdminSub)});
        }
        if (maxAdminSub != null) {
            query.add(new String[]{"max_admin_sub", String.valueOf(maxAdminSub)});
        }
        if (digMin != null) {
            query.add(new String[]{"dig_min", String.valueOf(digMin)});
        }
        if (digMax != null) {
            query.add(new String[]{"dig_max", String.valueOf(digMax)});
        }
        if (minContacts != null) {
            query.add(new String[]{"min_contacts", String.valueOf(minContacts)});
        }
        if (maxContacts != null) {
            query.add(new String[]{"max_contacts", String.valueOf(maxContacts)});
        }
        if (minStars != null) {
            query.add(new String[]{"min_stars", String.valueOf(minStars)});
        }
        if (maxStars != null) {
            query.add(new String[]{"max_stars", String.valueOf(maxStars)});
        }
        if (birthday != null) {
            query.add(new String[]{"birthday", String.valueOf(birthday)});
        }
        if (birthdayPeriod != null) {
            query.add(new String[]{"birthday_period", String.valueOf(birthdayPeriod)});
        }
        if (birthdayAfter != null) {
            query.add(new String[]{"birthday_after", String.valueOf(birthdayAfter)});
        }
        if (birthdayAfterPeriod != null) {
            query.add(new String[]{"birthday_after_period", String.valueOf(birthdayAfterPeriod)});
        }
        if (minId != null) {
            query.add(new String[]{"min_id", String.valueOf(minId)});
        }
        if (maxId != null) {
            query.add(new String[]{"max_id", String.valueOf(maxId)});
        }
        if (allowGeoSpamblock != null) {
            query.add(new String[]{"allow_geo_spamblock", String.valueOf(allowGeoSpamblock)});
        }
        if (minGifts != null) {
            query.add(new String[]{"min_gifts", String.valueOf(minGifts)});
        }
        if (maxGifts != null) {
            query.add(new String[]{"max_gifts", String.valueOf(maxGifts)});
        }
        if (minNftGifts != null) {
            query.add(new String[]{"min_nft_gifts", String.valueOf(minNftGifts)});
        }
        if (maxNftGifts != null) {
            query.add(new String[]{"max_nft_gifts", String.valueOf(maxNftGifts)});
        }
        if (minGiftsStars != null) {
            query.add(new String[]{"min_gifts_stars", String.valueOf(minGiftsStars)});
        }
        if (maxGiftsStars != null) {
            query.add(new String[]{"max_gifts_stars", String.valueOf(maxGiftsStars)});
        }
        if (minGiftsConvertStars != null) {
            query.add(new String[]{"min_gifts_convert_stars", String.valueOf(minGiftsConvertStars)});
        }
        if (maxGiftsConvertStars != null) {
            query.add(new String[]{"max_gifts_convert_stars", String.valueOf(maxGiftsConvertStars)});
        }
        if (dcId != null) {
            for (Object item : dcId) {
                query.add(new String[]{"dc_id[]", String.valueOf(item)});
            }
        }
        if (notDcId != null) {
            for (Object item : notDcId) {
                query.add(new String[]{"not_dc_id[]", String.valueOf(item)});
            }
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        if (minBots != null) {
            query.add(new String[]{"min_bots", String.valueOf(minBots)});
        }
        if (maxBots != null) {
            query.add(new String[]{"max_bots", String.valueOf(maxBots)});
        }
        if (minBotActiveUsers != null) {
            query.add(new String[]{"min_bot_active_users", String.valueOf(minBotActiveUsers)});
        }
        if (maxBotActiveUsers != null) {
            query.add(new String[]{"max_bot_active_users", String.valueOf(maxBotActiveUsers)});
        }
        return client.requestSearch(
            "get",
            "/telegram",
            query,
            null,
            CategoryTelegramResponse.class);
    }

    /**
     * TikTok
     * <p>{@code GET /tiktok}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @param followersMin Minimum number of followers. (optional)
     * @param followersMax Maximum number of followers. (optional)
     * @param postMin Minimum number of posts. (optional)
     * @param postMax Maximum number of posts. (optional)
     * @param likeMin Minimum number of likes. (optional)
     * @param likeMax Maximum number of likes. (optional)
     * @param coinsMin Minimum number of coins. (optional)
     * @param coinsMax Maximum number of coins. (optional)
     * @param cookieLogin Login by cookies. (optional)
     * @param verified Has verified. (optional)
     * @param email Has linked email. (optional)
     * @return API response as CategoryTikTokResponse
     * @throws LolzteamException on API errors
     */
    public CategoryTikTokResponse categoryTikTok(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String tel, Long reg, String regPeriod, Long followersMin, Long followersMax, Long postMin, Long postMax, Long likeMin, Long likeMax, Long coinsMin, Long coinsMax, JsonNode cookieLogin, String verified, String email) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        if (followersMin != null) {
            query.add(new String[]{"followers_min", String.valueOf(followersMin)});
        }
        if (followersMax != null) {
            query.add(new String[]{"followers_max", String.valueOf(followersMax)});
        }
        if (postMin != null) {
            query.add(new String[]{"post_min", String.valueOf(postMin)});
        }
        if (postMax != null) {
            query.add(new String[]{"post_max", String.valueOf(postMax)});
        }
        if (likeMin != null) {
            query.add(new String[]{"like_min", String.valueOf(likeMin)});
        }
        if (likeMax != null) {
            query.add(new String[]{"like_max", String.valueOf(likeMax)});
        }
        if (coinsMin != null) {
            query.add(new String[]{"coins_min", String.valueOf(coinsMin)});
        }
        if (coinsMax != null) {
            query.add(new String[]{"coins_max", String.valueOf(coinsMax)});
        }
        if (cookieLogin != null) {
            query.add(new String[]{"cookie_login", String.valueOf(cookieLogin)});
        }
        if (verified != null) {
            query.add(new String[]{"verified", String.valueOf(verified)});
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        return client.requestSearch(
            "get",
            "/tiktok",
            query,
            null,
            CategoryTikTokResponse.class);
    }

    /**
     * Uplay
     * <p>{@code GET /uplay}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param game List of games. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param gmin Minimum count of games. (optional)
     * @param gmax Maximum count of games. (optional)
     * @param subscription Name of subscription. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param r6LevelMin Minimum level in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6LevelMax Maximum level in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6RankMin Minimum rank points in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6RankMax Maximum rank points in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6OperatorsMin Minimum count of operators in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6OperatorsMax Maximum count of operators in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6Ban Is account banned in Tom Clancy's Rainbow Six Siege (optional)
     * @param r6Smin Minimum number of skins in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6Smax Maximum number of skins in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6Skin List of weapon skins in Tom Clancy's Rainbow Six Siege. (optional)
     * @param r6Operator List of operators in Tom Clancy's Rainbow Six Siege. (optional)
     * @param xboxConnected Xbox connected to account. (optional)
     * @param psnConnected PSN connected to account. (optional)
     * @param steamConnected Steam connected to account. (optional)
     * @param balanceMin Minimum balance. (optional)
     * @param balanceMax Maximum balance. (optional)
     * @param transactions Has transactions. (optional)
     * @param reg How old is the account. (optional)
     * @param regPeriod In what notation is time measured. (optional)
     * @return API response as CategoryUplayResponse
     * @throws LolzteamException on API errors
     */
    public CategoryUplayResponse categoryUplay(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, java.util.List<String> game, java.util.List<String> country, java.util.List<String> notCountry, Long daybreak, Long gmin, Long gmax, String subscription, Long subscriptionLength, String subscriptionPeriod, Long r6LevelMin, Long r6LevelMax, Long r6RankMin, Long r6RankMax, Long r6OperatorsMin, Long r6OperatorsMax, JsonNode r6Ban, Long r6Smin, Long r6Smax, java.util.List<String> r6Skin, java.util.List<String> r6Operator, JsonNode xboxConnected, JsonNode psnConnected, JsonNode steamConnected, Double balanceMin, Double balanceMax, JsonNode transactions, Long reg, String regPeriod) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (game != null) {
            for (Object item : game) {
                query.add(new String[]{"game[]", String.valueOf(item)});
            }
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (gmin != null) {
            query.add(new String[]{"gmin", String.valueOf(gmin)});
        }
        if (gmax != null) {
            query.add(new String[]{"gmax", String.valueOf(gmax)});
        }
        if (subscription != null) {
            query.add(new String[]{"subscription", String.valueOf(subscription)});
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (r6LevelMin != null) {
            query.add(new String[]{"r6_level_min", String.valueOf(r6LevelMin)});
        }
        if (r6LevelMax != null) {
            query.add(new String[]{"r6_level_max", String.valueOf(r6LevelMax)});
        }
        if (r6RankMin != null) {
            query.add(new String[]{"r6_rank_min", String.valueOf(r6RankMin)});
        }
        if (r6RankMax != null) {
            query.add(new String[]{"r6_rank_max", String.valueOf(r6RankMax)});
        }
        if (r6OperatorsMin != null) {
            query.add(new String[]{"r6_operators_min", String.valueOf(r6OperatorsMin)});
        }
        if (r6OperatorsMax != null) {
            query.add(new String[]{"r6_operators_max", String.valueOf(r6OperatorsMax)});
        }
        if (r6Ban != null) {
            query.add(new String[]{"r6_ban", String.valueOf(r6Ban)});
        }
        if (r6Smin != null) {
            query.add(new String[]{"r6_smin", String.valueOf(r6Smin)});
        }
        if (r6Smax != null) {
            query.add(new String[]{"r6_smax", String.valueOf(r6Smax)});
        }
        if (r6Skin != null) {
            for (Object item : r6Skin) {
                query.add(new String[]{"r6_skin[]", String.valueOf(item)});
            }
        }
        if (r6Operator != null) {
            for (Object item : r6Operator) {
                query.add(new String[]{"r6_operator[]", String.valueOf(item)});
            }
        }
        if (xboxConnected != null) {
            query.add(new String[]{"xbox_connected", String.valueOf(xboxConnected)});
        }
        if (psnConnected != null) {
            query.add(new String[]{"psn_connected", String.valueOf(psnConnected)});
        }
        if (steamConnected != null) {
            query.add(new String[]{"steam_connected", String.valueOf(steamConnected)});
        }
        if (balanceMin != null) {
            query.add(new String[]{"balance_min", String.valueOf(balanceMin)});
        }
        if (balanceMax != null) {
            query.add(new String[]{"balance_max", String.valueOf(balanceMax)});
        }
        if (transactions != null) {
            query.add(new String[]{"transactions", String.valueOf(transactions)});
        }
        if (reg != null) {
            query.add(new String[]{"reg", String.valueOf(reg)});
        }
        if (regPeriod != null) {
            query.add(new String[]{"reg_period", String.valueOf(regPeriod)});
        }
        return client.requestSearch(
            "get",
            "/uplay",
            query,
            null,
            CategoryUplayResponse.class);
    }

    /**
     * VPN
     * <p>{@code GET /vpn}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param service List of allowed VPN services. (optional)
     * @param subscriptionLength Length of subscription. (optional)
     * @param subscriptionPeriod In what notation is time measured. (optional)
     * @param autorenewal Is auto renewal enabled. (optional)
     * @return API response as CategoryVpnResponse
     * @throws LolzteamException on API errors
     */
    public CategoryVpnResponse categoryVpn(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> service, Long subscriptionLength, String subscriptionPeriod, String autorenewal) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (service != null) {
            for (Object item : service) {
                query.add(new String[]{"service[]", String.valueOf(item)});
            }
        }
        if (subscriptionLength != null) {
            query.add(new String[]{"subscription_length", String.valueOf(subscriptionLength)});
        }
        if (subscriptionPeriod != null) {
            query.add(new String[]{"subscription_period", String.valueOf(subscriptionPeriod)});
        }
        if (autorenewal != null) {
            query.add(new String[]{"autorenewal", String.valueOf(autorenewal)});
        }
        return client.requestSearch(
            "get",
            "/vpn",
            query,
            null,
            CategoryVpnResponse.class);
    }

    /**
     * Warface
     * <p>{@code GET /warface}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param rankMin Minimum rank. (optional)
     * @param rankMax Maximum rank. (optional)
     * @param bonusRankMin Minimum bonus rank. (optional)
     * @param bonusRankMax Maximum bonus rank. (optional)
     * @param tel Has linked mobile. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param kreditsMin Minimum amount of Kredits. (optional)
     * @param kreditsMax Maximum amount of Kredits. (optional)
     * @param totalKreditsMin Minimum total donated Kredits. (optional)
     * @param totalKreditsMax Maximum total donated Kredits. (optional)
     * @return API response as CategoryWarfaceResponse
     * @throws LolzteamException on API errors
     */
    public CategoryWarfaceResponse categoryWarface(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, Long rankMin, Long rankMax, Long bonusRankMin, Long bonusRankMax, String tel, Long daybreak, Long kreditsMin, Long kreditsMax, Long totalKreditsMin, Long totalKreditsMax) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (rankMin != null) {
            query.add(new String[]{"rank_min", String.valueOf(rankMin)});
        }
        if (rankMax != null) {
            query.add(new String[]{"rank_max", String.valueOf(rankMax)});
        }
        if (bonusRankMin != null) {
            query.add(new String[]{"bonus_rank_min", String.valueOf(bonusRankMin)});
        }
        if (bonusRankMax != null) {
            query.add(new String[]{"bonus_rank_max", String.valueOf(bonusRankMax)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (kreditsMin != null) {
            query.add(new String[]{"kredits_min", String.valueOf(kreditsMin)});
        }
        if (kreditsMax != null) {
            query.add(new String[]{"kredits_max", String.valueOf(kreditsMax)});
        }
        if (totalKreditsMin != null) {
            query.add(new String[]{"total_kredits_min", String.valueOf(totalKreditsMin)});
        }
        if (totalKreditsMax != null) {
            query.add(new String[]{"total_kredits_max", String.valueOf(totalKreditsMax)});
        }
        return client.requestSearch(
            "get",
            "/warface",
            query,
            null,
            CategoryWarfaceResponse.class);
    }

    /**
     * World of Tanks
     * <p>{@code GET /world-of-tanks}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param battlesMin Minimum number of battles. (optional)
     * @param battlesMax Maximum number of battles. (optional)
     * @param goldMin Minimum number of gold. (optional)
     * @param goldMax Maximum number of gold. (optional)
     * @param silverMin Minimum number of silver. (optional)
     * @param silverMax Maximum number of silver. (optional)
     * @param topMin Minimum number of top tanks. (optional)
     * @param topMax Maximum number of top tanks. (optional)
     * @param premMin Minimum number of premium tanks. (optional)
     * @param premMax Maximum number of premium tanks. (optional)
     * @param topPremMin Minimum number of top premium tanks. (optional)
     * @param topPremMax Maximum number of top premium tanks. (optional)
     * @param winPmin Minimum number of wins. (optional)
     * @param winPmax Maximum number of wins. (optional)
     * @param tank List of tanks. (optional)
     * @param region Region. (optional)
     * @param notRegion Exclude region. (optional)
     * @param premium Has a premium subscription. (optional)
     * @param premiumExpiration When premium subscription will be active (optional)
     * @param premiumExpirationPeriod In what notation is time measured (optional)
     * @param clan Has clan. (optional)
     * @param clanRole List of allowed clan role. (optional)
     * @param notClanRole List of disallowed clan role. (optional)
     * @param clanGoldMin Minimum number of gold in clan treasure. (optional)
     * @param clanGoldMax Maximum number of gold in clan treasure. (optional)
     * @param clanCreditsMin Minimum number of credits in clan treasure. (optional)
     * @param clanCreditsMax Maximum number of credits in clan treasure. (optional)
     * @param clanCrystalMin Minimum number of crystal in clan treasure. (optional)
     * @param clanCrystalMax Maximum number of crystal in clan treasure. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @return API response as CategoryWotResponse
     * @throws LolzteamException on API errors
     */
    public CategoryWotResponse categoryWot(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String tel, Long daybreak, Long battlesMin, Long battlesMax, Long goldMin, Long goldMax, Long silverMin, Long silverMax, Long topMin, Long topMax, Long premMin, Long premMax, Long topPremMin, Long topPremMax, Long winPmin, Long winPmax, java.util.List<Long> tank, java.util.List<String> region, java.util.List<String> notRegion, String premium, Long premiumExpiration, String premiumExpirationPeriod, String clan, java.util.List<String> clanRole, java.util.List<String> notClanRole, Long clanGoldMin, Long clanGoldMax, Long clanCreditsMin, Long clanCreditsMax, Long clanCrystalMin, Long clanCrystalMax, java.util.List<String> country, java.util.List<String> notCountry) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (battlesMin != null) {
            query.add(new String[]{"battles_min", String.valueOf(battlesMin)});
        }
        if (battlesMax != null) {
            query.add(new String[]{"battles_max", String.valueOf(battlesMax)});
        }
        if (goldMin != null) {
            query.add(new String[]{"gold_min", String.valueOf(goldMin)});
        }
        if (goldMax != null) {
            query.add(new String[]{"gold_max", String.valueOf(goldMax)});
        }
        if (silverMin != null) {
            query.add(new String[]{"silver_min", String.valueOf(silverMin)});
        }
        if (silverMax != null) {
            query.add(new String[]{"silver_max", String.valueOf(silverMax)});
        }
        if (topMin != null) {
            query.add(new String[]{"top_min", String.valueOf(topMin)});
        }
        if (topMax != null) {
            query.add(new String[]{"top_max", String.valueOf(topMax)});
        }
        if (premMin != null) {
            query.add(new String[]{"prem_min", String.valueOf(premMin)});
        }
        if (premMax != null) {
            query.add(new String[]{"prem_max", String.valueOf(premMax)});
        }
        if (topPremMin != null) {
            query.add(new String[]{"top_prem_min", String.valueOf(topPremMin)});
        }
        if (topPremMax != null) {
            query.add(new String[]{"top_prem_max", String.valueOf(topPremMax)});
        }
        if (winPmin != null) {
            query.add(new String[]{"win_pmin", String.valueOf(winPmin)});
        }
        if (winPmax != null) {
            query.add(new String[]{"win_pmax", String.valueOf(winPmax)});
        }
        if (tank != null) {
            for (Object item : tank) {
                query.add(new String[]{"tank[]", String.valueOf(item)});
            }
        }
        if (region != null) {
            for (Object item : region) {
                query.add(new String[]{"region[]", String.valueOf(item)});
            }
        }
        if (notRegion != null) {
            for (Object item : notRegion) {
                query.add(new String[]{"not_region[]", String.valueOf(item)});
            }
        }
        if (premium != null) {
            query.add(new String[]{"premium", String.valueOf(premium)});
        }
        if (premiumExpiration != null) {
            query.add(new String[]{"premium_expiration", String.valueOf(premiumExpiration)});
        }
        if (premiumExpirationPeriod != null) {
            query.add(new String[]{"premium_expiration_period", String.valueOf(premiumExpirationPeriod)});
        }
        if (clan != null) {
            query.add(new String[]{"clan", String.valueOf(clan)});
        }
        if (clanRole != null) {
            for (Object item : clanRole) {
                query.add(new String[]{"clan_role[]", String.valueOf(item)});
            }
        }
        if (notClanRole != null) {
            for (Object item : notClanRole) {
                query.add(new String[]{"not_clan_role[]", String.valueOf(item)});
            }
        }
        if (clanGoldMin != null) {
            query.add(new String[]{"clan_gold_min", String.valueOf(clanGoldMin)});
        }
        if (clanGoldMax != null) {
            query.add(new String[]{"clan_gold_max", String.valueOf(clanGoldMax)});
        }
        if (clanCreditsMin != null) {
            query.add(new String[]{"clan_credits_min", String.valueOf(clanCreditsMin)});
        }
        if (clanCreditsMax != null) {
            query.add(new String[]{"clan_credits_max", String.valueOf(clanCreditsMax)});
        }
        if (clanCrystalMin != null) {
            query.add(new String[]{"clan_crystal_min", String.valueOf(clanCrystalMin)});
        }
        if (clanCrystalMax != null) {
            query.add(new String[]{"clan_crystal_max", String.valueOf(clanCrystalMax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/world-of-tanks",
            query,
            null,
            CategoryWotResponse.class);
    }

    /**
     * WoT Blitz
     * <p>{@code GET /wot-blitz}</p>
     * @param page The number of the page to display results from. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param orderBy Order by. (optional)
     * @param tagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param publicTagId List of tag ids (Tag list is available via **GET /me**). (optional)
     * @param notPublicTagId List of tag ids that won't be included (Tag list is available via **GET /me**). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param userId Search accounts of user. (optional)
     * @param nsb Not sold before. (optional)
     * @param sb Sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param currency Currency in which the cost of the account will be searched. (optional)
     * @param emailLoginData Has email login data. (optional)
     * @param emailProvider Email provider. (optional)
     * @param notEmailProvider Email provider. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @param emailType Email type. (optional)
     * @param itemDomain Domain of native/autoreg email. (optional)
     * @param tel Has linked mobile. (optional)
     * @param daybreak Number of days the account has been offline. (optional)
     * @param battlesMin Minimum number of battles. (optional)
     * @param battlesMax Maximum number of battles. (optional)
     * @param goldMin Minimum number of gold. (optional)
     * @param goldMax Maximum number of gold. (optional)
     * @param silverMin Minimum number of silver. (optional)
     * @param silverMax Maximum number of silver. (optional)
     * @param topMin Minimum number of top tanks. (optional)
     * @param topMax Maximum number of top tanks. (optional)
     * @param premMin Minimum number of premium tanks. (optional)
     * @param premMax Maximum number of premium tanks. (optional)
     * @param topPremMin Minimum number of top premium tanks. (optional)
     * @param topPremMax Maximum number of top premium tanks. (optional)
     * @param winPmin Minimum number of wins. (optional)
     * @param winPmax Maximum number of wins. (optional)
     * @param tank List of tanks. (optional)
     * @param region Region. (optional)
     * @param notRegion Exclude region. (optional)
     * @param premium Has a premium subscription. (optional)
     * @param premiumExpiration When premium subscription will be active (optional)
     * @param premiumExpirationPeriod In what notation is time measured (optional)
     * @param clan Has clan. (optional)
     * @param clanRole List of allowed clan role. (optional)
     * @param notClanRole List of disallowed clan role. (optional)
     * @param clanGoldMin Minimum number of gold in clan treasure. (optional)
     * @param clanGoldMax Maximum number of gold in clan treasure. (optional)
     * @param clanCreditsMin Minimum number of credits in clan treasure. (optional)
     * @param clanCreditsMax Maximum number of credits in clan treasure. (optional)
     * @param clanCrystalMin Minimum number of crystal in clan treasure. (optional)
     * @param clanCrystalMax Maximum number of crystal in clan treasure. (optional)
     * @param country List of allowed countries. (optional)
     * @param notCountry List of disallowed countries. (optional)
     * @return API response as CategoryWotBlitzResponse
     * @throws LolzteamException on API errors
     */
    public CategoryWotBlitzResponse categoryWotBlitz(Long page, Long pmin, Long pmax, String title, String orderBy, java.util.List<Long> tagId, java.util.List<Long> notTagId, java.util.List<Long> publicTagId, java.util.List<Long> notPublicTagId, java.util.List<String> origin, java.util.List<String> notOrigin, Long userId, Boolean nsb, Boolean sb, Boolean nsbByMe, Boolean sbByMe, String currency, Boolean emailLoginData, java.util.List<String> emailProvider, String notEmailProvider, Boolean parseSameItemIds, java.util.List<String> emailType, String itemDomain, String tel, Long daybreak, Long battlesMin, Long battlesMax, Long goldMin, Long goldMax, Long silverMin, Long silverMax, Long topMin, Long topMax, Long premMin, Long premMax, Long topPremMin, Long topPremMax, Long winPmin, Long winPmax, java.util.List<Long> tank, java.util.List<String> region, java.util.List<String> notRegion, String premium, Long premiumExpiration, String premiumExpirationPeriod, String clan, java.util.List<String> clanRole, java.util.List<String> notClanRole, Long clanGoldMin, Long clanGoldMax, Long clanCreditsMin, Long clanCreditsMax, Long clanCrystalMin, Long clanCrystalMax, java.util.List<String> country, java.util.List<String> notCountry) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (tagId != null) {
            for (Object item : tagId) {
                query.add(new String[]{"tag_id[]", String.valueOf(item)});
            }
        }
        if (notTagId != null) {
            for (Object item : notTagId) {
                query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
            }
        }
        if (publicTagId != null) {
            for (Object item : publicTagId) {
                query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
            }
        }
        if (notPublicTagId != null) {
            for (Object item : notPublicTagId) {
                query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
            }
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (emailLoginData != null) {
            query.add(new String[]{"email_login_data", String.valueOf(emailLoginData)});
        }
        if (emailProvider != null) {
            for (Object item : emailProvider) {
                query.add(new String[]{"email_provider[]", String.valueOf(item)});
            }
        }
        if (notEmailProvider != null) {
            query.add(new String[]{"not_email_provider[]", String.valueOf(notEmailProvider)});
        }
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        if (emailType != null) {
            for (Object item : emailType) {
                query.add(new String[]{"email_type[]", String.valueOf(item)});
            }
        }
        if (itemDomain != null) {
            query.add(new String[]{"item_domain", String.valueOf(itemDomain)});
        }
        if (tel != null) {
            query.add(new String[]{"tel", String.valueOf(tel)});
        }
        if (daybreak != null) {
            query.add(new String[]{"daybreak", String.valueOf(daybreak)});
        }
        if (battlesMin != null) {
            query.add(new String[]{"battles_min", String.valueOf(battlesMin)});
        }
        if (battlesMax != null) {
            query.add(new String[]{"battles_max", String.valueOf(battlesMax)});
        }
        if (goldMin != null) {
            query.add(new String[]{"gold_min", String.valueOf(goldMin)});
        }
        if (goldMax != null) {
            query.add(new String[]{"gold_max", String.valueOf(goldMax)});
        }
        if (silverMin != null) {
            query.add(new String[]{"silver_min", String.valueOf(silverMin)});
        }
        if (silverMax != null) {
            query.add(new String[]{"silver_max", String.valueOf(silverMax)});
        }
        if (topMin != null) {
            query.add(new String[]{"top_min", String.valueOf(topMin)});
        }
        if (topMax != null) {
            query.add(new String[]{"top_max", String.valueOf(topMax)});
        }
        if (premMin != null) {
            query.add(new String[]{"prem_min", String.valueOf(premMin)});
        }
        if (premMax != null) {
            query.add(new String[]{"prem_max", String.valueOf(premMax)});
        }
        if (topPremMin != null) {
            query.add(new String[]{"top_prem_min", String.valueOf(topPremMin)});
        }
        if (topPremMax != null) {
            query.add(new String[]{"top_prem_max", String.valueOf(topPremMax)});
        }
        if (winPmin != null) {
            query.add(new String[]{"win_pmin", String.valueOf(winPmin)});
        }
        if (winPmax != null) {
            query.add(new String[]{"win_pmax", String.valueOf(winPmax)});
        }
        if (tank != null) {
            for (Object item : tank) {
                query.add(new String[]{"tank[]", String.valueOf(item)});
            }
        }
        if (region != null) {
            for (Object item : region) {
                query.add(new String[]{"region[]", String.valueOf(item)});
            }
        }
        if (notRegion != null) {
            for (Object item : notRegion) {
                query.add(new String[]{"not_region[]", String.valueOf(item)});
            }
        }
        if (premium != null) {
            query.add(new String[]{"premium", String.valueOf(premium)});
        }
        if (premiumExpiration != null) {
            query.add(new String[]{"premium_expiration", String.valueOf(premiumExpiration)});
        }
        if (premiumExpirationPeriod != null) {
            query.add(new String[]{"premium_expiration_period", String.valueOf(premiumExpirationPeriod)});
        }
        if (clan != null) {
            query.add(new String[]{"clan", String.valueOf(clan)});
        }
        if (clanRole != null) {
            for (Object item : clanRole) {
                query.add(new String[]{"clan_role[]", String.valueOf(item)});
            }
        }
        if (notClanRole != null) {
            for (Object item : notClanRole) {
                query.add(new String[]{"not_clan_role[]", String.valueOf(item)});
            }
        }
        if (clanGoldMin != null) {
            query.add(new String[]{"clan_gold_min", String.valueOf(clanGoldMin)});
        }
        if (clanGoldMax != null) {
            query.add(new String[]{"clan_gold_max", String.valueOf(clanGoldMax)});
        }
        if (clanCreditsMin != null) {
            query.add(new String[]{"clan_credits_min", String.valueOf(clanCreditsMin)});
        }
        if (clanCreditsMax != null) {
            query.add(new String[]{"clan_credits_max", String.valueOf(clanCreditsMax)});
        }
        if (clanCrystalMin != null) {
            query.add(new String[]{"clan_crystal_min", String.valueOf(clanCrystalMin)});
        }
        if (clanCrystalMax != null) {
            query.add(new String[]{"clan_crystal_max", String.valueOf(clanCrystalMax)});
        }
        if (country != null) {
            for (Object item : country) {
                query.add(new String[]{"country[]", String.valueOf(item)});
            }
        }
        if (notCountry != null) {
            for (Object item : notCountry) {
                query.add(new String[]{"not_country[]", String.valueOf(item)});
            }
        }
        return client.requestSearch(
            "get",
            "/wot-blitz",
            query,
            null,
            CategoryWotBlitzResponse.class);
    }

    // ── Categories ──

    /**
     * Get Category Games
     * <p>{@code GET /{categoryName}/games}</p>
     * @param categoryName Category name.
     * @return API response as CategoryGamesResponse
     * @throws LolzteamException on API errors
     */
    public CategoryGamesResponse categoryGames(String categoryName) throws LolzteamException {
        return client.request(
            "get",
            "/" + categoryName + "/games",
            null,
            null,
            CategoryGamesResponse.class);
    }

    /**
     * Get Categories
     * <p>{@code GET /category}</p>
     * @param topQueries Display top queries for per category. (optional)
     * @return API response as CategoryListResponse
     * @throws LolzteamException on API errors
     */
    public CategoryListResponse categoryList(Boolean topQueries) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (topQueries != null) {
            query.add(new String[]{"top_queries", String.valueOf(topQueries)});
        }
        return client.request(
            "get",
            "/category",
            query,
            null,
            CategoryListResponse.class);
    }

    /**
     * Get Category Search Params
     * <p>{@code GET /{categoryName}/params}</p>
     * @param categoryName Category name.
     * @return API response as CategoryParamsResponse
     * @throws LolzteamException on API errors
     */
    public CategoryParamsResponse categoryParams(String categoryName) throws LolzteamException {
        return client.request(
            "get",
            "/" + categoryName + "/params",
            null,
            null,
            CategoryParamsResponse.class);
    }

    // ── Custom Discounts ──

    /**
     * Create Custom Discount
     * <p>{@code POST /custom-discounts}</p>
     * @param userId User ID.
     * @param categoryId
     * @param discountPercent Discount percent to apply.
     * @param minPrice Minimum accounts price for which the discount applies.
     * @param maxPrice Maximum accounts price for which the discount applies. (optional)
     * @param currency (optional)
     * @return API response as CustomDiscountsCreateResponse
     * @throws LolzteamException on API errors
     */
    public CustomDiscountsCreateResponse customDiscountsCreate(Long userId, JsonNode categoryId, Double discountPercent, Double minPrice, Double maxPrice, JsonNode currency) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("user_id", userId);
        bodyMap.put("category_id", categoryId);
        bodyMap.put("discount_percent", discountPercent);
        bodyMap.put("min_price", minPrice);
        if (maxPrice != null) {
            bodyMap.put("max_price", maxPrice);
        }
        if (currency != null) {
            bodyMap.put("currency", currency);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/custom-discounts",
            null,
            body,
            CustomDiscountsCreateResponse.class);
    }

    /**
     * Delete Custom Discount
     * <p>{@code DELETE /custom-discounts}</p>
     * @param discountId ID of the discount to delete.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode customDiscountsDelete(Long discountId) throws LolzteamException {
        return client.request(
            "delete",
            "/custom-discounts",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Edit Custom Discount
     * <p>{@code PUT /custom-discounts}</p>
     * @param discountId ID of the discount to edit.
     * @param discountPercent Discount percent to apply. (optional)
     * @param minPrice Minimum price for which the discount applies. (optional)
     * @param maxPrice Maximum price for which the discount applies. (optional)
     * @return API response as CustomDiscountsEditResponse
     * @throws LolzteamException on API errors
     */
    public CustomDiscountsEditResponse customDiscountsEdit(Long discountId, Double discountPercent, Double minPrice, Double maxPrice) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("discount_id", discountId);
        if (discountPercent != null) {
            bodyMap.put("discount_percent", discountPercent);
        }
        if (minPrice != null) {
            bodyMap.put("min_price", minPrice);
        }
        if (maxPrice != null) {
            bodyMap.put("max_price", maxPrice);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/custom-discounts",
            null,
            body,
            CustomDiscountsEditResponse.class);
    }

    /**
     * Get Custom Discounts
     * <p>{@code GET /custom-discounts}</p>
     * @return API response as CustomDiscountsGetResponse
     * @throws LolzteamException on API errors
     */
    public CustomDiscountsGetResponse customDiscountsGet() throws LolzteamException {
        return client.request(
            "get",
            "/custom-discounts",
            null,
            null,
            CustomDiscountsGetResponse.class);
    }

    // ── IMAP ──

    /**
     * Create IMAP Configuration
     * <p>{@code POST /imap}</p>
     * @param domain Domain to delete IMAP configuration for.
     * @param imapServer IMAP server address.
     * @param port IMAP server port.
     * @param secure Whether to use a secure connection.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode imapCreate(String domain, String imapServer, Long port, Boolean secure) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("domain", domain);
        bodyMap.put("imap_server", imapServer);
        bodyMap.put("port", port);
        bodyMap.put("secure", secure);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/imap",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete IMAP Configuration
     * <p>{@code DELETE /imap}</p>
     * @param domain Domain to delete IMAP configuration for.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode imapDelete(String domain) throws LolzteamException {
        return client.request(
            "delete",
            "/imap",
            null,
            null,
            JsonNode.class);
    }

    // ── Accounts list ──

    /**
     * Download Accounts Data
     * <p>{@code GET /user/{type}/download}</p>
     * @param type The type of account list to download.
     * @param format Format of the downloaded accounts. (optional)
     * @param customFormat Custom format string for download. (Required if **format** is set to **custom**) (optional)
     * @param categoryId Accounts category. (optional)
     * @param page The number of the page to display results from. (optional)
     * @param show Account status. (optional)
     * @param deleteReason Delete reason. (Only if **show** is set to **deleted**) (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param orderBy Order by. (optional)
     * @param sb Sold before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param nsb Not sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param username Username of buyer. (If **show** is **paid**) (optional)
     * @param publishedStartDate Start date for filtering by publication date. (optional)
     * @param publishedEndDate End date for filtering by publication date. (optional)
     * @param filterByPublishedDate Enable filtering by publication date. (optional)
     * @param paidStartDate Start date for filtering by buyer operation date. (optional)
     * @param paidEndDate End date for filtering by buyer operation date. (optional)
     * @param filterByBuyerOperationDate Enable filtering by buyer operation date. (optional)
     * @param deleteStartDate Start date for filtering by deletion date. (optional)
     * @param deleteEndDate End date for filtering by deletion date. (optional)
     * @param filterByDeleteDate Enable filtering by deletion date. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listDownload(String type, String format, String customFormat, JsonNode categoryId, Long page, String show, String deleteReason, String title, Long pmin, Long pmax, java.util.List<String> origin, java.util.List<String> notOrigin, String orderBy, Boolean sb, Boolean sbByMe, Boolean nsb, Boolean nsbByMe, String username, String publishedStartDate, String publishedEndDate, Boolean filterByPublishedDate, String paidStartDate, String paidEndDate, Boolean filterByBuyerOperationDate, String deleteStartDate, String deleteEndDate, Boolean filterByDeleteDate) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (format != null) {
            query.add(new String[]{"format", String.valueOf(format)});
        }
        if (customFormat != null) {
            query.add(new String[]{"custom_format", String.valueOf(customFormat)});
        }
        if (categoryId != null) {
            query.add(new String[]{"category_id", String.valueOf(categoryId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (show != null) {
            query.add(new String[]{"show", String.valueOf(show)});
        }
        if (deleteReason != null) {
            query.add(new String[]{"delete_reason", String.valueOf(deleteReason)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (username != null) {
            query.add(new String[]{"username", String.valueOf(username)});
        }
        if (publishedStartDate != null) {
            query.add(new String[]{"published_startDate", String.valueOf(publishedStartDate)});
        }
        if (publishedEndDate != null) {
            query.add(new String[]{"published_endDate", String.valueOf(publishedEndDate)});
        }
        if (filterByPublishedDate != null) {
            query.add(new String[]{"filter_by_published_date", String.valueOf(filterByPublishedDate)});
        }
        if (paidStartDate != null) {
            query.add(new String[]{"paid_startDate", String.valueOf(paidStartDate)});
        }
        if (paidEndDate != null) {
            query.add(new String[]{"paid_endDate", String.valueOf(paidEndDate)});
        }
        if (filterByBuyerOperationDate != null) {
            query.add(new String[]{"filter_by_buyer_operation_date", String.valueOf(filterByBuyerOperationDate)});
        }
        if (deleteStartDate != null) {
            query.add(new String[]{"delete_startDate", String.valueOf(deleteStartDate)});
        }
        if (deleteEndDate != null) {
            query.add(new String[]{"delete_endDate", String.valueOf(deleteEndDate)});
        }
        if (filterByDeleteDate != null) {
            query.add(new String[]{"filter_by_delete_date", String.valueOf(filterByDeleteDate)});
        }
        return client.request(
            "get",
            "/user/" + type + "/download",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get All Favourites Accounts
     * <p>{@code GET /fave}</p>
     * @param page The number of the page to display results from. (optional)
     * @param show Account status. (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param orderBy Order by. (optional)
     * @param sb Sold before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param nsb Not sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @return API response as ItemList
     * @throws LolzteamException on API errors
     */
    public ItemList listFavorites(Long page, String show, String title, Long pmin, Long pmax, java.util.List<String> origin, java.util.List<String> notOrigin, String orderBy, Boolean sb, Boolean sbByMe, Boolean nsb, Boolean nsbByMe) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (show != null) {
            query.add(new String[]{"show", String.valueOf(show)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        return client.request(
            "get",
            "/fave",
            query,
            null,
            ItemList.class);
    }

    /**
     * Get All Purchased Accounts
     * <p>{@code GET /user/orders}</p>
     * @param userId User id. (optional)
     * @param categoryId Accounts category. (optional)
     * @param page The number of the page to display results from. (optional)
     * @param show Account status. (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param login Login. (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param orderBy Order by. (optional)
     * @param sb Sold before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param nsb Not sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @return API response as ItemList
     * @throws LolzteamException on API errors
     */
    public ItemList listOrders(Long userId, JsonNode categoryId, Long page, String show, String title, Long pmin, Long pmax, String login, java.util.List<String> origin, java.util.List<String> notOrigin, String orderBy, Boolean sb, Boolean sbByMe, Boolean nsb, Boolean nsbByMe) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (categoryId != null) {
            query.add(new String[]{"category_id", String.valueOf(categoryId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (show != null) {
            query.add(new String[]{"show", String.valueOf(show)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (login != null) {
            query.add(new String[]{"login", String.valueOf(login)});
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        return client.request(
            "get",
            "/user/orders",
            query,
            null,
            ItemList.class);
    }

    /**
     * Get User Items States
     * <p>{@code GET /user/item-states}</p>
     * @param userId User ID. (optional)
     * @return API response as ListStatesResponse
     * @throws LolzteamException on API errors
     */
    public ListStatesResponse listStates(Long userId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        return client.request(
            "get",
            "/user/item-states",
            query,
            null,
            ListStatesResponse.class);
    }

    /**
     * Get All User Accounts
     * <p>{@code GET /user/items}</p>
     * @param userId User id. (optional)
     * @param categoryId Accounts category. (optional)
     * @param page The number of the page to display results from. (optional)
     * @param show Account status. (optional)
     * @param deleteReason Delete reason. (Only if **show** is set to **deleted**) (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param login Login. (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param orderBy Order by. (optional)
     * @param sb Sold before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param nsb Not sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @param username Username of buyer. (If **show** is **paid**) (optional)
     * @param publishedStartDate Start date for filtering by publication date. (optional)
     * @param publishedEndDate End date for filtering by publication date. (optional)
     * @param filterByPublishedDate Enable filtering by publication date. (optional)
     * @param paidStartDate Start date for filtering by buyer operation date. (optional)
     * @param paidEndDate End date for filtering by buyer operation date. (optional)
     * @param filterByBuyerOperationDate Enable filtering by buyer operation date. (optional)
     * @param deleteStartDate Start date for filtering by deletion date. (optional)
     * @param deleteEndDate End date for filtering by deletion date. (optional)
     * @param filterByDeleteDate Enable filtering by deletion date. (optional)
     * @return API response as ItemList
     * @throws LolzteamException on API errors
     */
    public ItemList listUser(Long userId, JsonNode categoryId, Long page, String show, String deleteReason, String title, Long pmin, Long pmax, String login, java.util.List<String> origin, java.util.List<String> notOrigin, String orderBy, Boolean sb, Boolean sbByMe, Boolean nsb, Boolean nsbByMe, String username, String publishedStartDate, String publishedEndDate, Boolean filterByPublishedDate, String paidStartDate, String paidEndDate, Boolean filterByBuyerOperationDate, String deleteStartDate, String deleteEndDate, Boolean filterByDeleteDate) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (userId != null) {
            query.add(new String[]{"user_id", String.valueOf(userId)});
        }
        if (categoryId != null) {
            query.add(new String[]{"category_id", String.valueOf(categoryId)});
        }
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (show != null) {
            query.add(new String[]{"show", String.valueOf(show)});
        }
        if (deleteReason != null) {
            query.add(new String[]{"delete_reason", String.valueOf(deleteReason)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (login != null) {
            query.add(new String[]{"login", String.valueOf(login)});
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        if (username != null) {
            query.add(new String[]{"username", String.valueOf(username)});
        }
        if (publishedStartDate != null) {
            query.add(new String[]{"published_startDate", String.valueOf(publishedStartDate)});
        }
        if (publishedEndDate != null) {
            query.add(new String[]{"published_endDate", String.valueOf(publishedEndDate)});
        }
        if (filterByPublishedDate != null) {
            query.add(new String[]{"filter_by_published_date", String.valueOf(filterByPublishedDate)});
        }
        if (paidStartDate != null) {
            query.add(new String[]{"paid_startDate", String.valueOf(paidStartDate)});
        }
        if (paidEndDate != null) {
            query.add(new String[]{"paid_endDate", String.valueOf(paidEndDate)});
        }
        if (filterByBuyerOperationDate != null) {
            query.add(new String[]{"filter_by_buyer_operation_date", String.valueOf(filterByBuyerOperationDate)});
        }
        if (deleteStartDate != null) {
            query.add(new String[]{"delete_startDate", String.valueOf(deleteStartDate)});
        }
        if (deleteEndDate != null) {
            query.add(new String[]{"delete_endDate", String.valueOf(deleteEndDate)});
        }
        if (filterByDeleteDate != null) {
            query.add(new String[]{"filter_by_delete_date", String.valueOf(filterByDeleteDate)});
        }
        return client.request(
            "get",
            "/user/items",
            query,
            null,
            ItemList.class);
    }

    /**
     * Get All Viewed Accounts
     * <p>{@code GET /viewed}</p>
     * @param page The number of the page to display results from. (optional)
     * @param show Account status. (optional)
     * @param title The word or words contained in the account title. (optional)
     * @param pmin Minimal price of account (Inclusive). (optional)
     * @param pmax Maximum price of account (Inclusive). (optional)
     * @param origin List of account origins. (optional)
     * @param notOrigin List of account origins that won't be included. (optional)
     * @param orderBy Order by. (optional)
     * @param sb Sold before. (optional)
     * @param sbByMe Sold by me before. (optional)
     * @param nsb Not sold before. (optional)
     * @param nsbByMe Not sold by me before. (optional)
     * @return API response as ItemList
     * @throws LolzteamException on API errors
     */
    public ItemList listViewed(Long page, String show, String title, Long pmin, Long pmax, java.util.List<String> origin, java.util.List<String> notOrigin, String orderBy, Boolean sb, Boolean sbByMe, Boolean nsb, Boolean nsbByMe) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (show != null) {
            query.add(new String[]{"show", String.valueOf(show)});
        }
        if (title != null) {
            query.add(new String[]{"title", String.valueOf(title)});
        }
        if (pmin != null) {
            query.add(new String[]{"pmin", String.valueOf(pmin)});
        }
        if (pmax != null) {
            query.add(new String[]{"pmax", String.valueOf(pmax)});
        }
        if (origin != null) {
            for (Object item : origin) {
                query.add(new String[]{"origin[]", String.valueOf(item)});
            }
        }
        if (notOrigin != null) {
            for (Object item : notOrigin) {
                query.add(new String[]{"not_origin[]", String.valueOf(item)});
            }
        }
        if (orderBy != null) {
            query.add(new String[]{"order_by", String.valueOf(orderBy)});
        }
        if (sb != null) {
            query.add(new String[]{"sb", String.valueOf(sb)});
        }
        if (sbByMe != null) {
            query.add(new String[]{"sb_by_me", String.valueOf(sbByMe)});
        }
        if (nsb != null) {
            query.add(new String[]{"nsb", String.valueOf(nsb)});
        }
        if (nsbByMe != null) {
            query.add(new String[]{"nsb_by_me", String.valueOf(nsbByMe)});
        }
        return client.request(
            "get",
            "/viewed",
            query,
            null,
            ItemList.class);
    }

    // ── Accounts managing ──

    /**
     * Get AI Price
     * <p>{@code GET /{item_id}/ai-price}</p>
     * @param itemId Item id.
     * @return API response as ManagingAIPriceResponse
     * @throws LolzteamException on API errors
     */
    public ManagingAIPriceResponse managingAIPrice(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/ai-price",
            null,
            null,
            ManagingAIPriceResponse.class);
    }

    /**
     * Auto Bump
     * <p>{@code POST /{item_id}/auto-bump}</p>
     * @param itemId Item id.
     * @param hour Interval in hours
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingAutoBump(Long itemId, Long hour) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("hour", hour);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/auto-bump",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Disable Auto Bump
     * <p>{@code DELETE /{item_id}/auto-bump}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingAutoBumpDisable(Long itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/auto-bump",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Auto Buy Price
     * <p>{@code GET /{item_id}/auto-buy-price}</p>
     * @param itemId Item id.
     * @return API response as ManagingAutoBuyPriceResponse
     * @throws LolzteamException on API errors
     */
    public ManagingAutoBuyPriceResponse managingAutoBuyPrice(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/auto-buy-price",
            null,
            null,
            ManagingAutoBuyPriceResponse.class);
    }

    /**
     * Bulk Get Accounts
     * <p>{@code POST /bulk/items}</p>
     * @param itemId Item id. (optional)
     * @param parseSameItemIds Parse same item ids. (optional)
     * @return API response as ManagingBulkGetResponse
     * @throws LolzteamException on API errors
     */
    public ManagingBulkGetResponse managingBulkGet(java.util.List<JsonNode> itemId, Boolean parseSameItemIds) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (itemId != null) {
            bodyMap.put("item_id", itemId);
        }
        if (parseSameItemIds != null) {
            bodyMap.put("parse_same_item_ids", parseSameItemIds);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/bulk/items",
            null,
            body,
            ManagingBulkGetResponse.class);
    }

    /**
     * Bump Account
     * <p>{@code POST /{item_id}/bump}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingBump(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/bump",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Change Password
     * <p>{@code POST /{item_id}/change-password}</p>
     * @param itemId Item id.
     * @param Cancel Cancel change password recommendation. It will be helpful, if you don't want to change password and get login data. (optional)
     * @return API response as ManagingChangePasswordResponse
     * @throws LolzteamException on API errors
     */
    public ManagingChangePasswordResponse managingChangePassword(Long itemId, Long Cancel) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (Cancel != null) {
            bodyMap.put("_cancel", Cancel);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/change-password",
            null,
            body,
            ManagingChangePasswordResponse.class);
    }

    /**
     * Check Guarantee
     * <p>{@code POST /{item_id}/check-guarantee}</p>
     * @param itemId Item id.
     * @return API response as ManagingCheckGuaranteeResponse
     * @throws LolzteamException on API errors
     */
    public ManagingCheckGuaranteeResponse managingCheckGuarantee(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/check-guarantee",
            null,
            null,
            ManagingCheckGuaranteeResponse.class);
    }

    /**
     * Close Account
     * <p>{@code POST /{item_id}/close}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingClose(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/close",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Create Claim
     * <p>{@code POST /claims}</p>
     * @param itemId
     * @param postBody You should describe what's happened. - describe the situation in a nutshell. If you wish, you can describe the situation in more detail using the &quot;Spoiler&quot; function. - attach screenshots of correspondence. You must upload to the site [Imgur](https://imgur.com/upload) - other evidence; - notify the respondent about the complaint you created, familiarize him with hidden content  Describe the situation in as much detail as possible.
     * @return API response as ManagingCreateClaimResponse
     * @throws LolzteamException on API errors
     */
    public ManagingCreateClaimResponse managingCreateClaim(JsonNode itemId, String postBody) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("item_id", itemId);
        bodyMap.put("post_body", postBody);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/claims",
            null,
            body,
            ManagingCreateClaimResponse.class);
    }

    /**
     * Decline Video Recording Request
     * <p>{@code POST /{item_id}/decline-video-recording}</p>
     * @param itemId Item id.
     * @param iVoluntarilyAndWithFullAwarenessOfMyActionsWaiveAnyClaimsRegardingThisItem You voluntarily and with full awareness of your actions waive any claims regarding this account.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingDeclineVideoRecording(Long itemId, Boolean iVoluntarilyAndWithFullAwarenessOfMyActionsWaiveAnyClaimsRegardingThisItem) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("i_voluntarily_and_with_full_awareness_of_my_actions_waive_any_claims_regarding_this_item", iVoluntarilyAndWithFullAwarenessOfMyActionsWaiveAnyClaimsRegardingThisItem);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/decline-video-recording",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Edit Account
     * <p>{@code PUT /{item_id}/edit}</p>
     * @param itemId Item id.
     * @param title Title of account. If **title** specified and **title_en** is empty, **title_en** will be automatically translated to English language. (optional)
     * @param titleEn English title of account. If **title_en** specified and **title** is empty, **title** will be automatically translated to Russian language. (optional)
     * @param price Current price of account in your currency. (optional)
     * @param currency Using currency for amount. Required if you are trying to change price field. (optional)
     * @param itemOrigin Account origin. Where did you get it from. (optional)
     * @param emailLoginData Email login data (email:password format). (optional)
     * @param emailType Email type. (optional)
     * @param allowAskDiscount Allow users to ask discount for this account. (optional)
     * @param proxyId Using proxy id for account checking. See GET or POST /proxy to get or edit proxy list. (optional)
     * @param description Account public description. (optional)
     * @param information Account private information (visible only for buyer). (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingEdit(Long itemId, String title, String titleEn, Long price, JsonNode currency, String itemOrigin, String emailLoginData, String emailType, Boolean allowAskDiscount, Long proxyId, String description, String information) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        if (price != null) {
            bodyMap.put("price", price);
        }
        if (currency != null) {
            bodyMap.put("currency", currency);
        }
        if (itemOrigin != null) {
            bodyMap.put("item_origin", itemOrigin);
        }
        if (emailLoginData != null) {
            bodyMap.put("email_login_data", emailLoginData);
        }
        if (emailType != null) {
            bodyMap.put("email_type", emailType);
        }
        if (allowAskDiscount != null) {
            bodyMap.put("allow_ask_discount", allowAskDiscount);
        }
        if (proxyId != null) {
            bodyMap.put("proxy_id", proxyId);
        }
        if (description != null) {
            bodyMap.put("description", description);
        }
        if (information != null) {
            bodyMap.put("information", information);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/" + itemId + "/edit",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Email Confirmation Code
     * <p>{@code GET /{item_id}/email-code}</p>
     * @param itemId Item id.
     * @return API response as ConfirmationCode
     * @throws LolzteamException on API errors
     */
    public ConfirmationCode managingEmailCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/email-code",
            null,
            null,
            ConfirmationCode.class);
    }

    /**
     * Favorite
     * <p>{@code POST /{item_id}/star}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingFavorite(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/star",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Account
     * <p>{@code GET /{item_id}}</p>
     * @param itemId Item id.
     * @param parseSameItemIds Parse same item ids. (optional)
     * @return API response as ManagingGetResponse
     * @throws LolzteamException on API errors
     */
    public ManagingGetResponse managingGet(Long itemId, Boolean parseSameItemIds) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parseSameItemIds != null) {
            query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        }
        return client.request(
            "get",
            "/" + itemId + "",
            query,
            null,
            ManagingGetResponse.class);
    }

    /**
     * Get Email Letters
     * <p>{@code GET /letters2}</p>
     * @param emailPassword Email login data (email:password format). Required if both *email* and *password* are not provided. (optional)
     * @param email Email. Required if *email_password* is not provided. (optional)
     * @param password Password. Required if *email_password* is not provided. (optional)
     * @param limit Number of letters to return. (optional)
     * @return API response as ManagingGetLetters2Response
     * @throws LolzteamException on API errors
     */
    public ManagingGetLetters2Response managingGetLetters2(String emailPassword, String email, String password, Long limit) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (emailPassword != null) {
            query.add(new String[]{"email_password", String.valueOf(emailPassword)});
        }
        if (email != null) {
            query.add(new String[]{"email", String.valueOf(email)});
        }
        if (password != null) {
            query.add(new String[]{"password", String.valueOf(password)});
        }
        if (limit != null) {
            query.add(new String[]{"limit", String.valueOf(limit)});
        }
        return client.request(
            "get",
            "/letters2",
            query,
            null,
            ManagingGetLetters2Response.class);
    }

    /**
     * Get Account Image
     * <p>{@code GET /{item_id}/image}</p>
     * @param itemId Item id.
     * @param type Type of image.
     * @return API response as ManagingImageResponse
     * @throws LolzteamException on API errors
     */
    public ManagingImageResponse managingImage(Long itemId, String type) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"type", String.valueOf(type)});
        return client.request(
            "get",
            "/" + itemId + "/image",
            query,
            null,
            ManagingImageResponse.class);
    }

    /**
     * Edit Note
     * <p>{@code POST /{item_id}/note-save}</p>
     * @param itemId Item id.
     * @param text Text of note. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingNote(Long itemId, String text) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (text != null) {
            bodyMap.put("text", text);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/note-save",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Open Account
     * <p>{@code POST /{item_id}/open}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingOpen(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/open",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Add a Public Tag
     * <p>{@code POST /{item_id}/public-tag}</p>
     * @param itemId Item id.
     * @param tagId Tag ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingPublicTag(Long itemId, Long tagId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("tag_id", tagId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/public-tag",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Remove a Public Tag
     * <p>{@code DELETE /{item_id}/public-tag}</p>
     * @param itemId Item id.
     * @param tagId Tag ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingPublicUntag(Long itemId, Long tagId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/public-tag",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Cancel Guarantee
     * <p>{@code POST /{item_id}/refuse-guarantee}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingRefuseGuarantee(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/refuse-guarantee",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Add Mafile
     * <p>{@code POST /{item_id}/mafile}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamAddMafile(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/mafile",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Mafile
     * <p>{@code GET /{item_id}/mafile}</p>
     * @param itemId Item id.
     * @return API response as ManagingSteamGetMafileResponse
     * @throws LolzteamException on API errors
     */
    public ManagingSteamGetMafileResponse managingSteamGetMafile(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/mafile",
            null,
            null,
            ManagingSteamGetMafileResponse.class);
    }

    /**
     * Remove Mafile
     * <p>{@code DELETE /{item_id}/mafile}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamRemoveMafile(Long itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/mafile",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Account Steam Inventory Value
     * <p>{@code GET /{item_id}/inventory-value}</p>
     * @param itemId Item id.
     * @param appId Application id. (optional)
     * @param currency Currency in which the inventory value will be returned (optional)
     * @param ignoreCache Ignore cache. (optional)
     * @return API response as ManagingSteamInventoryValueResponse
     * @throws LolzteamException on API errors
     */
    public ManagingSteamInventoryValueResponse managingSteamInventoryValue(Long itemId, Long appId, JsonNode currency, Boolean ignoreCache) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (appId != null) {
            query.add(new String[]{"app_id", String.valueOf(appId)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (ignoreCache != null) {
            query.add(new String[]{"ignore_cache", String.valueOf(ignoreCache)});
        }
        return client.request(
            "get",
            "/" + itemId + "/inventory-value",
            query,
            null,
            ManagingSteamInventoryValueResponse.class);
    }

    /**
     * Get Mafile Confirmation Code
     * <p>{@code GET /{item_id}/guard-code}</p>
     * @param itemId Item id.
     * @return API response as ConfirmationCode
     * @throws LolzteamException on API errors
     */
    public ConfirmationCode managingSteamMafileCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/guard-code",
            null,
            null,
            ConfirmationCode.class);
    }

    /**
     * Get Steam HTML
     * <p>{@code GET /{item_id}/steam-preview}</p>
     * @param itemId Item id.
     * @param type Type of page. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamPreview(Long itemId, String type) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        return client.request(
            "get",
            "/" + itemId + "/steam-preview",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Confirm SDA
     * <p>{@code POST /{item_id}/confirm-sda}</p>
     * @param itemId Item id.
     * @param id Confirmation id. (Required along with **nonce** if you want to confirm action). (optional)
     * @param nonce Confirmation nonce. (Required along with **id** if you want to confirm action). (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamSDA(Long itemId, Long id, Long nonce) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (id != null) {
            bodyMap.put("id", id);
        }
        if (nonce != null) {
            bodyMap.put("nonce", nonce);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/confirm-sda",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Update Inventory Value
     * <p>{@code POST /{item_id}/update-inventory}</p>
     * @param itemId Item id.
     * @param all Update the entire Steam inventory. (optional)
     * @param appId Application id. (optional)
     * @param authorize Parse inventory when authorized (Parse trade banned items). (optional)
     * @return API response as ManagingSteamUpdateValueResponse
     * @throws LolzteamException on API errors
     */
    public ManagingSteamUpdateValueResponse managingSteamUpdateValue(Long itemId, Boolean all, Long appId, Boolean authorize) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (all != null) {
            bodyMap.put("all", all);
        }
        if (appId != null) {
            bodyMap.put("app_id", appId);
        }
        if (authorize != null) {
            bodyMap.put("authorize", authorize);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/update-inventory",
            null,
            body,
            ManagingSteamUpdateValueResponse.class);
    }

    /**
     * Get Steam Inventory Value
     * <p>{@code GET /steam-value}</p>
     * @param link Link or id of account. Can be [**https://lzt.market/{item-id}/**, **https://steamcommunity.com/id/{steam-name}**, **https://steamcommunity.com/profiles/{steam-id}**, **{steam-id}**].
     * @param appId Application id. (optional)
     * @param currency Currency in which the inventory value will be returned (optional)
     * @param ignoreCache Ignore cache. (optional)
     * @return API response as ManagingSteamValueResponse
     * @throws LolzteamException on API errors
     */
    public ManagingSteamValueResponse managingSteamValue(String link, Long appId, JsonNode currency, Boolean ignoreCache) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"link", String.valueOf(link)});
        if (appId != null) {
            query.add(new String[]{"app_id", String.valueOf(appId)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (ignoreCache != null) {
            query.add(new String[]{"ignore_cache", String.valueOf(ignoreCache)});
        }
        return client.request(
            "get",
            "/steam-value",
            query,
            null,
            ManagingSteamValueResponse.class);
    }

    /**
     * Stick Account
     * <p>{@code POST /{item_id}/stick}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingStick(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Add a Tag
     * <p>{@code POST /{item_id}/tag}</p>
     * @param itemId Item id.
     * @param tagId Tag ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingTag(Long itemId, Long tagId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("tag_id", tagId);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/tag",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Telegram Confirmation Code
     * <p>{@code GET /{item_id}/telegram-login-code}</p>
     * @param itemId Item id.
     * @return API response as ManagingTelegramCodeResponse
     * @throws LolzteamException on API errors
     */
    public ManagingTelegramCodeResponse managingTelegramCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/telegram-login-code",
            null,
            null,
            ManagingTelegramCodeResponse.class);
    }

    /**
     * Telegram Reset Auth
     * <p>{@code POST /{item_id}/telegram-reset-authorizations}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingTelegramResetAuth(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/telegram-reset-authorizations",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Temp Email Password
     * <p>{@code GET /{item_id}/temp-email-password}</p>
     * @param itemId Item id.
     * @return API response as ManagingTempEmailPasswordResponse
     * @throws LolzteamException on API errors
     */
    public ManagingTempEmailPasswordResponse managingTempEmailPassword(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/temp-email-password",
            null,
            null,
            ManagingTempEmailPasswordResponse.class);
    }

    /**
     * Change Account Owner
     * <p>{@code POST /{item_id}/change-owner}</p>
     * @param itemId Item id.
     * @param username The username of the new account owner.
     * @param secretAnswer Secret answer of your account.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingTransfer(Long itemId, String username, String secretAnswer) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("username", username);
        bodyMap.put("secret_answer", secretAnswer);
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/change-owner",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Unfavorite
     * <p>{@code DELETE /{item_id}/star}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingUnfavorite(Long itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/star",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Unstick Account
     * <p>{@code DELETE /{item_id}/stick}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingUnstick(Long itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/stick",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Remove a Tag
     * <p>{@code DELETE /{item_id}/tag}</p>
     * @param itemId Item id.
     * @param tagId Tag ID.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingUntag(Long itemId, Long tagId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/tag",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Delete Account
     * <p>{@code DELETE /{item_id}}</p>
     * @param itemId Item id.
     * @param reason Delete reason.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode mangingDelete(Long itemId, String reason) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Claims
     * <p>{@code GET /claims}</p>
     * @param type Filter claims by their type. (optional)
     * @param claimState Filter claims by their state. (optional)
     * @return API response as ProfileClaimsResponse
     * @throws LolzteamException on API errors
     */
    public ProfileClaimsResponse profileClaims(String type, String claimState) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) {
            query.add(new String[]{"type", String.valueOf(type)});
        }
        if (claimState != null) {
            query.add(new String[]{"claim_state", String.valueOf(claimState)});
        }
        return client.request(
            "get",
            "/claims",
            query,
            null,
            ProfileClaimsResponse.class);
    }

    // ── Invoices ──

    /**
     * Create Invoice
     * <p>{@code POST /invoice}</p>
     * @param currency Currency that will be used to create the invoice.
     * @param amount Invoice amount.
     * @param paymentId Payment ID in your system (must be unique within the merchant / invoices).
     * @param comment Comment to the invoice.
     * @param urlSuccess URL to redirect to after successful payment.
     * @param merchantId Merchant ID.
     * @param urlCallback Callback url. (optional)
     * @param requiredTelegramId Telegram User ID for which the invoice was created. (optional)
     * @param requiredTelegramUsername Telegram Username (including @) for which the invoice was created (if any). (optional)
     * @param lifetime Invoice lifetime. (optional)
     * @param additionalData Additional information for you. (optional)
     * @param isTest Create a test invoice. (optional)
     * @return API response as PaymentsInvoiceCreateResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsInvoiceCreateResponse paymentsInvoiceCreate(JsonNode currency, Double amount, String paymentId, String comment, String urlSuccess, Long merchantId, String urlCallback, Long requiredTelegramId, String requiredTelegramUsername, Double lifetime, String additionalData, Boolean isTest) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("currency", currency);
        bodyMap.put("amount", amount);
        bodyMap.put("payment_id", paymentId);
        bodyMap.put("comment", comment);
        bodyMap.put("url_success", urlSuccess);
        if (urlCallback != null) {
            bodyMap.put("url_callback", urlCallback);
        }
        bodyMap.put("merchant_id", merchantId);
        if (requiredTelegramId != null) {
            bodyMap.put("required_telegram_id", requiredTelegramId);
        }
        if (requiredTelegramUsername != null) {
            bodyMap.put("required_telegram_username", requiredTelegramUsername);
        }
        if (lifetime != null) {
            bodyMap.put("lifetime", lifetime);
        }
        if (additionalData != null) {
            bodyMap.put("additional_data", additionalData);
        }
        if (isTest != null) {
            bodyMap.put("is_test", isTest);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/invoice",
            null,
            body,
            PaymentsInvoiceCreateResponse.class);
    }

    /**
     * Get Invoice
     * <p>{@code GET /invoice}</p>
     * @param invoiceId Invoice ID. (optional)
     * @param paymentId Payment ID. (optional)
     * @return API response as PaymentsInvoiceGetResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsInvoiceGetResponse paymentsInvoiceGet(Long invoiceId, String paymentId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (invoiceId != null) {
            query.add(new String[]{"invoice_id", String.valueOf(invoiceId)});
        }
        if (paymentId != null) {
            query.add(new String[]{"payment_id", String.valueOf(paymentId)});
        }
        return client.request(
            "get",
            "/invoice",
            query,
            null,
            PaymentsInvoiceGetResponse.class);
    }

    /**
     * Get Invoice List
     * <p>{@code GET /invoice/list}</p>
     * @param page The number of the page to display results from. (optional)
     * @param currency Currency of the created invoice. (optional)
     * @param status Status of the invoice. (optional)
     * @param amount Invoice amount. (optional)
     * @param merchantId Merchant ID. (optional)
     * @return API response as PaymentsInvoiceListResponse
     * @throws LolzteamException on API errors
     */
    public PaymentsInvoiceListResponse paymentsInvoiceList(Long page, JsonNode currency, String status, Double amount, Long merchantId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (page != null) {
            query.add(new String[]{"page", String.valueOf(page)});
        }
        if (currency != null) {
            query.add(new String[]{"currency", String.valueOf(currency)});
        }
        if (status != null) {
            query.add(new String[]{"status", String.valueOf(status)});
        }
        if (amount != null) {
            query.add(new String[]{"amount", String.valueOf(amount)});
        }
        if (merchantId != null) {
            query.add(new String[]{"merchant_id", String.valueOf(merchantId)});
        }
        return client.request(
            "get",
            "/invoice/list",
            query,
            null,
            PaymentsInvoiceListResponse.class);
    }

    // ── Profile ──

    /**
     * Edit Market Settings
     * <p>{@code PUT /me}</p>
     * @param user (optional)
     * @param option (optional)
     * @param allowAcceptAccounts Usernames who can transfer market accounts to you. Separate values with a comma. (optional)
     * @param telegramApiId Telegram api id. (optional)
     * @param telegramApiHash Telegram api hash. (optional)
     * @param telegramDeviceModel Telegram device model. (optional)
     * @param telegramSystemVersion Telegram system version. (optional)
     * @param telegramAppVersion Telegram app version. (optional)
     * @param telegramLangPack Telegram lang pack. (optional)
     * @param telegramLangCode Telegram lang code. (optional)
     * @param telegramSystemLangCode Telegram system lang code. (optional)
     * @param clearTelegramClient Clear Telegram data. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profileEdit(JsonNode user, JsonNode option, java.util.List<String> allowAcceptAccounts, String telegramApiId, String telegramApiHash, String telegramDeviceModel, String telegramSystemVersion, String telegramAppVersion, String telegramLangPack, String telegramLangCode, String telegramSystemLangCode, Boolean clearTelegramClient) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (user != null) {
            bodyMap.put("user", user);
        }
        if (option != null) {
            bodyMap.put("option", option);
        }
        if (allowAcceptAccounts != null) {
            bodyMap.put("allow_accept_accounts", allowAcceptAccounts);
        }
        if (telegramApiId != null) {
            bodyMap.put("telegram_api_id", telegramApiId);
        }
        if (telegramApiHash != null) {
            bodyMap.put("telegram_api_hash", telegramApiHash);
        }
        if (telegramDeviceModel != null) {
            bodyMap.put("telegram_device_model", telegramDeviceModel);
        }
        if (telegramSystemVersion != null) {
            bodyMap.put("telegram_system_version", telegramSystemVersion);
        }
        if (telegramAppVersion != null) {
            bodyMap.put("telegram_app_version", telegramAppVersion);
        }
        if (telegramLangPack != null) {
            bodyMap.put("telegram_lang_pack", telegramLangPack);
        }
        if (telegramLangCode != null) {
            bodyMap.put("telegram_lang_code", telegramLangCode);
        }
        if (telegramSystemLangCode != null) {
            bodyMap.put("telegram_system_lang_code", telegramSystemLangCode);
        }
        if (clearTelegramClient != null) {
            bodyMap.put("clear_telegram_client", clearTelegramClient);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "put",
            "/me",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Profile
     * <p>{@code GET /me}</p>
     * @param fieldsInclude List of hidden fields to include. (optional)
     * @return API response as ProfileGetResponse
     * @throws LolzteamException on API errors
     */
    public ProfileGetResponse profileGet(java.util.List<String> fieldsInclude) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (fieldsInclude != null) {
            for (Object item : fieldsInclude) {
                query.add(new String[]{"fields_include", String.valueOf(item)});
            }
        }
        return client.request(
            "get",
            "/me",
            query,
            null,
            ProfileGetResponse.class);
    }

    // ── Proxy ──

    /**
     * Add Proxy
     * <p>{@code POST /proxy}</p>
     * @param proxyIp Proxy ip or host. Required if **proxy_row** is not specified. (optional)
     * @param proxyPort Proxy port. Required if **proxy_row** is not specified. (optional)
     * @param proxyUser Proxy username. Required if **proxy_row** is not specified. (optional)
     * @param proxyPass Proxy password. Required if **proxy_row** is not specified. (optional)
     * @param proxyRow Proxy list in String format ip:port:user:pass. Each proxy must be start with new line (use \r\n separator) (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode proxyAdd(String proxyIp, Long proxyPort, String proxyUser, String proxyPass, String proxyRow) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (proxyIp != null) {
            bodyMap.put("proxy_ip", proxyIp);
        }
        if (proxyPort != null) {
            bodyMap.put("proxy_port", proxyPort);
        }
        if (proxyUser != null) {
            bodyMap.put("proxy_user", proxyUser);
        }
        if (proxyPass != null) {
            bodyMap.put("proxy_pass", proxyPass);
        }
        if (proxyRow != null) {
            bodyMap.put("proxy_row", proxyRow);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/proxy",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Proxy
     * <p>{@code DELETE /proxy}</p>
     * @param proxyId Id of an existing proxy. (optional)
     * @param deleteAll Delete all proxies. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode proxyDelete(Long proxyId, Boolean deleteAll) throws LolzteamException {
        return client.request(
            "delete",
            "/proxy",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Proxy
     * <p>{@code GET /proxy}</p>
     * @return API response as ProxyGetResponse
     * @throws LolzteamException on API errors
     */
    public ProxyGetResponse proxyGet() throws LolzteamException {
        return client.request(
            "get",
            "/proxy",
            null,
            null,
            ProxyGetResponse.class);
    }

    // ── Account publishing ──

    /**
     * Add Account
     * <p>{@code POST /item/add}</p>
     * @param price Current price of account in your currency.
     * @param categoryId Accounts category.
     * @param currency
     * @param itemOrigin Account origin. Where did you get it from.
     * @param title Title of account. If **title** specified and **title_en** is empty, **title_en** will be automatically translated to English language. (optional)
     * @param titleEn English title of account. If **title_en** specified and **title** is empty, **title** will be automatically translated to Russian language. (optional)
     * @param extendedGuarantee Guarantee type. (optional)
     * @param description Account public description. (optional)
     * @param information Account private information (visible only for buyer). (optional)
     * @param forceTempEmail Get temporary email if not required by category. Available for Supercell, Fortnite and Epic Games categories. (optional)
     * @param resellItemId Put item id, if you are trying to resell item. This is useful to pass temporary email from reselling item to new item. You will get same temporary email from reselling account. (optional)
     * @param hasEmailLoginData Required if a **category** is one of list of Required email login data categories. (optional)
     * @param emailLoginData Required if a **category** is one of list of Required email login data categories. Email login data (email:password format). (optional)
     * @param emailType Email type. (optional)
     * @param allowAskDiscount Allow users to ask discount for this account. (optional)
     * @param proxyId Proxy id that will be used to check account. (optional)
     * @param randomProxy (optional)
     * @return API response as PublishingAddResponse
     * @throws LolzteamException on API errors
     */
    public PublishingAddResponse publishingAdd(Double price, Long categoryId, JsonNode currency, String itemOrigin, String title, String titleEn, Long extendedGuarantee, String description, String information, Boolean forceTempEmail, Long resellItemId, Boolean hasEmailLoginData, String emailLoginData, String emailType, Boolean allowAskDiscount, Long proxyId, JsonNode randomProxy) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        bodyMap.put("price", price);
        bodyMap.put("category_id", categoryId);
        bodyMap.put("currency", currency);
        bodyMap.put("item_origin", itemOrigin);
        if (extendedGuarantee != null) {
            bodyMap.put("extended_guarantee", extendedGuarantee);
        }
        if (description != null) {
            bodyMap.put("description", description);
        }
        if (information != null) {
            bodyMap.put("information", information);
        }
        if (forceTempEmail != null) {
            bodyMap.put("forceTempEmail", forceTempEmail);
        }
        if (resellItemId != null) {
            bodyMap.put("resell_item_id", resellItemId);
        }
        if (hasEmailLoginData != null) {
            bodyMap.put("has_email_login_data", hasEmailLoginData);
        }
        if (emailLoginData != null) {
            bodyMap.put("email_login_data", emailLoginData);
        }
        if (emailType != null) {
            bodyMap.put("email_type", emailType);
        }
        if (allowAskDiscount != null) {
            bodyMap.put("allow_ask_discount", allowAskDiscount);
        }
        if (proxyId != null) {
            bodyMap.put("proxy_id", proxyId);
        }
        if (randomProxy != null) {
            bodyMap.put("random_proxy", randomProxy);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/item/add",
            null,
            body,
            PublishingAddResponse.class);
    }

    /**
     * Check Account Details
     * <p>{@code POST /{item_id}/goods/check}</p>
     * @param itemId Item id.
     * @param resellItemId Put if you are trying to resell an account. (optional)
     * @param randomProxy Set this parameter to **true** so that the Market will take a random proxy from its pool for each of your requests. Otherwise, if this parameter is set to **false** or not set, the Market will take a specific proxy from its pool, which is predefined for each item. &gt; This parameter only works with proxies from the Market pool. If you want to use your own proxies, use the proxy_id or extra[proxy] parameter. (optional)
     * @param login Account login (or email). (optional)
     * @param password Account password. (optional)
     * @param loginPassword Account login data (login:password format). (optional)
     * @param hasEmailLoginData Required if a **category** is one of list of Required email login data categories. (optional)
     * @param emailLoginData Required if a **category** is one of list of Required email login data categories. Email login data (email:password format). (optional)
     * @param emailType Email type. (optional)
     * @param extra (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingCheck(Long itemId, Long resellItemId, Boolean randomProxy, String login, String password, String loginPassword, Boolean hasEmailLoginData, String emailLoginData, String emailType, JsonNode extra) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (resellItemId != null) {
            bodyMap.put("resell_item_id", resellItemId);
        }
        if (randomProxy != null) {
            bodyMap.put("random_proxy", randomProxy);
        }
        if (login != null) {
            bodyMap.put("login", login);
        }
        if (password != null) {
            bodyMap.put("password", password);
        }
        if (loginPassword != null) {
            bodyMap.put("login_password", loginPassword);
        }
        if (hasEmailLoginData != null) {
            bodyMap.put("has_email_login_data", hasEmailLoginData);
        }
        if (emailLoginData != null) {
            bodyMap.put("email_login_data", emailLoginData);
        }
        if (emailType != null) {
            bodyMap.put("email_type", emailType);
        }
        if (extra != null) {
            bodyMap.put("extra", extra);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/goods/check",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Add an External Account
     * <p>{@code POST /{item_id}/external-account}</p>
     * @param itemId Item id.
     * @param type External account type.
     * @param login Account login data (login:password format). (optional)
     * @param emailLoginData Email login data (email:password format). (optional)
     * @param cookies Cookies. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingExternal(Long itemId, String type, String login, String emailLoginData, String cookies) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("type", type);
        if (login != null) {
            bodyMap.put("login", login);
        }
        if (emailLoginData != null) {
            bodyMap.put("email_login_data", emailLoginData);
        }
        if (cookies != null) {
            bodyMap.put("cookies", cookies);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/external-account",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Fast Account Upload
     * <p>{@code POST /item/fast-sell}</p>
     * @param price Current price of account in your currency.
     * @param categoryId Accounts category.
     * @param currency Using currency.
     * @param itemOrigin Account origin. Where did you get it from.
     * @param title Title of account. If **title** specified and **title_en** is empty, **title_en** will be automatically translated to English language. (optional)
     * @param titleEn English title of account. If **title_en** specified and **title** is empty, **title** will be automatically translated to Russian language. (optional)
     * @param extendedGuarantee Guarantee type. (optional)
     * @param allowAskDiscount Allow users to ask discount for this account. (optional)
     * @param proxyId Proxy id that will be used to check account. (optional)
     * @param randomProxy (optional)
     * @param description Account public description. (optional)
     * @param information Account private information (visible only for buyer). (optional)
     * @param login Account login (or email). (optional)
     * @param password Account password. (optional)
     * @param loginPassword Account login data (login:password format). (optional)
     * @param hasEmailLoginData Required if a **category** is one of list of Required email login data categories. (optional)
     * @param emailLoginData Required if a **category** is one of list of Required email login data categories. Email login data (email:password format). (optional)
     * @param emailType Email type. (optional)
     * @param extra (optional)
     * @return API response as PublishingFastSellResponse
     * @throws LolzteamException on API errors
     */
    public PublishingFastSellResponse publishingFastSell(Double price, Long categoryId, JsonNode currency, String itemOrigin, String title, String titleEn, Long extendedGuarantee, Boolean allowAskDiscount, Long proxyId, JsonNode randomProxy, String description, String information, String login, String password, String loginPassword, Boolean hasEmailLoginData, String emailLoginData, String emailType, JsonNode extra) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (title != null) {
            bodyMap.put("title", title);
        }
        if (titleEn != null) {
            bodyMap.put("title_en", titleEn);
        }
        bodyMap.put("price", price);
        bodyMap.put("category_id", categoryId);
        bodyMap.put("currency", currency);
        bodyMap.put("item_origin", itemOrigin);
        if (extendedGuarantee != null) {
            bodyMap.put("extended_guarantee", extendedGuarantee);
        }
        if (allowAskDiscount != null) {
            bodyMap.put("allow_ask_discount", allowAskDiscount);
        }
        if (proxyId != null) {
            bodyMap.put("proxy_id", proxyId);
        }
        if (randomProxy != null) {
            bodyMap.put("random_proxy", randomProxy);
        }
        if (description != null) {
            bodyMap.put("description", description);
        }
        if (information != null) {
            bodyMap.put("information", information);
        }
        if (login != null) {
            bodyMap.put("login", login);
        }
        if (password != null) {
            bodyMap.put("password", password);
        }
        if (loginPassword != null) {
            bodyMap.put("login_password", loginPassword);
        }
        if (hasEmailLoginData != null) {
            bodyMap.put("has_email_login_data", hasEmailLoginData);
        }
        if (emailLoginData != null) {
            bodyMap.put("email_login_data", emailLoginData);
        }
        if (emailType != null) {
            bodyMap.put("email_type", emailType);
        }
        if (extra != null) {
            bodyMap.put("extra", extra);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/item/fast-sell",
            null,
            body,
            PublishingFastSellResponse.class);
    }

    // ── Account purchasing ──

    /**
     * Check Account
     * <p>{@code POST /{item_id}/check-account}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingCheck(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/check-account",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Confirm Buy
     * <p>{@code POST /{item_id}/confirm-buy}</p>
     * @param itemId Item id.
     * @param price Current price of account in your currency. (optional)
     * @param balanceId Balance ID that will be used to purchase specified item. (optional)
     * @return API response as PurchasingConfirmResponse
     * @throws LolzteamException on API errors
     */
    public PurchasingConfirmResponse purchasingConfirm(Long itemId, Long price, Long balanceId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (price != null) {
            bodyMap.put("price", price);
        }
        if (balanceId != null) {
            bodyMap.put("balance_id", balanceId);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/confirm-buy",
            null,
            body,
            PurchasingConfirmResponse.class);
    }

    /**
     * Cancel Discount Request
     * <p>{@code DELETE /{item_id}/discount}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingDiscountCancel(Long itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/" + itemId + "/discount",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Discount Request
     * <p>{@code POST /{item_id}/discount}</p>
     * @param itemId Item id.
     * @param discountPrice Requested discounted price.
     * @param message Message to the seller. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingDiscountRequest(Long itemId, Double discountPrice, String message) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        bodyMap.put("discount_price", discountPrice);
        if (message != null) {
            bodyMap.put("message", message);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/discount",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Fast Buy Account
     * <p>{@code POST /{item_id}/fast-buy}</p>
     * @param itemId Item id.
     * @param price Current price of account in your currency. (optional)
     * @param balanceId Balance ID that will be used to purchase specified item. (optional)
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingFastBuy(Long itemId, Double price, Long balanceId) throws LolzteamException {
        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
        if (price != null) {
            bodyMap.put("price", price);
        }
        if (balanceId != null) {
            bodyMap.put("balance_id", balanceId);
        }
        String jsonBody;
        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }
        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException("JSON serialization error", e); }
        RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/fast-buy",
            null,
            body,
            JsonNode.class);
    }
}

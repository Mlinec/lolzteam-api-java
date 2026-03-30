package com.lolzteam.market;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.ApiClient;
import com.lolzteam.LolzteamException;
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode autoPaymentsCreate(String usernameReceiver, Long day, Double amount, String secretAnswer, Object currency, String description) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (secretAnswer != null) bodyNode.set("secret_answer", ApiClient.getMapper().valueToTree(secretAnswer));
        bodyNode.set("username_receiver", ApiClient.getMapper().valueToTree(usernameReceiver));
        bodyNode.set("day", ApiClient.getMapper().valueToTree(day));
        bodyNode.set("amount", ApiClient.getMapper().valueToTree(amount));
        if (currency != null) bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        if (description != null) bodyNode.set("description", ApiClient.getMapper().valueToTree(description));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/auto-payment",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode autoPaymentsList() throws LolzteamException {
        return client.request(
            "get",
            "/auto-payments",
            null,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("from_balance", ApiClient.getMapper().valueToTree(fromBalance));
        bodyNode.set("to_balance", ApiClient.getMapper().valueToTree(toBalance));
        bodyNode.set("amount", ApiClient.getMapper().valueToTree(amount));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("payment_id", ApiClient.getMapper().valueToTree(paymentId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsCurrency() throws LolzteamException {
        return client.request(
            "get",
            "/currency",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Check Transfer Fee
     * <p>{@code GET /balance/transfer/fee}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsFee(Double amount) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (amount != null) query.add(new String[]{"amount", String.valueOf(amount)});
        return client.request(
            "get",
            "/balance/transfer/fee",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Payments History
     * <p>{@code GET /user/payments}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsHistory(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("type") : null;
            if (_v != null) query.add(new String[]{"type", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("operation_id_lt") : null;
            if (_v != null) query.add(new String[]{"operation_id_lt", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("receiver") : null;
            if (_v != null) query.add(new String[]{"receiver", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sender") : null;
            if (_v != null) query.add(new String[]{"sender", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("is_api") : null;
            if (_v != null) query.add(new String[]{"is_api", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("startDate") : null;
            if (_v != null) query.add(new String[]{"startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("endDate") : null;
            if (_v != null) query.add(new String[]{"endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("wallet") : null;
            if (_v != null) query.add(new String[]{"wallet", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("comment") : null;
            if (_v != null) query.add(new String[]{"comment", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("is_hold") : null;
            if (_v != null) query.add(new String[]{"is_hold", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show_payment_stats") : null;
            if (_v != null) query.add(new String[]{"show_payment_stats", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/user/payments",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Create Payout
     * <p>{@code POST /balance/payout}</p>
     * @param paymentSystem
     * @param wallet
     * @param amount
     * @param currency
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsPayout(String paymentSystem, String wallet, Double amount, Object currency, Boolean includeFee, Object extra) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("payment_system", ApiClient.getMapper().valueToTree(paymentSystem));
        bodyNode.set("wallet", ApiClient.getMapper().valueToTree(wallet));
        bodyNode.set("amount", ApiClient.getMapper().valueToTree(amount));
        bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        if (includeFee != null) bodyNode.set("include_fee", ApiClient.getMapper().valueToTree(includeFee));
        if (extra != null) bodyNode.set("extra", ApiClient.getMapper().valueToTree(extra));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsPayoutServices() throws LolzteamException {
        return client.request(
            "get",
            "/balance/payout/services",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Transfer Money
     * <p>{@code POST /balance/transfer}</p>
     * @param amount Amount to send in your currency.
     * @param currency Using currency for amount.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsTransfer(Long amount, Object currency, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("user_id") : null; if (_v != null) bodyNode.set("user_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("username") : null; if (_v != null) bodyNode.set("username", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("amount", ApiClient.getMapper().valueToTree(amount));
        bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        { Object _v = params != null ? params.get("comment") : null; if (_v != null) bodyNode.set("comment", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_deal") : null; if (_v != null) bodyNode.set("telegram_deal", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_username") : null; if (_v != null) bodyNode.set("telegram_username", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("transfer_hold") : null; if (_v != null) bodyNode.set("transfer_hold", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hold_length_value") : null; if (_v != null) bodyNode.set("hold_length_value", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("hold_length_option") : null; if (_v != null) bodyNode.set("hold_length_option", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode batch() throws LolzteamException {
        return client.request(
            "post",
            "/batch",
            null,
            null,
            JsonNode.class);
    }

    // ── Cart ──

    /**
     * Add Item to Cart
     * <p>{@code POST /cart}</p>
     * @param itemId
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode cartAdd(Object itemId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("item_id", ApiClient.getMapper().valueToTree(itemId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/cart",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Delete Item From Cart
     * <p>{@code DELETE /cart}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode cartDelete(Object itemId) throws LolzteamException {
        return client.request(
            "delete",
            "/cart",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Cart Items
     * <p>{@code GET /cart}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode cartGet(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("category_id") : null;
            if (_v != null) query.add(new String[]{"category_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryAll(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryBattleNet(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eg") : null;
            if (_v != null) query.add(new String[]{"eg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("edit_btag") : null;
            if (_v != null) query.add(new String[]{"edit_btag", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("changeable_fn") : null;
            if (_v != null) query.add(new String[]{"changeable_fn", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("real_id") : null;
            if (_v != null) query.add(new String[]{"real_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parent_control") : null;
            if (_v != null) query.add(new String[]{"parent_control", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("no_bans") : null;
            if (_v != null) query.add(new String[]{"no_bans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_min") : null;
            if (_v != null) query.add(new String[]{"balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_max") : null;
            if (_v != null) query.add(new String[]{"balance_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/battlenet",
            query,
            null,
            JsonNode.class);
    }

    /**
     * ChatGPT
     * <p>{@code GET /chatgpt}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryChatGPT(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"subscription[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("autorenewal") : null;
            if (_v != null) query.add(new String[]{"autorenewal", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("transactions") : null;
            if (_v != null) query.add(new String[]{"transactions", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("openai_tier") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"openai_tier[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("openai_balance_min") : null;
            if (_v != null) query.add(new String[]{"openai_balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("openai_balance_max") : null;
            if (_v != null) query.add(new String[]{"openai_balance_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/chatgpt",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Discord
     * <p>{@code GET /discord}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryDiscord(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nitro") : null;
            if (_v != null) query.add(new String[]{"nitro", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nitro_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"nitro_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("nitro_length") : null;
            if (_v != null) query.add(new String[]{"nitro_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nitro_period") : null;
            if (_v != null) query.add(new String[]{"nitro_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("boosts_min") : null;
            if (_v != null) query.add(new String[]{"boosts_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("boosts_max") : null;
            if (_v != null) query.add(new String[]{"boosts_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("billing") : null;
            if (_v != null) query.add(new String[]{"billing", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gifts") : null;
            if (_v != null) query.add(new String[]{"gifts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("transactions") : null;
            if (_v != null) query.add(new String[]{"transactions", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("badge") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"badge[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("condition") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"condition[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("chat_min") : null;
            if (_v != null) query.add(new String[]{"chat_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("chat_max") : null;
            if (_v != null) query.add(new String[]{"chat_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_admin_members") : null;
            if (_v != null) query.add(new String[]{"min_admin_members", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_admin_members") : null;
            if (_v != null) query.add(new String[]{"max_admin_members", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_admin") : null;
            if (_v != null) query.add(new String[]{"min_admin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_admin") : null;
            if (_v != null) query.add(new String[]{"max_admin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("language") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"language[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_language") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_language[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("clans") : null;
            if (_v != null) query.add(new String[]{"clans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_admin_clans") : null;
            if (_v != null) query.add(new String[]{"min_admin_clans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_admin_clans") : null;
            if (_v != null) query.add(new String[]{"max_admin_clans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_owner_clans") : null;
            if (_v != null) query.add(new String[]{"min_owner_clans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_owner_clans") : null;
            if (_v != null) query.add(new String[]{"max_owner_clans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("min_servers") : null;
            if (_v != null) query.add(new String[]{"min_servers", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_servers") : null;
            if (_v != null) query.add(new String[]{"max_servers", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("2fa") : null;
            if (_v != null) query.add(new String[]{"2fa", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_full_credits") : null;
            if (_v != null) query.add(new String[]{"min_full_credits", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_full_credits") : null;
            if (_v != null) query.add(new String[]{"max_full_credits", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_basic_credits") : null;
            if (_v != null) query.add(new String[]{"min_basic_credits", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_basic_credits") : null;
            if (_v != null) query.add(new String[]{"max_basic_credits", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_orbs") : null;
            if (_v != null) query.add(new String[]{"min_orbs", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_orbs") : null;
            if (_v != null) query.add(new String[]{"max_orbs", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/discord",
            query,
            null,
            JsonNode.class);
    }

    /**
     * EA (Origin)
     * <p>{@code GET /ea}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryEA(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("gmin") : null;
            if (_v != null) query.add(new String[]{"gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmax") : null;
            if (_v != null) query.add(new String[]{"gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("al_rank_min") : null;
            if (_v != null) query.add(new String[]{"al_rank_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("al_rank_max") : null;
            if (_v != null) query.add(new String[]{"al_rank_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("al_level_min") : null;
            if (_v != null) query.add(new String[]{"al_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("al_level_max") : null;
            if (_v != null) query.add(new String[]{"al_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("has_ban") : null;
            if (_v != null) query.add(new String[]{"has_ban", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("xbox_connected") : null;
            if (_v != null) query.add(new String[]{"xbox_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("steam_connected") : null;
            if (_v != null) query.add(new String[]{"steam_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("psn_connected") : null;
            if (_v != null) query.add(new String[]{"psn_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v != null) query.add(new String[]{"subscription", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hours_played") : null;
            if (_v != null) query.add(new String[]{"hours_played", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hours_played_max") : null;
            if (_v != null) query.add(new String[]{"hours_played_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("transactions") : null;
            if (_v != null) query.add(new String[]{"transactions", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/ea",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Epic Games
     * <p>{@code GET /epicgames}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryEpicGames(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eg") : null;
            if (_v != null) query.add(new String[]{"eg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("change_email") : null;
            if (_v != null) query.add(new String[]{"change_email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rl_purchases") : null;
            if (_v != null) query.add(new String[]{"rl_purchases", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_min") : null;
            if (_v != null) query.add(new String[]{"balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_max") : null;
            if (_v != null) query.add(new String[]{"balance_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rewards_balance_min") : null;
            if (_v != null) query.add(new String[]{"rewards_balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rewards_balance_max") : null;
            if (_v != null) query.add(new String[]{"rewards_balance_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmin") : null;
            if (_v != null) query.add(new String[]{"gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmax") : null;
            if (_v != null) query.add(new String[]{"gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hours_played") : null;
            if (_v != null) query.add(new String[]{"hours_played", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hours_played_max") : null;
            if (_v != null) query.add(new String[]{"hours_played_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/epicgames",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Escape from Tarkov
     * <p>{@code GET /escape-from-tarkov}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryEscapeFromTarkov(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("region") : null;
            if (_v != null) query.add(new String[]{"region", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("version") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"version[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_min") : null;
            if (_v != null) query.add(new String[]{"level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_max") : null;
            if (_v != null) query.add(new String[]{"level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pve") : null;
            if (_v != null) query.add(new String[]{"pve", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("side") : null;
            if (_v != null) query.add(new String[]{"side", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/escape-from-tarkov",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Fortnite
     * <p>{@code GET /fortnite}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryFortnite(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("temp_email") : null;
            if (_v != null) query.add(new String[]{"temp_email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eg") : null;
            if (_v != null) query.add(new String[]{"eg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("smin") : null;
            if (_v != null) query.add(new String[]{"smin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("smax") : null;
            if (_v != null) query.add(new String[]{"smax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("vbmin") : null;
            if (_v != null) query.add(new String[]{"vbmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("vbmax") : null;
            if (_v != null) query.add(new String[]{"vbmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("skin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"skin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("pickaxe") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"pickaxe[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("glider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"glider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("dance") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"dance[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("change_email") : null;
            if (_v != null) query.add(new String[]{"change_email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("platform") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"platform[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("skins_shop_min") : null;
            if (_v != null) query.add(new String[]{"skins_shop_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("skins_shop_max") : null;
            if (_v != null) query.add(new String[]{"skins_shop_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxes_shop_min") : null;
            if (_v != null) query.add(new String[]{"pickaxes_shop_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxes_shop_max") : null;
            if (_v != null) query.add(new String[]{"pickaxes_shop_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dances_shop_min") : null;
            if (_v != null) query.add(new String[]{"dances_shop_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dances_shop_max") : null;
            if (_v != null) query.add(new String[]{"dances_shop_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gliders_shop_min") : null;
            if (_v != null) query.add(new String[]{"gliders_shop_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gliders_shop_max") : null;
            if (_v != null) query.add(new String[]{"gliders_shop_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("skins_shop_vbmin") : null;
            if (_v != null) query.add(new String[]{"skins_shop_vbmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("skins_shop_vbmax") : null;
            if (_v != null) query.add(new String[]{"skins_shop_vbmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxes_shop_vbmin") : null;
            if (_v != null) query.add(new String[]{"pickaxes_shop_vbmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxes_shop_vbmax") : null;
            if (_v != null) query.add(new String[]{"pickaxes_shop_vbmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dances_shop_vbmin") : null;
            if (_v != null) query.add(new String[]{"dances_shop_vbmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dances_shop_vbmax") : null;
            if (_v != null) query.add(new String[]{"dances_shop_vbmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gliders_shop_vbmin") : null;
            if (_v != null) query.add(new String[]{"gliders_shop_vbmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gliders_shop_vbmax") : null;
            if (_v != null) query.add(new String[]{"gliders_shop_vbmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bp") : null;
            if (_v != null) query.add(new String[]{"bp", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lmin") : null;
            if (_v != null) query.add(new String[]{"lmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lmax") : null;
            if (_v != null) query.add(new String[]{"lmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bp_lmin") : null;
            if (_v != null) query.add(new String[]{"bp_lmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bp_lmax") : null;
            if (_v != null) query.add(new String[]{"bp_lmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date") : null;
            if (_v != null) query.add(new String[]{"last_trans_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date_period") : null;
            if (_v != null) query.add(new String[]{"last_trans_date_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("no_trans") : null;
            if (_v != null) query.add(new String[]{"no_trans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("xbox_linkable") : null;
            if (_v != null) query.add(new String[]{"xbox_linkable", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("psn_linkable") : null;
            if (_v != null) query.add(new String[]{"psn_linkable", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rl_purchases") : null;
            if (_v != null) query.add(new String[]{"rl_purchases", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("refund_credits_min") : null;
            if (_v != null) query.add(new String[]{"refund_credits_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("refund_credits_max") : null;
            if (_v != null) query.add(new String[]{"refund_credits_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxe_min") : null;
            if (_v != null) query.add(new String[]{"pickaxe_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pickaxe_max") : null;
            if (_v != null) query.add(new String[]{"pickaxe_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dmin") : null;
            if (_v != null) query.add(new String[]{"dmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dmax") : null;
            if (_v != null) query.add(new String[]{"dmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmin") : null;
            if (_v != null) query.add(new String[]{"gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmax") : null;
            if (_v != null) query.add(new String[]{"gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/fortnite",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Gifts
     * <p>{@code GET /gifts}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryGifts(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v != null) query.add(new String[]{"subscription", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/gifts",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Hytale
     * <p>{@code GET /hytale}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryHytale(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("edition") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"edition[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("profiles_min") : null;
            if (_v != null) query.add(new String[]{"profiles_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("profiles_max") : null;
            if (_v != null) query.add(new String[]{"profiles_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/hytale",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Instagram
     * <p>{@code GET /instagram}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryInstagram(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("cookies") : null;
            if (_v != null) query.add(new String[]{"cookies", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("login_without_cookies") : null;
            if (_v != null) query.add(new String[]{"login_without_cookies", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_min") : null;
            if (_v != null) query.add(new String[]{"followers_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_max") : null;
            if (_v != null) query.add(new String[]{"followers_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("post_min") : null;
            if (_v != null) query.add(new String[]{"post_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("post_max") : null;
            if (_v != null) query.add(new String[]{"post_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/instagram",
            query,
            null,
            JsonNode.class);
    }

    /**
     * miHoYo
     * <p>{@code GET /mihoyo}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryMihoyo(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("ea") : null;
            if (_v != null) query.add(new String[]{"ea", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"region", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_region", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("genshin_character") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"genshin_character[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("genshin_character_constellations") : null;
            if (_v != null) query.add(new String[]{"genshin_character_constellations", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_character_constellations_max") : null;
            if (_v != null) query.add(new String[]{"genshin_character_constellations_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_weapon") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"genshin_weapon[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("genshin_char_min") : null;
            if (_v != null) query.add(new String[]{"genshin_char_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_char_max") : null;
            if (_v != null) query.add(new String[]{"genshin_char_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_legendary_min") : null;
            if (_v != null) query.add(new String[]{"genshin_legendary_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_legendary_max") : null;
            if (_v != null) query.add(new String[]{"genshin_legendary_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_level_min") : null;
            if (_v != null) query.add(new String[]{"genshin_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_level_max") : null;
            if (_v != null) query.add(new String[]{"genshin_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_legendary_weapon_min") : null;
            if (_v != null) query.add(new String[]{"genshin_legendary_weapon_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_legendary_weapon_max") : null;
            if (_v != null) query.add(new String[]{"genshin_legendary_weapon_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("constellations_min") : null;
            if (_v != null) query.add(new String[]{"constellations_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("constellations_max") : null;
            if (_v != null) query.add(new String[]{"constellations_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_achievement_min") : null;
            if (_v != null) query.add(new String[]{"genshin_achievement_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_achievement_max") : null;
            if (_v != null) query.add(new String[]{"genshin_achievement_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_currency_min") : null;
            if (_v != null) query.add(new String[]{"genshin_currency_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("genshin_currency_max") : null;
            if (_v != null) query.add(new String[]{"genshin_currency_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_character") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"honkai_character[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("honkai_character_eidolons") : null;
            if (_v != null) query.add(new String[]{"honkai_character_eidolons", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_character_eidolons_max") : null;
            if (_v != null) query.add(new String[]{"honkai_character_eidolons_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_weapon") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"honkai_weapon[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("honkai_char_min") : null;
            if (_v != null) query.add(new String[]{"honkai_char_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_char_max") : null;
            if (_v != null) query.add(new String[]{"honkai_char_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_legendary_min") : null;
            if (_v != null) query.add(new String[]{"honkai_legendary_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_legendary_max") : null;
            if (_v != null) query.add(new String[]{"honkai_legendary_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_level_min") : null;
            if (_v != null) query.add(new String[]{"honkai_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_level_max") : null;
            if (_v != null) query.add(new String[]{"honkai_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_legendary_weapon_min") : null;
            if (_v != null) query.add(new String[]{"honkai_legendary_weapon_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_legendary_weapon_max") : null;
            if (_v != null) query.add(new String[]{"honkai_legendary_weapon_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eidolons_min") : null;
            if (_v != null) query.add(new String[]{"eidolons_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eidolons_max") : null;
            if (_v != null) query.add(new String[]{"eidolons_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_achievement_min") : null;
            if (_v != null) query.add(new String[]{"honkai_achievement_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_achievement_max") : null;
            if (_v != null) query.add(new String[]{"honkai_achievement_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_currency_min") : null;
            if (_v != null) query.add(new String[]{"honkai_currency_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("honkai_currency_max") : null;
            if (_v != null) query.add(new String[]{"honkai_currency_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_character") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"zenless_character[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("zenless_character_cinemas") : null;
            if (_v != null) query.add(new String[]{"zenless_character_cinemas", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_character_cinemas_max") : null;
            if (_v != null) query.add(new String[]{"zenless_character_cinemas_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_weapon") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"zenless_weapon[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("zenless_legendary_min") : null;
            if (_v != null) query.add(new String[]{"zenless_legendary_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_legendary_max") : null;
            if (_v != null) query.add(new String[]{"zenless_legendary_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cinemas_min") : null;
            if (_v != null) query.add(new String[]{"cinemas_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cinemas_max") : null;
            if (_v != null) query.add(new String[]{"cinemas_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_legendary_weapon_min") : null;
            if (_v != null) query.add(new String[]{"zenless_legendary_weapon_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_legendary_weapon_max") : null;
            if (_v != null) query.add(new String[]{"zenless_legendary_weapon_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_char_min") : null;
            if (_v != null) query.add(new String[]{"zenless_char_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_char_max") : null;
            if (_v != null) query.add(new String[]{"zenless_char_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_level_min") : null;
            if (_v != null) query.add(new String[]{"zenless_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_level_max") : null;
            if (_v != null) query.add(new String[]{"zenless_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_achievement_min") : null;
            if (_v != null) query.add(new String[]{"zenless_achievement_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_achievement_max") : null;
            if (_v != null) query.add(new String[]{"zenless_achievement_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_currency_min") : null;
            if (_v != null) query.add(new String[]{"zenless_currency_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("zenless_currency_max") : null;
            if (_v != null) query.add(new String[]{"zenless_currency_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/mihoyo",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Minecraft
     * <p>{@code GET /minecraft}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryMinecraft(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v != null) query.add(new String[]{"subscription", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("autorenewal") : null;
            if (_v != null) query.add(new String[]{"autorenewal", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("java") : null;
            if (_v != null) query.add(new String[]{"java", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bedrock") : null;
            if (_v != null) query.add(new String[]{"bedrock", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dungeons") : null;
            if (_v != null) query.add(new String[]{"dungeons", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("legends") : null;
            if (_v != null) query.add(new String[]{"legends", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("change_nickname") : null;
            if (_v != null) query.add(new String[]{"change_nickname", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("capes") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"capes[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("capes_min") : null;
            if (_v != null) query.add(new String[]{"capes_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("capes_max") : null;
            if (_v != null) query.add(new String[]{"capes_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("hypixel_ban") : null;
            if (_v != null) query.add(new String[]{"hypixel_ban", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hypixel_skyblock_api_enabled") : null;
            if (_v != null) query.add(new String[]{"hypixel_skyblock_api_enabled", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rank_hypixel") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"rank_hypixel[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("level_hypixel_min") : null;
            if (_v != null) query.add(new String[]{"level_hypixel_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_hypixel_max") : null;
            if (_v != null) query.add(new String[]{"level_hypixel_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("achievement_hypixel_min") : null;
            if (_v != null) query.add(new String[]{"achievement_hypixel_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("achievement_hypixel_max") : null;
            if (_v != null) query.add(new String[]{"achievement_hypixel_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_hypixel_skyblock_min") : null;
            if (_v != null) query.add(new String[]{"level_hypixel_skyblock_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_hypixel_skyblock_max") : null;
            if (_v != null) query.add(new String[]{"level_hypixel_skyblock_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("net_worth_hypixel_skyblock_min") : null;
            if (_v != null) query.add(new String[]{"net_worth_hypixel_skyblock_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("net_worth_hypixel_skyblock_max") : null;
            if (_v != null) query.add(new String[]{"net_worth_hypixel_skyblock_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_login_hypixel") : null;
            if (_v != null) query.add(new String[]{"last_login_hypixel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_login_hypixel_period") : null;
            if (_v != null) query.add(new String[]{"last_login_hypixel_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("can_change_details") : null;
            if (_v != null) query.add(new String[]{"can_change_details", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nickname_length_min") : null;
            if (_v != null) query.add(new String[]{"nickname_length_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nickname_length_max") : null;
            if (_v != null) query.add(new String[]{"nickname_length_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hypixel_ban_parsed") : null;
            if (_v != null) query.add(new String[]{"hypixel_ban_parsed", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("minecoins_min") : null;
            if (_v != null) query.add(new String[]{"minecoins_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("minecoins_max") : null;
            if (_v != null) query.add(new String[]{"minecoins_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/minecraft",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Riot
     * <p>{@code GET /riot}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryRiot(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rmin") : null;
            if (_v != null) query.add(new String[]{"rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rmax") : null;
            if (_v != null) query.add(new String[]{"rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_rmin") : null;
            if (_v != null) query.add(new String[]{"last_rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_rmax") : null;
            if (_v != null) query.add(new String[]{"last_rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("previous_rmin") : null;
            if (_v != null) query.add(new String[]{"previous_rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("previous_rmax") : null;
            if (_v != null) query.add(new String[]{"previous_rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("weaponSkin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"weaponSkin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("buddy") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"buddy[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("agent") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"agent[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("champion") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"champion[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("skin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"skin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_level_min") : null;
            if (_v != null) query.add(new String[]{"valorant_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_level_max") : null;
            if (_v != null) query.add(new String[]{"valorant_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lol_level_min") : null;
            if (_v != null) query.add(new String[]{"lol_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lol_level_max") : null;
            if (_v != null) query.add(new String[]{"lol_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_min") : null;
            if (_v != null) query.add(new String[]{"inv_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_max") : null;
            if (_v != null) query.add(new String[]{"inv_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("vp_min") : null;
            if (_v != null) query.add(new String[]{"vp_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("vp_max") : null;
            if (_v != null) query.add(new String[]{"vp_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_smin") : null;
            if (_v != null) query.add(new String[]{"valorant_smin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_smax") : null;
            if (_v != null) query.add(new String[]{"valorant_smax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_rank_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"valorant_rank_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("amin") : null;
            if (_v != null) query.add(new String[]{"amin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("amax") : null;
            if (_v != null) query.add(new String[]{"amax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"valorant_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("valorant_not_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"valorant_not_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("lol_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"lol_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("lol_not_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"lol_not_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("knife") : null;
            if (_v != null) query.add(new String[]{"knife", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lol_smin") : null;
            if (_v != null) query.add(new String[]{"lol_smin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lol_smax") : null;
            if (_v != null) query.add(new String[]{"lol_smax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("champion_min") : null;
            if (_v != null) query.add(new String[]{"champion_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("champion_max") : null;
            if (_v != null) query.add(new String[]{"champion_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_rate_min") : null;
            if (_v != null) query.add(new String[]{"win_rate_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_rate_max") : null;
            if (_v != null) query.add(new String[]{"win_rate_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("blue_min") : null;
            if (_v != null) query.add(new String[]{"blue_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("blue_max") : null;
            if (_v != null) query.add(new String[]{"blue_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("orange_min") : null;
            if (_v != null) query.add(new String[]{"orange_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("orange_max") : null;
            if (_v != null) query.add(new String[]{"orange_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("mythic_min") : null;
            if (_v != null) query.add(new String[]{"mythic_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("mythic_max") : null;
            if (_v != null) query.add(new String[]{"mythic_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("riot_min") : null;
            if (_v != null) query.add(new String[]{"riot_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("riot_max") : null;
            if (_v != null) query.add(new String[]{"riot_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_knife_min") : null;
            if (_v != null) query.add(new String[]{"valorant_knife_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("valorant_knife_max") : null;
            if (_v != null) query.add(new String[]{"valorant_knife_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rp_min") : null;
            if (_v != null) query.add(new String[]{"rp_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rp_max") : null;
            if (_v != null) query.add(new String[]{"rp_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("fa_min") : null;
            if (_v != null) query.add(new String[]{"fa_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("fa_max") : null;
            if (_v != null) query.add(new String[]{"fa_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lol_rank") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"lol_rank[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/riot",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Roblox
     * <p>{@code GET /roblox}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryRoblox(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("robux_min") : null;
            if (_v != null) query.add(new String[]{"robux_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("robux_max") : null;
            if (_v != null) query.add(new String[]{"robux_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("friends_min") : null;
            if (_v != null) query.add(new String[]{"friends_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("friends_max") : null;
            if (_v != null) query.add(new String[]{"friends_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_min") : null;
            if (_v != null) query.add(new String[]{"followers_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_max") : null;
            if (_v != null) query.add(new String[]{"followers_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v != null) query.add(new String[]{"subscription", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("autorenewal") : null;
            if (_v != null) query.add(new String[]{"autorenewal", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("xbox_connected") : null;
            if (_v != null) query.add(new String[]{"xbox_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("psn_connected") : null;
            if (_v != null) query.add(new String[]{"psn_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("verified") : null;
            if (_v != null) query.add(new String[]{"verified", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("age_verified") : null;
            if (_v != null) query.add(new String[]{"age_verified", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("incoming_robux_total_min") : null;
            if (_v != null) query.add(new String[]{"incoming_robux_total_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("incoming_robux_total_max") : null;
            if (_v != null) query.add(new String[]{"incoming_robux_total_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limited_price_min") : null;
            if (_v != null) query.add(new String[]{"limited_price_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limited_price_max") : null;
            if (_v != null) query.add(new String[]{"limited_price_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gamepass_min") : null;
            if (_v != null) query.add(new String[]{"gamepass_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gamepass_max") : null;
            if (_v != null) query.add(new String[]{"gamepass_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game_donations") : null;
            if (_v != null) query.add(new String[]{"game_donations", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_min") : null;
            if (_v != null) query.add(new String[]{"inv_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_max") : null;
            if (_v != null) query.add(new String[]{"inv_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("ugc_limited_price_min") : null;
            if (_v != null) query.add(new String[]{"ugc_limited_price_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("ugc_limited_price_max") : null;
            if (_v != null) query.add(new String[]{"ugc_limited_price_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("credit_balance_min") : null;
            if (_v != null) query.add(new String[]{"credit_balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("credit_balance_max") : null;
            if (_v != null) query.add(new String[]{"credit_balance_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("offsale_min") : null;
            if (_v != null) query.add(new String[]{"offsale_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("offsale_max") : null;
            if (_v != null) query.add(new String[]{"offsale_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("voice") : null;
            if (_v != null) query.add(new String[]{"voice", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("age_group") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"age_group[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_age_group") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_age_group[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/roblox",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Social Club
     * <p>{@code GET /socialclub}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categorySocialClub(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_min") : null;
            if (_v != null) query.add(new String[]{"level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("level_max") : null;
            if (_v != null) query.add(new String[]{"level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cash_min") : null;
            if (_v != null) query.add(new String[]{"cash_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cash_max") : null;
            if (_v != null) query.add(new String[]{"cash_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bank_cash_min") : null;
            if (_v != null) query.add(new String[]{"bank_cash_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bank_cash_max") : null;
            if (_v != null) query.add(new String[]{"bank_cash_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/socialclub",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Steam
     * <p>{@code GET /steam}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categorySteam(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("hours_played") : null;
            if (_v != null) query.add(new String[]{"hours_played", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("hours_played_max") : null;
            if (_v != null) query.add(new String[]{"hours_played_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eg") : null;
            if (_v != null) query.add(new String[]{"eg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("vac") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"vac[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("vac_skip_game_check") : null;
            if (_v != null) query.add(new String[]{"vac_skip_game_check", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rt") : null;
            if (_v != null) query.add(new String[]{"rt", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("trade_ban") : null;
            if (_v != null) query.add(new String[]{"trade_ban", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("trade_limit") : null;
            if (_v != null) query.add(new String[]{"trade_limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("mafile") : null;
            if (_v != null) query.add(new String[]{"mafile", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lmin") : null;
            if (_v != null) query.add(new String[]{"lmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("lmax") : null;
            if (_v != null) query.add(new String[]{"lmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rmin") : null;
            if (_v != null) query.add(new String[]{"rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rmax") : null;
            if (_v != null) query.add(new String[]{"rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("wingman_rmin") : null;
            if (_v != null) query.add(new String[]{"wingman_rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("wingman_rmax") : null;
            if (_v != null) query.add(new String[]{"wingman_rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("no_vac") : null;
            if (_v != null) query.add(new String[]{"no_vac", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("mm_ban") : null;
            if (_v != null) query.add(new String[]{"mm_ban", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_min") : null;
            if (_v != null) query.add(new String[]{"balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_max") : null;
            if (_v != null) query.add(new String[]{"balance_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_game") : null;
            if (_v != null) query.add(new String[]{"inv_game", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_min") : null;
            if (_v != null) query.add(new String[]{"inv_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("inv_max") : null;
            if (_v != null) query.add(new String[]{"inv_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("friends_min") : null;
            if (_v != null) query.add(new String[]{"friends_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("friends_max") : null;
            if (_v != null) query.add(new String[]{"friends_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmin") : null;
            if (_v != null) query.add(new String[]{"gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmax") : null;
            if (_v != null) query.add(new String[]{"gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_count_min") : null;
            if (_v != null) query.add(new String[]{"win_count_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_count_max") : null;
            if (_v != null) query.add(new String[]{"win_count_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("medal_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"medal_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("medal_operator_or") : null;
            if (_v != null) query.add(new String[]{"medal_operator_or", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("medal_min") : null;
            if (_v != null) query.add(new String[]{"medal_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("medal_max") : null;
            if (_v != null) query.add(new String[]{"medal_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gift") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"gift[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("gift_min") : null;
            if (_v != null) query.add(new String[]{"gift_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gift_max") : null;
            if (_v != null) query.add(new String[]{"gift_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("recently_hours_min") : null;
            if (_v != null) query.add(new String[]{"recently_hours_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("recently_hours_max") : null;
            if (_v != null) query.add(new String[]{"recently_hours_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("cs2_profile_rank_min") : null;
            if (_v != null) query.add(new String[]{"cs2_profile_rank_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cs2_profile_rank_max") : null;
            if (_v != null) query.add(new String[]{"cs2_profile_rank_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("solommr_min") : null;
            if (_v != null) query.add(new String[]{"solommr_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("solommr_max") : null;
            if (_v != null) query.add(new String[]{"solommr_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_game_count_min") : null;
            if (_v != null) query.add(new String[]{"d2_game_count_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_game_count_max") : null;
            if (_v != null) query.add(new String[]{"d2_game_count_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_win_count_min") : null;
            if (_v != null) query.add(new String[]{"d2_win_count_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_win_count_max") : null;
            if (_v != null) query.add(new String[]{"d2_win_count_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_behavior_min") : null;
            if (_v != null) query.add(new String[]{"d2_behavior_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_behavior_max") : null;
            if (_v != null) query.add(new String[]{"d2_behavior_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("faceit_lvl_min") : null;
            if (_v != null) query.add(new String[]{"faceit_lvl_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("faceit_lvl_max") : null;
            if (_v != null) query.add(new String[]{"faceit_lvl_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("points_min") : null;
            if (_v != null) query.add(new String[]{"points_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("points_max") : null;
            if (_v != null) query.add(new String[]{"points_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("relevant_gmin") : null;
            if (_v != null) query.add(new String[]{"relevant_gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("relevant_gmax") : null;
            if (_v != null) query.add(new String[]{"relevant_gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date") : null;
            if (_v != null) query.add(new String[]{"last_trans_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date_period") : null;
            if (_v != null) query.add(new String[]{"last_trans_date_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date_later") : null;
            if (_v != null) query.add(new String[]{"last_trans_date_later", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("last_trans_date_period_later") : null;
            if (_v != null) query.add(new String[]{"last_trans_date_period_later", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("no_trans") : null;
            if (_v != null) query.add(new String[]{"no_trans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("trans") : null;
            if (_v != null) query.add(new String[]{"trans", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gifts_purchase_min") : null;
            if (_v != null) query.add(new String[]{"gifts_purchase_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gifts_purchase_max") : null;
            if (_v != null) query.add(new String[]{"gifts_purchase_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("refunds_purchase_min") : null;
            if (_v != null) query.add(new String[]{"refunds_purchase_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("refunds_purchase_max") : null;
            if (_v != null) query.add(new String[]{"refunds_purchase_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("ingame_purchase_min") : null;
            if (_v != null) query.add(new String[]{"ingame_purchase_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("ingame_purchase_max") : null;
            if (_v != null) query.add(new String[]{"ingame_purchase_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("games_purchase_min") : null;
            if (_v != null) query.add(new String[]{"games_purchase_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("games_purchase_max") : null;
            if (_v != null) query.add(new String[]{"games_purchase_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("purchase_min") : null;
            if (_v != null) query.add(new String[]{"purchase_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("purchase_max") : null;
            if (_v != null) query.add(new String[]{"purchase_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("has_activated_keys") : null;
            if (_v != null) query.add(new String[]{"has_activated_keys", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("elo_min") : null;
            if (_v != null) query.add(new String[]{"elo_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("elo_max") : null;
            if (_v != null) query.add(new String[]{"elo_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cs2_map_rank") : null;
            if (_v != null) query.add(new String[]{"cs2_map_rank", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cs2_map_rmin") : null;
            if (_v != null) query.add(new String[]{"cs2_map_rmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cs2_map_rmax") : null;
            if (_v != null) query.add(new String[]{"cs2_map_rmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("has_faceit") : null;
            if (_v != null) query.add(new String[]{"has_faceit", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("faceit_csgo_lvl_min") : null;
            if (_v != null) query.add(new String[]{"faceit_csgo_lvl_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("faceit_csgo_lvl_max") : null;
            if (_v != null) query.add(new String[]{"faceit_csgo_lvl_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rust_deaths_min") : null;
            if (_v != null) query.add(new String[]{"rust_deaths_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rust_deaths_max") : null;
            if (_v != null) query.add(new String[]{"rust_deaths_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rust_kills_min") : null;
            if (_v != null) query.add(new String[]{"rust_kills_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rust_kills_max") : null;
            if (_v != null) query.add(new String[]{"rust_kills_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_last_match_date") : null;
            if (_v != null) query.add(new String[]{"d2_last_match_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("d2_last_match_date_period") : null;
            if (_v != null) query.add(new String[]{"d2_last_match_date_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cards_min") : null;
            if (_v != null) query.add(new String[]{"cards_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cards_max") : null;
            if (_v != null) query.add(new String[]{"cards_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cards_games_min") : null;
            if (_v != null) query.add(new String[]{"cards_games_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cards_games_max") : null;
            if (_v != null) query.add(new String[]{"cards_games_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("skip_vac_inv") : null;
            if (_v != null) query.add(new String[]{"skip_vac_inv", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/steam",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Supercell
     * <p>{@code GET /supercell}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categorySupercell(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("eg") : null;
            if (_v != null) query.add(new String[]{"eg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_level_min") : null;
            if (_v != null) query.add(new String[]{"brawl_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_level_max") : null;
            if (_v != null) query.add(new String[]{"brawl_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_cup_min") : null;
            if (_v != null) query.add(new String[]{"brawl_cup_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_cup_max") : null;
            if (_v != null) query.add(new String[]{"brawl_cup_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_wins_min") : null;
            if (_v != null) query.add(new String[]{"brawl_wins_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_wins_max") : null;
            if (_v != null) query.add(new String[]{"brawl_wins_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawl_pass") : null;
            if (_v != null) query.add(new String[]{"brawl_pass", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawler") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"brawler[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("brawlers_min") : null;
            if (_v != null) query.add(new String[]{"brawlers_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("brawlers_max") : null;
            if (_v != null) query.add(new String[]{"brawlers_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("legendary_brawlers_min") : null;
            if (_v != null) query.add(new String[]{"legendary_brawlers_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("legendary_brawlers_max") : null;
            if (_v != null) query.add(new String[]{"legendary_brawlers_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_level_min") : null;
            if (_v != null) query.add(new String[]{"royale_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_level_max") : null;
            if (_v != null) query.add(new String[]{"royale_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_cup_min") : null;
            if (_v != null) query.add(new String[]{"royale_cup_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_cup_max") : null;
            if (_v != null) query.add(new String[]{"royale_cup_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_wins_min") : null;
            if (_v != null) query.add(new String[]{"royale_wins_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_wins_max") : null;
            if (_v != null) query.add(new String[]{"royale_wins_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("king_level_min") : null;
            if (_v != null) query.add(new String[]{"king_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("king_level_max") : null;
            if (_v != null) query.add(new String[]{"king_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("royale_pass") : null;
            if (_v != null) query.add(new String[]{"royale_pass", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_level_min") : null;
            if (_v != null) query.add(new String[]{"clash_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_level_max") : null;
            if (_v != null) query.add(new String[]{"clash_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_cup_min") : null;
            if (_v != null) query.add(new String[]{"clash_cup_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_cup_max") : null;
            if (_v != null) query.add(new String[]{"clash_cup_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_wins_min") : null;
            if (_v != null) query.add(new String[]{"clash_wins_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_wins_max") : null;
            if (_v != null) query.add(new String[]{"clash_wins_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clash_pass") : null;
            if (_v != null) query.add(new String[]{"clash_pass", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_heroes_level_min") : null;
            if (_v != null) query.add(new String[]{"total_heroes_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_heroes_level_max") : null;
            if (_v != null) query.add(new String[]{"total_heroes_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_troops_level_min") : null;
            if (_v != null) query.add(new String[]{"total_troops_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_troops_level_max") : null;
            if (_v != null) query.add(new String[]{"total_troops_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_spells_level_min") : null;
            if (_v != null) query.add(new String[]{"total_spells_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_spells_level_max") : null;
            if (_v != null) query.add(new String[]{"total_spells_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_builder_heroes_level_min") : null;
            if (_v != null) query.add(new String[]{"total_builder_heroes_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_builder_heroes_level_max") : null;
            if (_v != null) query.add(new String[]{"total_builder_heroes_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_builder_troops_level_min") : null;
            if (_v != null) query.add(new String[]{"total_builder_troops_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_builder_troops_level_max") : null;
            if (_v != null) query.add(new String[]{"total_builder_troops_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("town_hall_level_min") : null;
            if (_v != null) query.add(new String[]{"town_hall_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("town_hall_level_max") : null;
            if (_v != null) query.add(new String[]{"town_hall_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("builder_hall_level_min") : null;
            if (_v != null) query.add(new String[]{"builder_hall_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("builder_hall_level_max") : null;
            if (_v != null) query.add(new String[]{"builder_hall_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("builder_hall_cup_min") : null;
            if (_v != null) query.add(new String[]{"builder_hall_cup_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("builder_hall_cup_max") : null;
            if (_v != null) query.add(new String[]{"builder_hall_cup_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("creation_year_min") : null;
            if (_v != null) query.add(new String[]{"creation_year_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("creation_year_max") : null;
            if (_v != null) query.add(new String[]{"creation_year_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/supercell",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Telegram
     * <p>{@code GET /telegram}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryTelegram(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("spam") : null;
            if (_v != null) query.add(new String[]{"spam", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("password") : null;
            if (_v != null) query.add(new String[]{"password", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium") : null;
            if (_v != null) query.add(new String[]{"premium", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration") : null;
            if (_v != null) query.add(new String[]{"premium_expiration", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration_period") : null;
            if (_v != null) query.add(new String[]{"premium_expiration_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_channels") : null;
            if (_v != null) query.add(new String[]{"min_channels", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_channels") : null;
            if (_v != null) query.add(new String[]{"max_channels", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_chats") : null;
            if (_v != null) query.add(new String[]{"min_chats", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_chats") : null;
            if (_v != null) query.add(new String[]{"max_chats", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_conversations") : null;
            if (_v != null) query.add(new String[]{"min_conversations", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_conversations") : null;
            if (_v != null) query.add(new String[]{"max_conversations", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_admin") : null;
            if (_v != null) query.add(new String[]{"min_admin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_admin") : null;
            if (_v != null) query.add(new String[]{"max_admin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_admin_sub") : null;
            if (_v != null) query.add(new String[]{"min_admin_sub", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_admin_sub") : null;
            if (_v != null) query.add(new String[]{"max_admin_sub", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dig_min") : null;
            if (_v != null) query.add(new String[]{"dig_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dig_max") : null;
            if (_v != null) query.add(new String[]{"dig_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_contacts") : null;
            if (_v != null) query.add(new String[]{"min_contacts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_contacts") : null;
            if (_v != null) query.add(new String[]{"max_contacts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_stars") : null;
            if (_v != null) query.add(new String[]{"min_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_stars") : null;
            if (_v != null) query.add(new String[]{"max_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("birthday") : null;
            if (_v != null) query.add(new String[]{"birthday", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("birthday_period") : null;
            if (_v != null) query.add(new String[]{"birthday_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("birthday_after") : null;
            if (_v != null) query.add(new String[]{"birthday_after", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("birthday_after_period") : null;
            if (_v != null) query.add(new String[]{"birthday_after_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_id") : null;
            if (_v != null) query.add(new String[]{"min_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_id") : null;
            if (_v != null) query.add(new String[]{"max_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("allow_geo_spamblock") : null;
            if (_v != null) query.add(new String[]{"allow_geo_spamblock", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_gifts") : null;
            if (_v != null) query.add(new String[]{"min_gifts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_gifts") : null;
            if (_v != null) query.add(new String[]{"max_gifts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_nft_gifts") : null;
            if (_v != null) query.add(new String[]{"min_nft_gifts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_nft_gifts") : null;
            if (_v != null) query.add(new String[]{"max_nft_gifts", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_gifts_stars") : null;
            if (_v != null) query.add(new String[]{"min_gifts_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_gifts_stars") : null;
            if (_v != null) query.add(new String[]{"max_gifts_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_gifts_convert_stars") : null;
            if (_v != null) query.add(new String[]{"min_gifts_convert_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_gifts_convert_stars") : null;
            if (_v != null) query.add(new String[]{"max_gifts_convert_stars", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("dc_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"dc_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_dc_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_dc_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_bots") : null;
            if (_v != null) query.add(new String[]{"min_bots", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_bots") : null;
            if (_v != null) query.add(new String[]{"max_bots", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("min_bot_active_users") : null;
            if (_v != null) query.add(new String[]{"min_bot_active_users", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("max_bot_active_users") : null;
            if (_v != null) query.add(new String[]{"max_bot_active_users", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/telegram",
            query,
            null,
            JsonNode.class);
    }

    /**
     * TikTok
     * <p>{@code GET /tiktok}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryTikTok(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_min") : null;
            if (_v != null) query.add(new String[]{"followers_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("followers_max") : null;
            if (_v != null) query.add(new String[]{"followers_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("post_min") : null;
            if (_v != null) query.add(new String[]{"post_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("post_max") : null;
            if (_v != null) query.add(new String[]{"post_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("like_min") : null;
            if (_v != null) query.add(new String[]{"like_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("like_max") : null;
            if (_v != null) query.add(new String[]{"like_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("coins_min") : null;
            if (_v != null) query.add(new String[]{"coins_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("coins_max") : null;
            if (_v != null) query.add(new String[]{"coins_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("cookie_login") : null;
            if (_v != null) query.add(new String[]{"cookie_login", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("verified") : null;
            if (_v != null) query.add(new String[]{"verified", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/tiktok",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Uplay
     * <p>{@code GET /uplay}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryUplay(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("game") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"game[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmin") : null;
            if (_v != null) query.add(new String[]{"gmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gmax") : null;
            if (_v != null) query.add(new String[]{"gmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription") : null;
            if (_v != null) query.add(new String[]{"subscription", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_level_min") : null;
            if (_v != null) query.add(new String[]{"r6_level_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_level_max") : null;
            if (_v != null) query.add(new String[]{"r6_level_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_rank_min") : null;
            if (_v != null) query.add(new String[]{"r6_rank_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_rank_max") : null;
            if (_v != null) query.add(new String[]{"r6_rank_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_operators_min") : null;
            if (_v != null) query.add(new String[]{"r6_operators_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_operators_max") : null;
            if (_v != null) query.add(new String[]{"r6_operators_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_ban") : null;
            if (_v != null) query.add(new String[]{"r6_ban", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_smin") : null;
            if (_v != null) query.add(new String[]{"r6_smin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_smax") : null;
            if (_v != null) query.add(new String[]{"r6_smax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("r6_skin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"r6_skin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("r6_operator") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"r6_operator[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("xbox_connected") : null;
            if (_v != null) query.add(new String[]{"xbox_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("psn_connected") : null;
            if (_v != null) query.add(new String[]{"psn_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("steam_connected") : null;
            if (_v != null) query.add(new String[]{"steam_connected", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_min") : null;
            if (_v != null) query.add(new String[]{"balance_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("balance_max") : null;
            if (_v != null) query.add(new String[]{"balance_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("transactions") : null;
            if (_v != null) query.add(new String[]{"transactions", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg") : null;
            if (_v != null) query.add(new String[]{"reg", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("reg_period") : null;
            if (_v != null) query.add(new String[]{"reg_period", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/uplay",
            query,
            null,
            JsonNode.class);
    }

    /**
     * VPN
     * <p>{@code GET /vpn}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryVpn(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("service") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"service[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("subscription_length") : null;
            if (_v != null) query.add(new String[]{"subscription_length", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("subscription_period") : null;
            if (_v != null) query.add(new String[]{"subscription_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("autorenewal") : null;
            if (_v != null) query.add(new String[]{"autorenewal", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/vpn",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Warface
     * <p>{@code GET /warface}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryWarface(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rank_min") : null;
            if (_v != null) query.add(new String[]{"rank_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("rank_max") : null;
            if (_v != null) query.add(new String[]{"rank_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bonus_rank_min") : null;
            if (_v != null) query.add(new String[]{"bonus_rank_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("bonus_rank_max") : null;
            if (_v != null) query.add(new String[]{"bonus_rank_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("kredits_min") : null;
            if (_v != null) query.add(new String[]{"kredits_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("kredits_max") : null;
            if (_v != null) query.add(new String[]{"kredits_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_kredits_min") : null;
            if (_v != null) query.add(new String[]{"total_kredits_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("total_kredits_max") : null;
            if (_v != null) query.add(new String[]{"total_kredits_max", String.valueOf(_v)});
        }
        return client.requestSearch(
            "get",
            "/warface",
            query,
            null,
            JsonNode.class);
    }

    /**
     * World of Tanks
     * <p>{@code GET /world-of-tanks}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryWot(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("battles_min") : null;
            if (_v != null) query.add(new String[]{"battles_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("battles_max") : null;
            if (_v != null) query.add(new String[]{"battles_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gold_min") : null;
            if (_v != null) query.add(new String[]{"gold_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gold_max") : null;
            if (_v != null) query.add(new String[]{"gold_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("silver_min") : null;
            if (_v != null) query.add(new String[]{"silver_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("silver_max") : null;
            if (_v != null) query.add(new String[]{"silver_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_min") : null;
            if (_v != null) query.add(new String[]{"top_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_max") : null;
            if (_v != null) query.add(new String[]{"top_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("prem_min") : null;
            if (_v != null) query.add(new String[]{"prem_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("prem_max") : null;
            if (_v != null) query.add(new String[]{"prem_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_prem_min") : null;
            if (_v != null) query.add(new String[]{"top_prem_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_prem_max") : null;
            if (_v != null) query.add(new String[]{"top_prem_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_pmin") : null;
            if (_v != null) query.add(new String[]{"win_pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_pmax") : null;
            if (_v != null) query.add(new String[]{"win_pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tank") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tank[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("premium") : null;
            if (_v != null) query.add(new String[]{"premium", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration") : null;
            if (_v != null) query.add(new String[]{"premium_expiration", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration_period") : null;
            if (_v != null) query.add(new String[]{"premium_expiration_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan") : null;
            if (_v != null) query.add(new String[]{"clan", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_role") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"clan_role[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_clan_role") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_clan_role[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("clan_gold_min") : null;
            if (_v != null) query.add(new String[]{"clan_gold_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_gold_max") : null;
            if (_v != null) query.add(new String[]{"clan_gold_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_credits_min") : null;
            if (_v != null) query.add(new String[]{"clan_credits_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_credits_max") : null;
            if (_v != null) query.add(new String[]{"clan_credits_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_crystal_min") : null;
            if (_v != null) query.add(new String[]{"clan_crystal_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_crystal_max") : null;
            if (_v != null) query.add(new String[]{"clan_crystal_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/world-of-tanks",
            query,
            null,
            JsonNode.class);
    }

    /**
     * WoT Blitz
     * <p>{@code GET /wot-blitz}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryWotBlitz(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_public_tag_id") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_public_tag_id[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_login_data") : null;
            if (_v != null) query.add(new String[]{"email_login_data", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_provider") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_provider[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_email_provider") : null;
            if (_v != null) query.add(new String[]{"not_email_provider[]", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("parse_same_item_ids") : null;
            if (_v != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email_type") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"email_type[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("item_domain") : null;
            if (_v != null) query.add(new String[]{"item_domain", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tel") : null;
            if (_v != null) query.add(new String[]{"tel", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("daybreak") : null;
            if (_v != null) query.add(new String[]{"daybreak", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("battles_min") : null;
            if (_v != null) query.add(new String[]{"battles_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("battles_max") : null;
            if (_v != null) query.add(new String[]{"battles_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gold_min") : null;
            if (_v != null) query.add(new String[]{"gold_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("gold_max") : null;
            if (_v != null) query.add(new String[]{"gold_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("silver_min") : null;
            if (_v != null) query.add(new String[]{"silver_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("silver_max") : null;
            if (_v != null) query.add(new String[]{"silver_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_min") : null;
            if (_v != null) query.add(new String[]{"top_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_max") : null;
            if (_v != null) query.add(new String[]{"top_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("prem_min") : null;
            if (_v != null) query.add(new String[]{"prem_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("prem_max") : null;
            if (_v != null) query.add(new String[]{"prem_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_prem_min") : null;
            if (_v != null) query.add(new String[]{"top_prem_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("top_prem_max") : null;
            if (_v != null) query.add(new String[]{"top_prem_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_pmin") : null;
            if (_v != null) query.add(new String[]{"win_pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("win_pmax") : null;
            if (_v != null) query.add(new String[]{"win_pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("tank") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"tank[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_region") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_region[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("premium") : null;
            if (_v != null) query.add(new String[]{"premium", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration") : null;
            if (_v != null) query.add(new String[]{"premium_expiration", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("premium_expiration_period") : null;
            if (_v != null) query.add(new String[]{"premium_expiration_period", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan") : null;
            if (_v != null) query.add(new String[]{"clan", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_role") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"clan_role[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_clan_role") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_clan_role[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("clan_gold_min") : null;
            if (_v != null) query.add(new String[]{"clan_gold_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_gold_max") : null;
            if (_v != null) query.add(new String[]{"clan_gold_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_credits_min") : null;
            if (_v != null) query.add(new String[]{"clan_credits_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_credits_max") : null;
            if (_v != null) query.add(new String[]{"clan_credits_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_crystal_min") : null;
            if (_v != null) query.add(new String[]{"clan_crystal_min", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("clan_crystal_max") : null;
            if (_v != null) query.add(new String[]{"clan_crystal_max", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"country[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_country") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_country[]", String.valueOf(item)});
                }
            }
        }
        return client.requestSearch(
            "get",
            "/wot-blitz",
            query,
            null,
            JsonNode.class);
    }

    // ── Categories ──

    /**
     * Get Category Games
     * <p>{@code GET /{categoryName}/games}</p>
     * @param categoryName Category name.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryGames(String categoryName) throws LolzteamException {
        return client.request(
            "get",
            "/" + categoryName + "/games",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Categories
     * <p>{@code GET /category}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryList(Boolean topQueries) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (topQueries != null) query.add(new String[]{"top_queries", String.valueOf(topQueries)});
        return client.request(
            "get",
            "/category",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Category Search Params
     * <p>{@code GET /{categoryName}/params}</p>
     * @param categoryName Category name.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode categoryParams(String categoryName) throws LolzteamException {
        return client.request(
            "get",
            "/" + categoryName + "/params",
            null,
            null,
            JsonNode.class);
    }

    // ── Custom Discounts ──

    /**
     * Create Custom Discount
     * <p>{@code POST /custom-discounts}</p>
     * @param userId User ID.
     * @param categoryId
     * @param discountPercent Discount percent to apply.
     * @param minPrice Minimum accounts price for which the discount applies.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode customDiscountsCreate(Long userId, Object categoryId, Double discountPercent, Double minPrice, Double maxPrice, Object currency) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("user_id", ApiClient.getMapper().valueToTree(userId));
        bodyNode.set("category_id", ApiClient.getMapper().valueToTree(categoryId));
        bodyNode.set("discount_percent", ApiClient.getMapper().valueToTree(discountPercent));
        bodyNode.set("min_price", ApiClient.getMapper().valueToTree(minPrice));
        if (maxPrice != null) bodyNode.set("max_price", ApiClient.getMapper().valueToTree(maxPrice));
        if (currency != null) bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/custom-discounts",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode customDiscountsEdit(Long discountId, Double discountPercent, Double minPrice, Double maxPrice) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("discount_id", ApiClient.getMapper().valueToTree(discountId));
        if (discountPercent != null) bodyNode.set("discount_percent", ApiClient.getMapper().valueToTree(discountPercent));
        if (minPrice != null) bodyNode.set("min_price", ApiClient.getMapper().valueToTree(minPrice));
        if (maxPrice != null) bodyNode.set("max_price", ApiClient.getMapper().valueToTree(maxPrice));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "put",
            "/custom-discounts",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Custom Discounts
     * <p>{@code GET /custom-discounts}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode customDiscountsGet() throws LolzteamException {
        return client.request(
            "get",
            "/custom-discounts",
            null,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("domain", ApiClient.getMapper().valueToTree(domain));
        bodyNode.set("imap_server", ApiClient.getMapper().valueToTree(imapServer));
        bodyNode.set("port", ApiClient.getMapper().valueToTree(port));
        bodyNode.set("secure", ApiClient.getMapper().valueToTree(secure));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listDownload(String type, java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("format") : null;
            if (_v != null) query.add(new String[]{"format", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("custom_format") : null;
            if (_v != null) query.add(new String[]{"custom_format", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("category_id") : null;
            if (_v != null) query.add(new String[]{"category_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show") : null;
            if (_v != null) query.add(new String[]{"show", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_reason") : null;
            if (_v != null) query.add(new String[]{"delete_reason", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("username") : null;
            if (_v != null) query.add(new String[]{"username", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("published_startDate") : null;
            if (_v != null) query.add(new String[]{"published_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("published_endDate") : null;
            if (_v != null) query.add(new String[]{"published_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_published_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_published_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("paid_startDate") : null;
            if (_v != null) query.add(new String[]{"paid_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("paid_endDate") : null;
            if (_v != null) query.add(new String[]{"paid_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_buyer_operation_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_buyer_operation_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_startDate") : null;
            if (_v != null) query.add(new String[]{"delete_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_endDate") : null;
            if (_v != null) query.add(new String[]{"delete_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_delete_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_delete_date", String.valueOf(_v)});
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listFavorites(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show") : null;
            if (_v != null) query.add(new String[]{"show", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/fave",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get All Purchased Accounts
     * <p>{@code GET /user/orders}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listOrders(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("category_id") : null;
            if (_v != null) query.add(new String[]{"category_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show") : null;
            if (_v != null) query.add(new String[]{"show", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("login") : null;
            if (_v != null) query.add(new String[]{"login", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/user/orders",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get User Items States
     * <p>{@code GET /user/item-states}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listStates(Long userId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (userId != null) query.add(new String[]{"user_id", String.valueOf(userId)});
        return client.request(
            "get",
            "/user/item-states",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get All User Accounts
     * <p>{@code GET /user/items}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listUser(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("user_id") : null;
            if (_v != null) query.add(new String[]{"user_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("category_id") : null;
            if (_v != null) query.add(new String[]{"category_id", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show") : null;
            if (_v != null) query.add(new String[]{"show", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_reason") : null;
            if (_v != null) query.add(new String[]{"delete_reason", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("login") : null;
            if (_v != null) query.add(new String[]{"login", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("username") : null;
            if (_v != null) query.add(new String[]{"username", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("published_startDate") : null;
            if (_v != null) query.add(new String[]{"published_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("published_endDate") : null;
            if (_v != null) query.add(new String[]{"published_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_published_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_published_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("paid_startDate") : null;
            if (_v != null) query.add(new String[]{"paid_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("paid_endDate") : null;
            if (_v != null) query.add(new String[]{"paid_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_buyer_operation_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_buyer_operation_date", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_startDate") : null;
            if (_v != null) query.add(new String[]{"delete_startDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("delete_endDate") : null;
            if (_v != null) query.add(new String[]{"delete_endDate", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("filter_by_delete_date") : null;
            if (_v != null) query.add(new String[]{"filter_by_delete_date", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/user/items",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get All Viewed Accounts
     * <p>{@code GET /viewed}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode listViewed(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("show") : null;
            if (_v != null) query.add(new String[]{"show", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("title") : null;
            if (_v != null) query.add(new String[]{"title", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmin") : null;
            if (_v != null) query.add(new String[]{"pmin", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("pmax") : null;
            if (_v != null) query.add(new String[]{"pmax", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("not_origin") : null;
            if (_v instanceof java.util.List) {
                for (Object item : (java.util.List<?>) _v) {
                    query.add(new String[]{"not_origin[]", String.valueOf(item)});
                }
            }
        }
        {
            Object _v = params != null ? params.get("order_by") : null;
            if (_v != null) query.add(new String[]{"order_by", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb") : null;
            if (_v != null) query.add(new String[]{"sb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("sb_by_me") : null;
            if (_v != null) query.add(new String[]{"sb_by_me", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb") : null;
            if (_v != null) query.add(new String[]{"nsb", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("nsb_by_me") : null;
            if (_v != null) query.add(new String[]{"nsb_by_me", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/viewed",
            query,
            null,
            JsonNode.class);
    }

    // ── Accounts managing ──

    /**
     * Get AI Price
     * <p>{@code GET /{item_id}/ai-price}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingAIPrice(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/ai-price",
            null,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("hour", ApiClient.getMapper().valueToTree(hour));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingAutoBuyPrice(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/auto-buy-price",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Bulk Get Accounts
     * <p>{@code POST /bulk/items}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingBulkGet(java.util.List<JsonNode> itemId, Boolean parseSameItemIds) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (itemId != null) bodyNode.set("item_id", ApiClient.getMapper().valueToTree(itemId));
        if (parseSameItemIds != null) bodyNode.set("parse_same_item_ids", ApiClient.getMapper().valueToTree(parseSameItemIds));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/bulk/items",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingChangePassword(Long itemId, Long Cancel) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (Cancel != null) bodyNode.set("_cancel", ApiClient.getMapper().valueToTree(Cancel));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/change-password",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Check Guarantee
     * <p>{@code POST /{item_id}/check-guarantee}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingCheckGuarantee(Long itemId) throws LolzteamException {
        return client.request(
            "post",
            "/" + itemId + "/check-guarantee",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingCreateClaim(Object itemId, String postBody) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("item_id", ApiClient.getMapper().valueToTree(itemId));
        bodyNode.set("post_body", ApiClient.getMapper().valueToTree(postBody));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/claims",
            null,
            body,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("i_voluntarily_and_with_full_awareness_of_my_actions_waive_any_claims_regarding_this_item", ApiClient.getMapper().valueToTree(iVoluntarilyAndWithFullAwarenessOfMyActionsWaiveAnyClaimsRegardingThisItem));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingEdit(Long itemId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("price") : null; if (_v != null) bodyNode.set("price", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("currency") : null; if (_v != null) bodyNode.set("currency", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("item_origin") : null; if (_v != null) bodyNode.set("item_origin", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_login_data") : null; if (_v != null) bodyNode.set("email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_type") : null; if (_v != null) bodyNode.set("email_type", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_discount") : null; if (_v != null) bodyNode.set("allow_ask_discount", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_id") : null; if (_v != null) bodyNode.set("proxy_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("description") : null; if (_v != null) bodyNode.set("description", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("information") : null; if (_v != null) bodyNode.set("information", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingEmailCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/email-code",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingGet(Long itemId, Boolean parseSameItemIds) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (parseSameItemIds != null) query.add(new String[]{"parse_same_item_ids", String.valueOf(parseSameItemIds)});
        return client.request(
            "get",
            "/" + itemId,
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Email Letters
     * <p>{@code GET /letters2}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingGetLetters2(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("email_password") : null;
            if (_v != null) query.add(new String[]{"email_password", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("email") : null;
            if (_v != null) query.add(new String[]{"email", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("password") : null;
            if (_v != null) query.add(new String[]{"password", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("limit") : null;
            if (_v != null) query.add(new String[]{"limit", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/letters2",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Account Image
     * <p>{@code GET /{item_id}/image}</p>
     * @param itemId Item id.
     * @param type Type of image.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingImage(Long itemId, String type) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"type", String.valueOf(type)});
        return client.request(
            "get",
            "/" + itemId + "/image",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Edit Note
     * <p>{@code POST /{item_id}/note-save}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingNote(Long itemId, String text) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (text != null) bodyNode.set("text", ApiClient.getMapper().valueToTree(text));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("tag_id", ApiClient.getMapper().valueToTree(tagId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamGetMafile(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/mafile",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamInventoryValue(Long itemId, Long appId, Object currency, Boolean ignoreCache) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (appId != null) query.add(new String[]{"app_id", String.valueOf(appId)});
        if (currency != null) query.add(new String[]{"currency", String.valueOf(currency)});
        if (ignoreCache != null) query.add(new String[]{"ignore_cache", String.valueOf(ignoreCache)});
        return client.request(
            "get",
            "/" + itemId + "/inventory-value",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Mafile Confirmation Code
     * <p>{@code GET /{item_id}/guard-code}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamMafileCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/guard-code",
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Steam HTML
     * <p>{@code GET /{item_id}/steam-preview}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamPreview(Long itemId, String type) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) query.add(new String[]{"type", String.valueOf(type)});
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamSDA(Long itemId, Long id, Long nonce) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (id != null) bodyNode.set("id", ApiClient.getMapper().valueToTree(id));
        if (nonce != null) bodyNode.set("nonce", ApiClient.getMapper().valueToTree(nonce));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamUpdateValue(Long itemId, Boolean all, Long appId, Boolean authorize) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (all != null) bodyNode.set("all", ApiClient.getMapper().valueToTree(all));
        if (appId != null) bodyNode.set("app_id", ApiClient.getMapper().valueToTree(appId));
        if (authorize != null) bodyNode.set("authorize", ApiClient.getMapper().valueToTree(authorize));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/update-inventory",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Steam Inventory Value
     * <p>{@code GET /steam-value}</p>
     * @param link Link or id of account. Can be [**https://lzt.market/{item-id}/**, **https://steamcommunity.com/id/{steam-name}**, **https://steamcommunity.com/profiles/{steam-id}**, **{steam-id}**].
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingSteamValue(String link, Long appId, Object currency, Boolean ignoreCache) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        query.add(new String[]{"link", String.valueOf(link)});
        if (appId != null) query.add(new String[]{"app_id", String.valueOf(appId)});
        if (currency != null) query.add(new String[]{"currency", String.valueOf(currency)});
        if (ignoreCache != null) query.add(new String[]{"ignore_cache", String.valueOf(ignoreCache)});
        return client.request(
            "get",
            "/steam-value",
            query,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("tag_id", ApiClient.getMapper().valueToTree(tagId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingTelegramCode(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/telegram-login-code",
            null,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode managingTempEmailPassword(Long itemId) throws LolzteamException {
        return client.request(
            "get",
            "/" + itemId + "/temp-email-password",
            null,
            null,
            JsonNode.class);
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
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("username", ApiClient.getMapper().valueToTree(username));
        bodyNode.set("secret_answer", ApiClient.getMapper().valueToTree(secretAnswer));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
            "/" + itemId,
            null,
            null,
            JsonNode.class);
    }

    /**
     * Get Claims
     * <p>{@code GET /claims}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profileClaims(String type, String claimState) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (type != null) query.add(new String[]{"type", String.valueOf(type)});
        if (claimState != null) query.add(new String[]{"claim_state", String.valueOf(claimState)});
        return client.request(
            "get",
            "/claims",
            query,
            null,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsInvoiceCreate(Object currency, Double amount, String paymentId, String comment, String urlSuccess, Long merchantId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        bodyNode.set("amount", ApiClient.getMapper().valueToTree(amount));
        bodyNode.set("payment_id", ApiClient.getMapper().valueToTree(paymentId));
        bodyNode.set("comment", ApiClient.getMapper().valueToTree(comment));
        bodyNode.set("url_success", ApiClient.getMapper().valueToTree(urlSuccess));
        { Object _v = params != null ? params.get("url_callback") : null; if (_v != null) bodyNode.set("url_callback", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("merchant_id", ApiClient.getMapper().valueToTree(merchantId));
        { Object _v = params != null ? params.get("required_telegram_id") : null; if (_v != null) bodyNode.set("required_telegram_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("required_telegram_username") : null; if (_v != null) bodyNode.set("required_telegram_username", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("lifetime") : null; if (_v != null) bodyNode.set("lifetime", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("additional_data") : null; if (_v != null) bodyNode.set("additional_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("is_test") : null; if (_v != null) bodyNode.set("is_test", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/invoice",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Get Invoice
     * <p>{@code GET /invoice}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsInvoiceGet(Long invoiceId, String paymentId) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        if (invoiceId != null) query.add(new String[]{"invoice_id", String.valueOf(invoiceId)});
        if (paymentId != null) query.add(new String[]{"payment_id", String.valueOf(paymentId)});
        return client.request(
            "get",
            "/invoice",
            query,
            null,
            JsonNode.class);
    }

    /**
     * Get Invoice List
     * <p>{@code GET /invoice/list}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode paymentsInvoiceList(java.util.Map<String, Object> params) throws LolzteamException {
        List<String[]> query = new ArrayList<>();
        {
            Object _v = params != null ? params.get("page") : null;
            if (_v != null) query.add(new String[]{"page", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("currency") : null;
            if (_v != null) query.add(new String[]{"currency", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("status") : null;
            if (_v != null) query.add(new String[]{"status", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("amount") : null;
            if (_v != null) query.add(new String[]{"amount", String.valueOf(_v)});
        }
        {
            Object _v = params != null ? params.get("merchant_id") : null;
            if (_v != null) query.add(new String[]{"merchant_id", String.valueOf(_v)});
        }
        return client.request(
            "get",
            "/invoice/list",
            query,
            null,
            JsonNode.class);
    }

    // ── Profile ──

    /**
     * Edit Market Settings
     * <p>{@code PUT /me}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profileEdit(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("user") : null; if (_v != null) bodyNode.set("user", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("option") : null; if (_v != null) bodyNode.set("option", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_accept_accounts") : null; if (_v != null) bodyNode.set("allow_accept_accounts", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_api_id") : null; if (_v != null) bodyNode.set("telegram_api_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_api_hash") : null; if (_v != null) bodyNode.set("telegram_api_hash", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_device_model") : null; if (_v != null) bodyNode.set("telegram_device_model", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_system_version") : null; if (_v != null) bodyNode.set("telegram_system_version", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_app_version") : null; if (_v != null) bodyNode.set("telegram_app_version", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_lang_pack") : null; if (_v != null) bodyNode.set("telegram_lang_pack", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_lang_code") : null; if (_v != null) bodyNode.set("telegram_lang_code", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("telegram_system_lang_code") : null; if (_v != null) bodyNode.set("telegram_system_lang_code", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("clear_telegram_client") : null; if (_v != null) bodyNode.set("clear_telegram_client", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode profileGet(java.util.List<String> fieldsInclude) throws LolzteamException {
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
            JsonNode.class);
    }

    // ── Proxy ──

    /**
     * Add Proxy
     * <p>{@code POST /proxy}</p>
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode proxyAdd(java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("proxy_ip") : null; if (_v != null) bodyNode.set("proxy_ip", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_port") : null; if (_v != null) bodyNode.set("proxy_port", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_user") : null; if (_v != null) bodyNode.set("proxy_user", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_pass") : null; if (_v != null) bodyNode.set("proxy_pass", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_row") : null; if (_v != null) bodyNode.set("proxy_row", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode proxyGet() throws LolzteamException {
        return client.request(
            "get",
            "/proxy",
            null,
            null,
            JsonNode.class);
    }

    // ── Account publishing ──

    /**
     * Add Account
     * <p>{@code POST /item/add}</p>
     * @param price Current price of account in your currency.
     * @param categoryId Accounts category.
     * @param currency
     * @param itemOrigin Account origin. Where did you get it from.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingAdd(Double price, Long categoryId, Object currency, String itemOrigin, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("price", ApiClient.getMapper().valueToTree(price));
        bodyNode.set("category_id", ApiClient.getMapper().valueToTree(categoryId));
        bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        bodyNode.set("item_origin", ApiClient.getMapper().valueToTree(itemOrigin));
        { Object _v = params != null ? params.get("extended_guarantee") : null; if (_v != null) bodyNode.set("extended_guarantee", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("description") : null; if (_v != null) bodyNode.set("description", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("information") : null; if (_v != null) bodyNode.set("information", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("forceTempEmail") : null; if (_v != null) bodyNode.set("forceTempEmail", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("resell_item_id") : null; if (_v != null) bodyNode.set("resell_item_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("has_email_login_data") : null; if (_v != null) bodyNode.set("has_email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_login_data") : null; if (_v != null) bodyNode.set("email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_type") : null; if (_v != null) bodyNode.set("email_type", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_discount") : null; if (_v != null) bodyNode.set("allow_ask_discount", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_id") : null; if (_v != null) bodyNode.set("proxy_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("random_proxy") : null; if (_v != null) bodyNode.set("random_proxy", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/item/add",
            null,
            body,
            JsonNode.class);
    }

    /**
     * Check Account Details
     * <p>{@code POST /{item_id}/goods/check}</p>
     * @param itemId Item id.
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingCheck(Long itemId, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("resell_item_id") : null; if (_v != null) bodyNode.set("resell_item_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("random_proxy") : null; if (_v != null) bodyNode.set("random_proxy", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("login") : null; if (_v != null) bodyNode.set("login", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("password") : null; if (_v != null) bodyNode.set("password", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("login_password") : null; if (_v != null) bodyNode.set("login_password", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("has_email_login_data") : null; if (_v != null) bodyNode.set("has_email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_login_data") : null; if (_v != null) bodyNode.set("email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_type") : null; if (_v != null) bodyNode.set("email_type", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("extra") : null; if (_v != null) bodyNode.set("extra", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingExternal(Long itemId, String type, String login, String emailLoginData, String cookies) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("type", ApiClient.getMapper().valueToTree(type));
        if (login != null) bodyNode.set("login", ApiClient.getMapper().valueToTree(login));
        if (emailLoginData != null) bodyNode.set("email_login_data", ApiClient.getMapper().valueToTree(emailLoginData));
        if (cookies != null) bodyNode.set("cookies", ApiClient.getMapper().valueToTree(cookies));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode publishingFastSell(Double price, Long categoryId, Object currency, String itemOrigin, java.util.Map<String, Object> params) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        { Object _v = params != null ? params.get("title") : null; if (_v != null) bodyNode.set("title", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("title_en") : null; if (_v != null) bodyNode.set("title_en", ApiClient.getMapper().valueToTree(_v)); }
        bodyNode.set("price", ApiClient.getMapper().valueToTree(price));
        bodyNode.set("category_id", ApiClient.getMapper().valueToTree(categoryId));
        bodyNode.set("currency", ApiClient.getMapper().valueToTree(currency));
        bodyNode.set("item_origin", ApiClient.getMapper().valueToTree(itemOrigin));
        { Object _v = params != null ? params.get("extended_guarantee") : null; if (_v != null) bodyNode.set("extended_guarantee", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("allow_ask_discount") : null; if (_v != null) bodyNode.set("allow_ask_discount", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("proxy_id") : null; if (_v != null) bodyNode.set("proxy_id", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("random_proxy") : null; if (_v != null) bodyNode.set("random_proxy", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("description") : null; if (_v != null) bodyNode.set("description", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("information") : null; if (_v != null) bodyNode.set("information", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("login") : null; if (_v != null) bodyNode.set("login", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("password") : null; if (_v != null) bodyNode.set("password", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("login_password") : null; if (_v != null) bodyNode.set("login_password", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("has_email_login_data") : null; if (_v != null) bodyNode.set("has_email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_login_data") : null; if (_v != null) bodyNode.set("email_login_data", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("email_type") : null; if (_v != null) bodyNode.set("email_type", ApiClient.getMapper().valueToTree(_v)); }
        { Object _v = params != null ? params.get("extra") : null; if (_v != null) bodyNode.set("extra", ApiClient.getMapper().valueToTree(_v)); }
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/item/fast-sell",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingConfirm(Long itemId, Long price, Long balanceId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (price != null) bodyNode.set("price", ApiClient.getMapper().valueToTree(price));
        if (balanceId != null) bodyNode.set("balance_id", ApiClient.getMapper().valueToTree(balanceId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/confirm-buy",
            null,
            body,
            JsonNode.class);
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingDiscountRequest(Long itemId, Double discountPrice, String message) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        bodyNode.set("discount_price", ApiClient.getMapper().valueToTree(discountPrice));
        if (message != null) bodyNode.set("message", ApiClient.getMapper().valueToTree(message));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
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
     * @return API response as JsonNode
     * @throws LolzteamException on API errors
     */
    public JsonNode purchasingFastBuy(Long itemId, Double price, Long balanceId) throws LolzteamException {
        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();
        if (price != null) bodyNode.set("price", ApiClient.getMapper().valueToTree(price));
        if (balanceId != null) bodyNode.set("balance_id", ApiClient.getMapper().valueToTree(balanceId));
        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse("application/json"));
        return client.request(
            "post",
            "/" + itemId + "/fast-buy",
            null,
            body,
            JsonNode.class);
    }
}

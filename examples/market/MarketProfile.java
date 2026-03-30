package examples.market;

// java examples/market/MarketProfile.java YOUR_TOKEN
//
// Профиль, баланс, история, корзина, избранное и т.д.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class MarketProfile {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- profile ---");
        try {
            JsonNode resp = client.market().profileGet(null);
            JsonNode user = resp.path("user");
            System.out.println(user.path("username").asText() + " (id: " + user.path("user_id").asLong() + ")");
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- payments ---");
        try {
            JsonNode resp = client.market().paymentsHistory(Map.of());
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- currency ---");
        try {
            JsonNode resp = client.market().paymentsCurrency();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- balance ---");
        try {
            JsonNode resp = client.market().paymentsBalanceList();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- favorites ---");
        try {
            JsonNode resp = client.market().listFavorites(Map.of());
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- orders ---");
        try {
            JsonNode resp = client.market().listOrders(Map.of());
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- my items ---");
        try {
            JsonNode resp = client.market().listUser(Map.of());
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- viewed ---");
        try {
            JsonNode resp = client.market().listViewed(Map.of());
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- cart ---");
        try {
            JsonNode resp = client.market().cartGet(Map.of());
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- states ---");
        try {
            JsonNode resp = client.market().listStates(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- proxy ---");
        try {
            JsonNode resp = client.market().proxyGet();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- payout services ---");
        try {
            JsonNode resp = client.market().paymentsPayoutServices();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- discounts ---");
        try {
            JsonNode resp = client.market().customDiscountsGet();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- auto-payments ---");
        try {
            JsonNode resp = client.market().autoPaymentsList();
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

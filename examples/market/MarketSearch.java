package examples.market;

// java examples/market/MarketSearch.java YOUR_TOKEN
//
// Поиск аккаунтов на маркете с фильтрами.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class MarketSearch {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        // Steam аккаунты с фильтром по цене
        System.out.println("--- steam: 10-50 RUB ---");
        try {
            JsonNode resp = client.market().categorySteam(Map.of(
                "pmin", 10, "pmax", 50, "page", 1
            ));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Telegram аккаунты
        System.out.println("\n--- telegram: page 1 ---");
        try {
            JsonNode resp = client.market().categoryTelegram(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Discord аккаунты с фильтром по цене
        System.out.println("\n--- discord: 5-100 RUB ---");
        try {
            JsonNode resp = client.market().categoryDiscord(Map.of(
                "pmin", 5, "pmax", 100, "page", 1
            ));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // VPN аккаунты
        System.out.println("\n--- vpn ---");
        try {
            JsonNode resp = client.market().categoryVpn(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // ChatGPT аккаунты
        System.out.println("\n--- chatgpt ---");
        try {
            JsonNode resp = client.market().categoryChatGPT(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Параметры категории (какие фильтры доступны)
        System.out.println("\n--- steam category params ---");
        try {
            JsonNode resp = client.market().categoryParams("steam");
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Поиск по всем категориям
        System.out.println("\n--- all categories: page 1 ---");
        try {
            JsonNode resp = client.market().categoryAll(Map.of("page", 1));
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

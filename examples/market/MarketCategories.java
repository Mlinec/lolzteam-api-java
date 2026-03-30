package examples.market;

// java examples/market/MarketCategories.java YOUR_TOKEN
//
// Категории маркета, поиск по платформам, параметры.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class MarketCategories {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- categories ---");
        try {
            JsonNode resp = client.market().categoryList(null);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- all items (page 1) ---");
        try {
            JsonNode resp = client.market().categoryAll(Map.of("page", 1));
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- steam ---");
        try {
            JsonNode resp = client.market().categorySteam(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- fortnite ---");
        try {
            JsonNode resp = client.market().categoryFortnite(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- telegram ---");
        try {
            JsonNode resp = client.market().categoryTelegram(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- discord ---");
        try {
            JsonNode resp = client.market().categoryDiscord(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- riot ---");
        try {
            JsonNode resp = client.market().categoryRiot(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- minecraft ---");
        try {
            JsonNode resp = client.market().categoryMinecraft(Map.of("page", 1));
            System.out.println("total: " + resp.path("totalItems").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- steam params ---");
        try {
            JsonNode resp = client.market().categoryParams("steam");
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- steam games ---");
        try {
            JsonNode resp = client.market().categoryGames("steam");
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

        System.out.println("\ndone");
    }
}

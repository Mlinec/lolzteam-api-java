package examples.market;

// java examples/market/Arbitrage.java YOUR_TOKEN
//
// Споры и продажи на маркете.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class Arbitrage {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- мои споры (как покупатель) ---");
        try {
            JsonNode resp = client.market().listOrders(Map.of("show", "paid"));
            JsonNode items = resp.path("items");
            System.out.println(items.size() + " оплаченных заказов");
            for (int i = 0; i < Math.min(5, items.size()); i++) {
                JsonNode item = items.get(i);
                long itemId = item.path("item_id").asLong(0);
                String title = item.path("title").asText("N/A");
                long price = item.path("price").asLong(0);
                System.out.printf("  [%d] %s - %d руб%n", itemId, title, price);
            }
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- мои продажи (как продавец) ---");
        try {
            JsonNode resp = client.market().listUser(Map.of("show", "paid"));
            JsonNode items = resp.path("items");
            System.out.println(items.size() + " проданных аккаунтов");
            for (int i = 0; i < Math.min(5, items.size()); i++) {
                JsonNode item = items.get(i);
                long itemId = item.path("item_id").asLong(0);
                String title = item.path("title").asText("N/A");
                long price = item.path("price").asLong(0);
                System.out.printf("  [%d] %s - %d руб%n", itemId, title, price);
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\nНОТА: создание спора не выполнено (используй managingCreateClaim для создания)");
        System.out.println("done");
    }
}

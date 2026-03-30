package examples.market;

// java examples/market/MarketItem.java YOUR_TOKEN ITEM_ID
//
// Работа с конкретным аккаунтом на маркете.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;

public class MarketItem {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        long itemId = Long.parseLong(args[1]);
        LolzteamClient client = LolzteamClient.create(token);

        // Получить информацию об аккаунте
        System.out.println("--- item #" + itemId + " ---");
        try {
            JsonNode resp = client.market().managingGet(itemId, null);
            JsonNode item = resp.path("item");
            System.out.println("title: " + item.path("title").asText());
            System.out.println("price: " + item.path("price").asLong());
            System.out.println("category: " + item.path("category_id").asLong());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // AI-оценка цены
        System.out.println("\n--- AI price ---");
        try {
            JsonNode resp = client.market().managingAIPrice(itemId);
            System.out.println("ai price: " + resp.path("price").asLong());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        // Проверить гарантию
        System.out.println("\n--- guarantee check ---");
        try {
            JsonNode resp = client.market().managingCheckGuarantee(itemId);
            System.out.println(resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("  skip: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

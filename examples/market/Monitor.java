package examples.market;

// java examples/market/Monitor.java YOUR_TOKEN
//
// Мониторинг новых лотов по фильтрам (цена, категория).

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Monitor {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        Set<Long> seenIds = new HashSet<>();

        System.out.println("🔍 Мониторинг Steam аккаунтов (цена 10-100 руб)...\n");

        while (true) {
            try {
                JsonNode resp = client.market().categorySteam(Map.of(
                    "pmin", 10,
                    "pmax", 100,
                    "order_by", "date_add",
                    "page", 1
                ));

                JsonNode items = resp.path("items");
                for (int i = 0; i < Math.min(20, items.size()); i++) {
                    JsonNode item = items.get(i);
                    long itemId = item.path("item_id").asLong(0);
                    String title = item.path("title").asText("N/A");
                    long price = item.path("price").asLong(0);

                    if (!seenIds.contains(itemId)) {
                        seenIds.add(itemId);
                        System.out.printf("🆕 [%d] %s - %d руб | https://lzt.market/%d%n",
                            itemId, title, price, itemId);
                    }
                }
            } catch (Exception e) {
                System.err.println("⚠️  err: " + e.getMessage());
            }

            Thread.sleep(30_000); // 30 секунд
        }
    }
}

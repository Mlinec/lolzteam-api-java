package examples.market;

// java examples/market/Orders.java YOUR_TOKEN
//
// Мои заказы и список категорий.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Iterator;
import java.util.Map;

public class Orders {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- мои заказы ---");
        try {
            JsonNode resp = client.market().listOrders(Map.of("show", "active"));
            JsonNode items = resp.path("items");
            System.out.println(items.size() + " заказов");
            for (int i = 0; i < Math.min(10, items.size()); i++) {
                JsonNode item = items.get(i);
                long itemId = item.path("item_id").asLong(0);
                String title = item.path("title").asText("N/A");
                long price = item.path("price").asLong(0);
                String state = item.path("item_state").asText("N/A");
                System.out.printf("  [%d] %s - %d руб (статус: %s)%n", itemId, title, price, state);
            }
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- список категорий для заказов ---");
        try {
            JsonNode resp = client.market().categoryList(null);
            JsonNode categories = resp.path("categories");
            if (categories.isArray()) {
                System.out.println(categories.size() + " категорий");
                for (int i = 0; i < Math.min(5, categories.size()); i++) {
                    JsonNode cat = categories.get(i);
                    long catId = cat.path("category_id").asLong(0);
                    String name = cat.path("category_name").asText("N/A");
                    System.out.printf("  [%d] %s%n", catId, name);
                }
            } else {
                // fallback: object keyed by ID
                JsonNode category = resp.path("category");
                if (category.isObject()) {
                    System.out.println(category.size() + " категорий");
                    Iterator<String> fieldNames = category.fieldNames();
                    int count = 0;
                    while (fieldNames.hasNext() && count < 5) {
                        String id = fieldNames.next();
                        JsonNode cat = category.get(id);
                        String name = cat.path("category_name").asText("N/A");
                        System.out.printf("  [%s] %s%n", id, name);
                        count++;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\nНОТА: создание заказа не выполнено (используй publishingAdd для создания)");
        System.out.println("done");
    }
}

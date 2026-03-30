package examples.market;

// java examples/market/BatchOperations.java YOUR_TOKEN
//
// Пакетные операции (массовый bump, статистика по лотам).

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class BatchOperations {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("📦 Пакетные операции\n");

        System.out.println("--- получение своих лотов ---");
        JsonNode items;
        try {
            JsonNode resp = client.market().listUser(Map.of("show", "active"));
            items = resp.path("items");
            System.out.println(items.size() + " активных лотов\n");
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
            return;
        }

        if (items.size() == 0) {
            System.out.println("Нет активных лотов для операций");
            return;
        }

        // Массовый bump (поднятие лотов)
        System.out.println("--- массовый bump ---");
        int bumped = 0;
        int skipped = 0;

        for (int i = 0; i < Math.min(5, items.size()); i++) {
            JsonNode item = items.get(i);
            long itemId = item.path("item_id").asLong(0);
            String title = item.path("title").asText("N/A");
            try {
                client.market().managingBump(itemId);
                System.out.printf("✅ [%d] %s - поднят%n", itemId, title);
                bumped++;
            } catch (Exception e) {
                System.out.printf("⏭️  [%d] %s - пропущен: %s%n", itemId, title, e.getMessage());
                skipped++;
            }
        }

        System.out.printf("\nИтого: поднято %d, пропущено %d%n", bumped, skipped);

        // Статистика по лотам
        System.out.println("\n--- статистика ---");
        long totalPrice = 0;
        long totalViews = 0;
        for (int i = 0; i < Math.min(10, items.size()); i++) {
            JsonNode item = items.get(i);
            totalPrice += item.path("price").asLong(0);
            totalViews += item.path("view_count").asLong(0);
        }
        System.out.println("Общая стоимость первых 10 лотов: " + totalPrice + " руб");
        System.out.println("Общее количество просмотров: " + totalViews);

        System.out.println("\nНОТА: массовое изменение цен не выполнено (используй managingEdit для каждого лота)");
        System.out.println("done");
    }
}

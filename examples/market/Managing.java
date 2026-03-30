package examples.market;

// java examples/market/Managing.java YOUR_TOKEN ITEM_ID
//
// Управление своим лотом на маркете.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;

public class Managing {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        long itemId = Long.parseLong(args[1]);
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- информация о лоте #" + itemId + " ---");
        try {
            JsonNode resp = client.market().managingGet(itemId, null);
            JsonNode item = resp.path("item");
            System.out.println("title: " + item.path("title").asText());
            System.out.println("price: " + item.path("price").asLong() + " руб");
            System.out.println("category: " + item.path("category_id").asLong());
            System.out.println("views: " + item.path("view_count").asLong());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
            return;
        }

        System.out.println("\n--- AI-оценка цены ---");
        try {
            JsonNode resp = client.market().managingAIPrice(itemId);
            System.out.println("рекомендуемая цена: " + resp.path("price").asLong() + " руб");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- проверка гарантии ---");
        try {
            JsonNode resp = client.market().managingCheckGuarantee(itemId);
            System.out.println("гарантия: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- добавить в избранное ---");
        try {
            JsonNode resp = client.market().managingFavorite(itemId);
            System.out.println("добавлено: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- удалить из избранного ---");
        try {
            JsonNode resp = client.market().managingUnfavorite(itemId);
            System.out.println("удалено: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- поднять лот (bump) ---");
        try {
            JsonNode resp = client.market().managingBump(itemId);
            System.out.println("поднят: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip (возможно, слишком рано): " + e.getMessage());
        }

        System.out.println("\nНОТА: изменение цены/описания не выполнено (используй managingEdit)");
        System.out.println("done");
    }
}

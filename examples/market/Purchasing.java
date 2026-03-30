package examples.market;

// java examples/market/Purchasing.java YOUR_TOKEN ITEM_ID
//
// Покупка аккаунта (только проверка, без реальной покупки).

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;

public class Purchasing {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        long itemId = Long.parseLong(args[1]);
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- информация об аккаунте #" + itemId + " ---");
        try {
            JsonNode resp = client.market().managingGet(itemId, null);
            JsonNode item = resp.path("item");
            System.out.println("title: " + item.path("title").asText());
            System.out.println("price: " + item.path("price").asLong() + " руб");
            System.out.println("seller: " + item.path("seller").asText());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
            return;
        }

        System.out.println("\n--- проверка возможности покупки ---");
        try {
            JsonNode resp = client.market().purchasingCheck(itemId);
            System.out.println("можно купить: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("нельзя купить: " + e.getMessage());
            return;
        }

        System.out.println("\n--- запрос скидки ---");
        try {
            JsonNode resp = client.market().purchasingDiscountRequest(itemId, 10.0, null);
            System.out.println("скидка запрошена: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- отмена запроса скидки ---");
        try {
            JsonNode resp = client.market().purchasingDiscountCancel(itemId);
            System.out.println("скидка отменена: " + resp.toPrettyString());
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\nНОТА: реальная покупка не выполнена (используй purchasingFastBuy для покупки)");
        System.out.println("done");
    }
}

package examples.market;

// java examples/market/MarketSearch.java YOUR_TOKEN
//
// Поиск аккаунтов на маркете с фильтрами.

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class MarketSearch {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        // Steam аккаунты с фильтром по цене
        System.out.println("--- steam: 10-50 RUB ---");
        try {
            CategorySteamResponse resp = client.market().categorySteam(
                1L, 10L, 50L, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null);
            System.out.println("items: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Telegram аккаунты
        System.out.println("\n--- telegram: page 1 ---");
        try {
            CategoryTelegramResponse resp = client.market().categoryTelegram(
                1L, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null,
                null, null);
            System.out.println("items: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Параметры категории (какие фильтры доступны)
        System.out.println("\n--- steam category params ---");
        try {
            CategoryParamsResponse resp = client.market().categoryParams("steam");
            System.out.println("params: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Список категорий
        System.out.println("\n--- category list ---");
        try {
            CategoryListResponse resp = client.market().categoryList(null);
            System.out.println("categories: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

package examples.market;

// java examples/market/MarketCategories.java YOUR_TOKEN
//
// Категории маркета, поиск по платформам, параметры.

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class MarketCategories {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- categories ---");
        try {
            CategoryListResponse resp = client.market().categoryList(null);
            System.out.println("categories: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- steam params ---");
        try {
            CategoryParamsResponse resp = client.market().categoryParams("steam");
            System.out.println("params: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- steam games ---");
        try {
            CategoryGamesResponse resp = client.market().categoryGames("steam");
            System.out.println("games: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- currency ---");
        try {
            PaymentsCurrencyResponse resp = client.market().paymentsCurrency();
            System.out.println("currency: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

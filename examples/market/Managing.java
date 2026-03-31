package examples.market;

// java examples/market/Managing.java YOUR_TOKEN ITEM_ID
//
// Управление своим лотом на маркете.

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class Managing {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        long itemId = Long.parseLong(args[1]);
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- информация о лоте #" + itemId + " ---");
        try {
            ManagingGetResponse resp = client.market().managingGet(itemId, null);
            Item item = resp.getItem();
            System.out.println("title: " + item.getTitle());
            System.out.println("price: " + item.getPrice());
            System.out.println("category: " + item.getCategoryId());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
            return;
        }

        System.out.println("\n--- AI-оценка цены ---");
        try {
            ManagingAIPriceResponse resp = client.market().managingAIPrice(itemId);
            System.out.println("ai price: " + resp);
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- проверка гарантии ---");
        try {
            ManagingCheckGuaranteeResponse resp = client.market().managingCheckGuarantee(itemId);
            System.out.println("guarantee: " + resp);
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- добавить в избранное ---");
        try {
            client.market().managingFavorite(itemId);
            System.out.println("added to favorites");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- удалить из избранного ---");
        try {
            client.market().managingUnfavorite(itemId);
            System.out.println("removed from favorites");
        } catch (Exception e) {
            System.err.println("skip: " + e.getMessage());
        }

        System.out.println("\n--- поднять лот (bump) ---");
        try {
            client.market().managingBump(itemId);
            System.out.println("bumped");
        } catch (Exception e) {
            System.err.println("skip (возможно, слишком рано): " + e.getMessage());
        }

        System.out.println("\nНОТА: изменение цены/описания не выполнено (используй managingEdit)");
        System.out.println("done");
    }
}

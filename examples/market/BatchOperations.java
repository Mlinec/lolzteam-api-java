package examples.market;

// java examples/market/BatchOperations.java YOUR_TOKEN
//
// Пакетные операции (массовый bump, статистика по лотам).

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class BatchOperations {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("📦 Пакетные операции\n");

        System.out.println("--- получение своих лотов ---");
        ItemList itemsResp;
        try {
            itemsResp = client.market().listUser(null, null, null, "active", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("items: " + itemsResp.getItems());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
            return;
        }

        // Массовый bump (поднятие лотов)
        System.out.println("--- массовый bump ---");
        System.out.println("NOTE: итерация по items и вызов managingBump(itemId) для каждого");

        System.out.println("\ndone");
    }
}

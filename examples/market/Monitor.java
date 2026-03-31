package examples.market;

// java examples/market/Monitor.java YOUR_TOKEN
//
// Мониторинг новых лотов по фильтрам (цена, категория).

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

import java.util.HashSet;
import java.util.Set;

public class Monitor {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        Set<Long> seenIds = new HashSet<>();

        System.out.println("🔍 Мониторинг Steam аккаунтов (цена 10-100 руб)...\n");

        while (true) {
            try {
                CategorySteamResponse resp = client.market().categorySteam(
                    1L, 10L, 100L, null, "date_add", null, null, null, null,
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
                    null, null, null, null, null, null, null, null, null,
                    null, null, null, null, null, null);
                System.out.println("items: " + resp.getItems());
            } catch (Exception e) {
                System.err.println("⚠️  err: " + e.getMessage());
            }

            Thread.sleep(30_000); // 30 секунд
        }
    }
}

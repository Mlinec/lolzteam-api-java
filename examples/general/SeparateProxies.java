// java examples.general.SeparateProxies YOUR_TOKEN
//
// Раздельные прокси для форума и маркета + кастомные настройки.

package examples.general;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

import java.time.Duration;

public class SeparateProxies {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: SeparateProxies <TOKEN>");
            System.exit(1);
        }
        String token = args[0];

        // Раздельные прокси: форум через HTTP, маркет через SOCKS5
        LolzteamClient client = LolzteamClient.builder(token)
                .forumProxy("http://user:pass@proxy1.example.com:8080")
                .marketProxy("socks5://proxy2.example.com:1080")
                .maxRetries(3)
                .timeout(Duration.ofSeconds(15))
                .build();

        System.out.println("--- forum via HTTP proxy ---");
        try {
            JsonNode user = client.forum().usersGet(1L, null);
            System.out.println("user: " + user.path("user").path("username").asText());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- market via SOCKS5 proxy ---");
        try {
            JsonNode profile = client.market().profileGet(null);
            System.out.println("user: " + profile.path("user").path("username").asText());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        // Можно также задать кастомные base URL (для тестового окружения)
        LolzteamClient testClient = LolzteamClient.builder(token)
                .forumBaseUrl("https://test-api.lolz.live")
                .marketBaseUrl("https://test-api.lzt.market")
                .build();

        System.out.println("\ndone");
    }
}

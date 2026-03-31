// java examples.general.Proxy YOUR_TOKEN socks5://127.0.0.1:1080

package examples.general;

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

import java.time.Duration;

public class Proxy {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: Proxy <TOKEN> <PROXY_URL>");
            System.exit(1);
        }
        String token = args[0];
        String proxyUrl = args[1];

        LolzteamClient client = LolzteamClient.builder(token)
                .proxy(proxyUrl)
                .maxRetries(3)
                .timeout(Duration.ofSeconds(15))
                .build();

        System.out.println("proxy: " + proxyUrl);

        try {
            UsersGetResponse resp = client.forum().usersGet(1L, null);
            User user = resp.getUser();
            System.out.println("username: " + user.getUsername());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }
    }
}

package examples.market;

// java examples/market/Payments.java YOUR_TOKEN
//
// Баланс и история платежей.

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class Payments {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- баланс ---");
        try {
            ProfileGetResponse resp = client.market().profileGet(null);
            System.out.println("profile: " + resp.getUser());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- история платежей ---");
        try {
            PaymentsHistoryResponse resp = client.market().paymentsHistory(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("payments: " + resp);
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

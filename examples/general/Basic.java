// java examples.general.Basic YOUR_TOKEN

package examples.general;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;

public class Basic {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: Basic <TOKEN>");
            System.exit(1);
        }
        String token = args[0];

        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- forum: user #1 ---");
        try {
            JsonNode user = client.forum().usersGet(1L, null);
            System.out.println(user.toPrettyString());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- forum: categories ---");
        try {
            JsonNode cats = client.forum().categoriesList(null, null, null);
            System.out.println(cats.toPrettyString());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- market: categories ---");
        try {
            JsonNode cats = client.market().categoryList(null);
            System.out.println(cats.toPrettyString());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- market: payment history ---");
        try {
            JsonNode payments = client.market().paymentsHistory(null);
            System.out.println(payments.toPrettyString());
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }
    }
}

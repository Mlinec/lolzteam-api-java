package examples.market;

// java examples/market/Payments.java YOUR_TOKEN
//
// Баланс и история платежей.

import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public class Payments {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- баланс ---");
        try {
            JsonNode resp = client.market().profileGet(null);
            JsonNode user = resp.path("user");
            System.out.println("баланс: " + user.path("balance").asLong() + " руб");
            System.out.println("hold: " + user.path("hold").asLong() + " руб");
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\n--- история платежей ---");
        try {
            JsonNode resp = client.market().paymentsHistory(Map.of());
            JsonNode payments = resp.path("payments");
            if (payments.isObject()) {
                System.out.println(payments.size() + " операций");
                var fieldNames = payments.fieldNames();
                int count = 0;
                while (fieldNames.hasNext() && count < 10) {
                    String key = fieldNames.next();
                    JsonNode payment = payments.get(key);
                    long id = payment.path("operation_id").asLong(0);
                    String type = payment.path("operation_type").asText("N/A");
                    String sum = payment.path("sum").asText("0");
                    String label = payment.path("label").path("title").asText("");
                    System.out.printf("  [%d] %s - %s руб (%s)%n", id, type, sum, label);
                    count++;
                }
            } else if (payments.isArray()) {
                System.out.println(payments.size() + " операций");
                for (int i = 0; i < Math.min(10, payments.size()); i++) {
                    JsonNode payment = payments.get(i);
                    long id = payment.path("operation_id").asLong(0);
                    String type = payment.path("operation_type").asText("N/A");
                    String sum = payment.path("sum").asText("0");
                    System.out.printf("  [%d] %s - %s руб%n", id, type, sum);
                }
            }
        } catch (Exception e) {
            System.err.println("err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

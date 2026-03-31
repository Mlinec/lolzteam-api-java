package examples.market;

// java examples/market/MarketProfile.java YOUR_TOKEN
//
// Профиль, баланс, история, корзина, избранное и т.д.

import com.lolzteam.LolzteamClient;
import com.lolzteam.models.*;

public class MarketProfile {
    public static void main(String[] args) throws Exception {
        String token = args[0];
        LolzteamClient client = LolzteamClient.create(token);

        System.out.println("--- profile ---");
        try {
            ProfileGetResponse resp = client.market().profileGet(null);
            System.out.println("profile: " + resp.getUser());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- payments ---");
        try {
            PaymentsHistoryResponse resp = client.market().paymentsHistory(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("payments: " + resp);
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

        System.out.println("\n--- balance ---");
        try {
            var resp = client.market().paymentsBalanceList();
            System.out.println("balance: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- favorites ---");
        try {
            ItemList resp = client.market().listFavorites(null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("favorites: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- orders ---");
        try {
            ItemList resp = client.market().listOrders(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("orders: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- my items ---");
        try {
            ItemList resp = client.market().listUser(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("items: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- viewed ---");
        try {
            ItemList resp = client.market().listViewed(null, null, null, null, null, null, null, null, null, null, null, null);
            System.out.println("viewed: " + resp.getItems());
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- states ---");
        try {
            ListStatesResponse resp = client.market().listStates(null);
            System.out.println("states: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- proxy ---");
        try {
            ProxyGetResponse resp = client.market().proxyGet();
            System.out.println("proxy: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- payout services ---");
        try {
            PaymentsPayoutServicesResponse resp = client.market().paymentsPayoutServices();
            System.out.println("services: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- discounts ---");
        try {
            CustomDiscountsGetResponse resp = client.market().customDiscountsGet();
            System.out.println("discounts: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\n--- auto-payments ---");
        try {
            AutoPaymentsListResponse resp = client.market().autoPaymentsList();
            System.out.println("auto-payments: " + resp);
        } catch (Exception e) {
            System.err.println("  err: " + e.getMessage());
        }

        System.out.println("\ndone");
    }
}

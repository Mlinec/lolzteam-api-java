// java examples.general.ErrorHandling YOUR_TOKEN
//
// Детальная обработка всех типов ошибок.

package examples.general;

import com.fasterxml.jackson.databind.JsonNode;
import com.lolzteam.LolzteamClient;
import com.lolzteam.LolzteamException;

public class ErrorHandling {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ErrorHandling <TOKEN>");
            System.exit(1);
        }
        String token = args[0];

        LolzteamClient client = LolzteamClient.create(token);

        // 1. Успешный запрос
        System.out.println("--- successful request ---");
        try {
            JsonNode user = client.forum().usersGet(1L, null);
            System.out.println("user: " + user.path("user").path("username").asText());
        } catch (LolzteamException e) {
            handleError(e);
        }

        // 2. 404 — несуществующий пользователь
        System.out.println("\n--- not found (404) ---");
        try {
            JsonNode user = client.forum().usersGet(999999999L, null);
            System.out.println("user: " + user.path("user").path("username").asText());
        } catch (LolzteamException e) {
            handleError(e);
        }

        // 3. 401 — невалидный токен
        System.out.println("\n--- auth error (401) ---");
        try {
            LolzteamClient badClient = LolzteamClient.create("invalid_token_12345");
            JsonNode user = badClient.forum().usersGet(1L, null);
            System.out.println("user: " + user.path("user").path("username").asText());
        } catch (LolzteamException e) {
            handleError(e);
        }

        // 4. Использование getStatusCode() для программной обработки
        System.out.println("\n--- getStatusCode() helper ---");
        try {
            client.forum().usersGet(999999999L, null);
        } catch (LolzteamException e) {
            int code = e.getStatusCode();
            System.out.println("HTTP status: " + code);
            switch (code) {
                case 401: System.out.println("  -> проверьте токен"); break;
                case 403: System.out.println("  -> недостаточно прав"); break;
                case 404: System.out.println("  -> ресурс не найден"); break;
                case 429: System.out.println("  -> слишком много запросов"); break;
                default:  System.out.println("  -> неизвестная ошибка"); break;
            }
        }

        System.out.println("\ndone");
    }

    static void handleError(LolzteamException err) {
        if (err instanceof LolzteamException.AuthException) {
            System.out.println("[AUTH] Ошибка авторизации: " + err.getMessage());
            System.out.println("  Проверьте токен.");
        } else if (err instanceof LolzteamException.ForbiddenException) {
            System.out.println("[FORBIDDEN] Доступ запрещён: " + err.getMessage());
            System.out.println("  У токена нет прав на этот ресурс.");
        } else if (err instanceof LolzteamException.NotFoundException) {
            System.out.println("[NOT FOUND] Не найдено: " + err.getMessage());
        } else if (err instanceof LolzteamException.RateLimitedException) {
            LolzteamException.RateLimitedException rle = (LolzteamException.RateLimitedException) err;
            System.out.println("[RATE LIMIT] Лимит после " + rle.getAttempts() + " попыток.");
            System.out.println("  Клиент уже сделал ретрай с backoff.");
        } else if (err instanceof LolzteamException.RetryExhaustedException) {
            LolzteamException.RetryExhaustedException ree = (LolzteamException.RetryExhaustedException) err;
            System.out.println("[RETRY EXHAUSTED] Все " + ree.getAttempts() + " попыток исчерпаны.");
            System.out.println("  Последняя ошибка: " + ree.getLastError().getMessage());
        } else if (err instanceof LolzteamException.ConfigException) {
            System.out.println("[CONFIG] Ошибка конфигурации: " + err.getMessage());
        } else if (err instanceof LolzteamException.ApiException) {
            LolzteamException.ApiException ae = (LolzteamException.ApiException) err;
            System.out.println("[API] HTTP " + ae.getStatusCode() + ": " + ae.getBody());
        } else if (err instanceof LolzteamException.HttpException) {
            System.out.println("[HTTP] Сетевая ошибка: " + err.getMessage());
        } else if (err instanceof LolzteamException.JsonException) {
            System.out.println("[JSON] Ошибка парсинга: " + err.getMessage());
        } else {
            System.out.println("[UNKNOWN] " + err.getMessage());
        }
    }
}

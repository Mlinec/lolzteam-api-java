<p align="center">
  <a href="docs/README_EN.md">English</a>
</p>

# lolzteam-api-java

Java-клиент для [LOLZTEAM API](https://github.com/AS7RIDENIED/LOLZTEAM) (Forum + Market).
Все методы генерируются из OpenAPI-схем.

## Ключевые возможности

| Возможность | Описание |
|---|---|
| 🔗 **266 эндпоинтов** | Forum (151) + Market (115) — полное покрытие API |
| 📤 **Multipart upload** | Поддержка загрузки файлов |
| 🌐 **Прокси** | HTTP / HTTPS / SOCKS5, раздельные для форума и маркета |
| ♻️ **Авто-ретрай** | 429 / 502 / 503 / 504 + сетевые ошибки, экспоненциальный backoff с jitter |
| 🔔 **on_retry callback** | Мониторинг каждой попытки ретрая |
| 🪣 **Token-bucket Rate Limiter** | Проактивный троттлинг (Forum: 300/min, Market: 120/min) |
| 🔍 **Search Rate Limit** | Отдельный лимит для поисковых запросов (Market: 20/min) |
| ⚡ **Кодогенерация** | Из OpenAPI 3.1 JSON (`codegen/`) |
| 🚀 **CI/CD** | GitHub Actions для автоматических релизов в Maven Central |

## Быстрый старт

### Подключение (Maven)

```xml
<dependency>
    <groupId>com.lolzteam</groupId>
    <artifactId>lolzteam-api</artifactId>
    <version>0.1.0</version>
</dependency>
```

### Подключение (Gradle)

```groovy
implementation 'com.lolzteam:lolzteam-api:0.1.0'
```

### Минимальный пример

```java
import com.lolzteam.LolzteamClient;
import com.fasterxml.jackson.databind.JsonNode;

public class Example {
    public static void main(String[] args) throws Exception {
        LolzteamClient client = LolzteamClient.create("YOUR_TOKEN");

        // Forum API
        JsonNode user = client.forum().usersGet(1L);
        System.out.println(user);

        // Market API
        JsonNode items = client.market().categoryAll(null);
        System.out.println(items);
    }
}
```

## Конфигурация

### Полный Builder

```java
import com.lolzteam.LolzteamClient;
import java.time.Duration;

LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
    // Прокси
    .forumProxy("socks5://127.0.0.1:1080")
    .marketProxy("http://user:pass@proxy.example.com:8080")
    // Ретрай
    .maxRetries(5)
    .baseDelayMs(1000)
    .maxDelayMs(60_000)
    // Таймаут
    .timeout(Duration.ofSeconds(30))
    // Rate limiting
    .forumRateLimit(300)        // 300 req/min
    .marketRateLimit(120)       // 120 req/min
    .marketSearchRateLimit(20)  // 20 searches/min
    // Retry callback
    .onRetry(info -> {
        System.err.printf("⚠️  Retry #%d %s %s (status: %s, delay: %dms)%n",
            info.getAttempt(), info.getMethod(), info.getPath(),
            info.getStatus(), info.getDelayMs());
    })
    .build();
```

### Опции Builder

| Метод | Описание | По умолчанию |
|---|---|---|
| `.proxy(url)` | Общий прокси для обоих API | — |
| `.forumProxy(url)` | Прокси для Forum API | — |
| `.marketProxy(url)` | Прокси для Market API | — |
| `.maxRetries(n)` | Макс. число ретраев | `5` |
| `.baseDelayMs(ms)` | Начальная задержка backoff | `1000` |
| `.maxDelayMs(ms)` | Макс. задержка backoff | `60000` |
| `.timeout(dur)` | Таймаут запроса | `30s` |
| `.forumRateLimit(rpm)` | Rate limit форума (req/min) | `300` |
| `.marketRateLimit(rpm)` | Rate limit маркета (req/min) | `120` |
| `.marketSearchRateLimit(rpm)` | Rate limit поиска маркета | `20` |
| `.noRateLimit()` | Отключить rate limiting | — |
| `.onRetry(callback)` | Callback при ретрае | — |

## Обработка ошибок

```java
import com.lolzteam.LolzteamException;

try {
    JsonNode result = client.forum().usersGet(999999L);
} catch (LolzteamException.NotFoundException e) {
    System.out.println("User not found: " + e.getMessage());
} catch (LolzteamException.AuthException e) {
    System.out.println("Invalid token: " + e.getMessage());
} catch (LolzteamException.RateLimitedException e) {
    System.out.println("Rate limited after " + e.getAttempts() + " attempts");
} catch (LolzteamException.RetryExhaustedException e) {
    System.out.println("All retries exhausted: " + e.getLastError().getMessage());
} catch (LolzteamException e) {
    System.out.println("Error: " + e.getMessage());
}
```

## 📖 Документация

| Документ | Описание |
|---|---|
| [Полная документация (RU)](docs/DOCS_RU.md) | Все методы Forum API + Market API, параметры, тела запросов |
| [Full Documentation (EN)](docs/DOCS_EN.md) | Complete API reference in English |
| [README (EN)](docs/README_EN.md) | English version of this README |

## 📚 Примеры

Все примеры доступны в папке [`examples/`](examples/). Для запуска передайте токен аргументом:

```bash
# Скомпилировать и запустить (добавьте lolzteam-api JAR в classpath)
javac -cp lolzteam-api.jar examples/general/Basic.java
java -cp .:lolzteam-api.jar examples.general.Basic YOUR_TOKEN
```

### Общие

| Пример | Описание |
|---|---|
| [Basic](examples/general/Basic.java) | Минимальный пример — форум + маркет |
| [ErrorHandling](examples/general/ErrorHandling.java) | Обработка всех типов ошибок |
| [Proxy](examples/general/Proxy.java) | Общий прокси через Builder |
| [SeparateProxies](examples/general/SeparateProxies.java) | Раздельные прокси для форума и маркета |

### Forum API

| Пример | Описание |
|---|---|
| [Activity](examples/forum/Activity.java) | Профиль, посты, темы, подписчики |
| [Chatbox](examples/forum/Chatbox.java) | Чатбокс: сообщения, онлайн, лидерборд |
| [Conversations](examples/forum/Conversations.java) | Личные сообщения |
| [ForumCategories](examples/forum/ForumCategories.java) | Категории, форумы, навигация |
| [ForumMisc](examples/forum/ForumMisc.java) | Уведомления, теги, лайки |
| [ForumSearch](examples/forum/ForumSearch.java) | Поиск тем, постов, пользователей |
| [ForumThreads](examples/forum/ForumThreads.java) | Темы, подписчики, навигация |
| [ForumUsers](examples/forum/ForumUsers.java) | Пользователи, трофеи, поля профиля |
| [Notifications](examples/forum/Notifications.java) | Список уведомлений |
| [Posts](examples/forum/Posts.java) | Посты в темах |
| [ProfilePosts](examples/forum/ProfilePosts.java) | Посты профиля и комментарии |

### Market API

| Пример | Описание |
|---|---|
| [Arbitrage](examples/market/Arbitrage.java) | Споры и продажи |
| [BatchOperations](examples/market/BatchOperations.java) | Массовый bump, статистика |
| [Managing](examples/market/Managing.java) | Управление лотом: цена, гарантия, bump |
| [MarketCategories](examples/market/MarketCategories.java) | Категории, платформы, параметры |
| [MarketItem](examples/market/MarketItem.java) | Информация об аккаунте |
| [MarketProfile](examples/market/MarketProfile.java) | Профиль, баланс, избранное, корзина |
| [MarketSearch](examples/market/MarketSearch.java) | Поиск с фильтрами по цене |
| [Monitor](examples/market/Monitor.java) | Мониторинг новых лотов в реальном времени |
| [Orders](examples/market/Orders.java) | Заказы и категории |
| [Payments](examples/market/Payments.java) | Баланс и история платежей |
| [Purchasing](examples/market/Purchasing.java) | Проверка покупки, запрос скидки |

## Кодогенерация

Методы генерируются из OpenAPI-схем:

```bash
# Собрать кодогенератор
mvn -pl codegen clean package -DskipTests

# Запустить генерацию
java -jar codegen/target/lolzteam-codegen-*-jar-with-dependencies.jar \
    schemas/forum.json schemas/market.json \
    lolzteam-api/src/main/java/com/lolzteam
```

## Лицензия

MIT — см. [LICENSE](LICENSE).

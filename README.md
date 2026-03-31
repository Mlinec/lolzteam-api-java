<p align="center">
  <a href="docs/README_EN.md">English</a> · <a href="docs/DOCS_RU.md">Документация</a>
</p>

# lolzteam-api-java

Полноценный Java-клиент для [LOLZTEAM API](https://github.com/AS7RIDENIED/LOLZTEAM) (Forum + Market).
Все методы автоматически сгенерированы из OpenAPI-схем.

## Ключевые возможности

| Возможность | Подробности |
|---|---|
| 🔗 **266 эндпоинтов** | Forum (151) + Market (115) — полное покрытие API |
| 🧩 **190 типизированных моделей** | Сгенерированы из OpenAPI-схем: 22 component + 168 response |
| 📤 **Multipart upload** | Загрузка аватаров, обложек и файлов через типизированный API |
| 🌐 **Прокси** | HTTP / HTTPS / SOCKS5 с валидацией URL, раздельные для форума и маркета |
| ♻️ **Авто-ретрай** | 429 / 502 / 503 / 504 + сетевые ошибки, экспоненциальный бэкофф с jitter |
| 🔔 **on_retry колбэк** | Мониторинг каждой повторной попытки в реальном времени |
| 🪣 **Token-bucket Rate Limiter** | Проактивное ограничение запросов (Forum: 300/мин, Market: 120/мин) |
| 🔍 **Search Rate Limit** | Отдельный лимит для поисковых эндпоинтов (Market: 20/мин) |
| ⚡ **Кодогенерация** | Из OpenAPI 3.1 JSON (`codegen/`) |
| 🧪 **99 тестов** | Unit + mock-сервер + live API |
| 🔒 **Безопасность токена** | Автоматическая маскировка токена в `toString()` всех клиентов |
| 🚀 **CI/CD** | GitHub Actions: test, build, verify |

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
import com.lolzteam.models.*;

public class Example {
    public static void main(String[] args) throws Exception {
        LolzteamClient client = LolzteamClient.create("YOUR_TOKEN");

        // Forum API — typed responses
        UsersGetResponse resp = client.forum().usersGet(1L, null);
        User user = resp.getUser();
        System.out.println("username: " + user.getUsername());

        // Market API — typed responses
        ProfileGetResponse profile = client.market().profileGet(null);
        System.out.println("profile: " + profile.getUser());

        // Category search with typed response
        CategorySteamResponse steam = client.market().categorySteam(
            1L, 10L, 50L, null, null,  // page, pmin, pmax, title, orderBy
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null);
        System.out.println("items: " + steam.getItems());
    }
}
```

## Типизированные модели ответов

Все модели сгенерированы из OpenAPI 3.1 JSON-схем и находятся в пакете `com.lolzteam.models`.

### Component models (22)

Базовые сущности API, используемые в ответах:

| Модель | Описание |
|---|---|
| `User` | Пользователь (username, register_date, message_count, ...) |
| `Item` | Товар на маркете (title, price, category_id, ...) |
| `Thread` | Тема на форуме |
| `Post` | Пост в теме |
| `Category` | Категория форума |
| `Conversation` | Личный диалог |
| `Notification` | Уведомление |
| `Balance` | Баланс |
| и другие... | `Forum`, `ProfilePost`, `ChatboxMessage`, `Invoice`, ... |

### Response models (168)

Типизированные ответы каждого эндпоинта:

```java
// Вместо JsonNode — конкретный тип
UsersGetResponse resp = forum.usersGet(1L, null);
User user = resp.getUser();                    // User, не JsonNode
String name = user.getUsername();               // String, не .path("username").asText()

CategoriesListResponse cats = forum.categoriesList(null, null, null);
List<Category> categories = cats.getCategories();

ManagingGetResponse item = market.managingGet(itemId, null);
Item account = item.getItem();
System.out.println(account.getTitle() + " - " + account.getPrice());
```

Все модели поддерживают:
- `@JsonIgnoreProperties(ignoreUnknown = true)` — совместимость с будущими полями API
- `@JsonProperty` — маппинг snake_case → camelCase
- `toString()` — удобный вывод для отладки
- Getters/Setters для всех полей

## Конфигурация

### Полный конфигуратор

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
    .forumRateLimit(300)        // 300 запросов/мин
    .marketRateLimit(120)       // 120 запросов/мин
    .marketSearchRateLimit(20)  // 20 поисков/мин
    // Колбэк при ретрае
    .onRetry(info -> {
        System.err.printf("⚠️  Ретрай #%d %s %s (статус: %s, задержка: %dms)%n",
            info.getAttempt(), info.getMethod(), info.getPath(),
            info.getStatus(), info.getDelayMs());
    })
    .build();
```

### Параметры конфигуратора

| Метод | Описание | По умолчанию |
|---|---|---|
| `.proxy(url)` | Общий прокси для обоих API | — |
| `.forumProxy(url)` | Прокси для Forum API | — |
| `.marketProxy(url)` | Прокси для Market API | — |
| `.maxRetries(n)` | Макс. число повторных попыток | `5` |
| `.baseDelayMs(ms)` | Начальная задержка бэкоффа | `1000` |
| `.maxDelayMs(ms)` | Макс. задержка бэкоффа | `60000` |
| `.timeout(dur)` | Таймаут запроса | `30s` |
| `.forumRateLimit(rpm)` | Лимит Forum (запросов/мин) | `300` |
| `.marketRateLimit(rpm)` | Лимит Market (запросов/мин) | `120` |
| `.marketSearchRateLimit(rpm)` | Лимит поиска Market (запросов/мин) | `20` |
| `.noRateLimit()` | Отключить все rate limiter-ы | — |
| `.onRetry(cb)` | Колбэк при каждом ретрае | — |
| `.forumBaseUrl(url)` | Переопределение URL форума | `https://prod-api.lolz.live` |
| `.marketBaseUrl(url)` | Переопределение URL маркета | `https://prod-api.lzt.market` |

## Обработка ошибок

```java
import com.lolzteam.LolzteamException;
import com.lolzteam.models.*;

try {
    UsersGetResponse result = client.forum().usersGet(999999L, null);
} catch (LolzteamException.AuthException e) {
    System.out.println("401 Unauthorized: " + e.getMessage());
} catch (LolzteamException.ForbiddenException e) {
    System.out.println("403 Forbidden: " + e.getMessage());
} catch (LolzteamException.NotFoundException e) {
    System.out.println("404 Not Found: " + e.getMessage());
} catch (LolzteamException.RateLimitedException e) {
    System.out.println("429 Rate Limited (" + e.getAttempts() + " попыток)");
} catch (LolzteamException.RetryExhaustedException e) {
    System.out.println("Все " + e.getAttempts() + " попытки исчерпаны. Последняя ошибка: " + e.getLastError().getMessage());
} catch (LolzteamException.ConfigException e) {
    System.out.println("Ошибка конфигурации: " + e.getMessage());
} catch (LolzteamException e) {
    System.out.println("Ошибка: " + e.getMessage());
}

// Вспомогательные методы
LolzteamException err = new LolzteamException.ApiException(429, "rate limited");
err.isRetryable();    // true для 429/502/503/504
err.isRateLimit();    // true для 429
err.getStatusCode();  // 429
```

### Типы ошибок

| Класс | Статус | `isRetryable()` | Описание |
|---|---|---|---|
| `HttpException` | — | ✅ (timeout/connect) | Ошибка HTTP-транспорта |
| `JsonException` | — | ❌ | Ошибка парсинга JSON |
| `ApiException` | `status` | ✅ (429/502/503/504) | Общая ошибка API |
| `AuthException` | 401 | ❌ | Недействительный токен |
| `ForbiddenException` | 403 | ❌ | Нет доступа |
| `NotFoundException` | 404 | ❌ | Ресурс не найден |
| `RateLimitedException` | 429 | ✅ | Лимит запросов превышен |
| `RetryExhaustedException` | * | — | Все попытки исчерпаны (содержит `lastError`) |
| `ConfigException` | — | ❌ | Ошибка конфигурации |

## Rate Limiting

Token-bucket алгоритм с непрерывным восполнением:

```java
// Клиент автоматически ограничивает запросы
LolzteamClient client = LolzteamClient.create("YOUR_TOKEN");
// Forum: 300 запросов/мин (5/сек с burst до 300)
// Market: 120 запросов/мин (2/сек с burst до 120)
// Market search: 20 запросов/мин (отдельный лимитер)

// Отключить rate limiting:
LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
    .noRateLimit()
    .build();
```

Поисковые эндпоинты автоматически проходят через **два** лимитера: общий + поисковый.

## Ретрай

Экспоненциальный бэкофф с jitter:
- **429** — учитывает заголовок `Retry-After` (секунды и HTTP-date)
- **502 / 503 / 504** — транзиентные ошибки сервера
- **timeout / connect** — сетевые ошибки транспорта

Формула задержки: `min(base_delay × 2^attempt + random_jitter, max_delay)`

## Прокси

```java
import com.lolzteam.LolzteamClient;

// Общий прокси для обоих API
LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
    .proxy("socks5://127.0.0.1:1080")
    .build();

// Раздельные прокси
LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
    .forumProxy("socks5://127.0.0.1:1080")
    .marketProxy("http://user:pass@proxy.example.com:8080")
    .build();
```

Поддерживаются схемы `http://`, `https://`, `socks5://`. URL валидируются при создании клиента.

## Multipart Upload

```java
// Загрузка аватара
client.forum().usersAvatarUpload("me", "/path/to/avatar.png", 0L, 0L, 256L);
```

## Структура проекта

```
lolzteam-api-java/
├── lolzteam-api/
│   └── src/
│       ├── main/java/com/lolzteam/
│       │   ├── LolzteamClient.java   # Публичный API: LolzteamClient, Builder
│       │   ├── ApiClient.java        # HTTP-клиент, rate limiter, retry, прокси
│       │   ├── LolzteamException.java # Типизированные ошибки с helper-методами
│       │   ├── RateLimiter.java      # Token-bucket rate limiter
│       │   ├── RetryConfig.java      # Конфигурация ретрая
│       │   ├── RetryInfo.java        # Информация о ретрае (для колбэка)
│       │   ├── models/               # 190 типизированных моделей (сгенерировано)
│       │   │   ├── User.java         # Component model
│       │   │   ├── Item.java         # Component model
│       │   │   ├── UsersGetResponse.java  # Response model
│       │   │   └── ...               # ещё 187 моделей
│       │   ├── forum/
│       │   │   └── ForumApi.java     # Forum API: 151 эндпоинт (сгенерировано)
│       │   └── market/
│       │       └── MarketApi.java    # Market API: 115 эндпоинтов (сгенерировано)
│       └── test/java/com/lolzteam/
│           ├── ApiClientTest.java    # 99 тестов: builder, proxy, error types, mock-сервер, token safety, reflection
│           └── LiveApiTest.java      # Live API тесты
├── codegen/                          # OpenAPI → Java кодогенератор
│   └── src/main/java/com/lolzteam/codegen/
│       └── CodeGenerator.java
├── schemas/                          # OpenAPI 3.1 JSON схемы
│   ├── forum.json
│   └── market.json
├── examples/                         # Примеры использования
│   ├── general/                      # Базовые примеры, прокси, ошибки
│   ├── forum/                        # Примеры Forum API
│   └── market/                       # Примеры Market API
├── docs/                             # Документация
│   ├── DOCS_RU.md                    # Полная документация (RU)
│   ├── DOCS_EN.md                    # Full documentation (EN)
│   └── README_EN.md                  # English README
└── .github/workflows/                # CI/CD
    └── ci.yml                        # test + build + verify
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

Методы уже сгенерированы. Перегенерация из свежих схем:

```bash
# Скачать актуальные схемы
curl -sL https://raw.githubusercontent.com/AS7RIDENIED/LOLZTEAM/main/Official%20Documentation/forum.json -o schemas/forum.json
curl -sL https://raw.githubusercontent.com/AS7RIDENIED/LOLZTEAM/main/Official%20Documentation/market.json -o schemas/market.json

# Собрать кодогенератор и запустить генерацию
mvn -pl codegen clean package -DskipTests
java -jar codegen/target/lolzteam-codegen-*-jar-with-dependencies.jar \
    schemas/forum.json schemas/market.json \
    lolzteam-api/src/main/java/com/lolzteam
```

## CI/CD

- **ci.yml** — при каждом push/PR: `mvn clean verify` (компиляция, тесты, javadoc)

## Лицензия

MIT — см. [LICENSE](LICENSE).

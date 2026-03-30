<p align="center">
  <a href="../README.md">Русский</a>
</p>

# lolzteam-api-java

Full-featured Java client for [LOLZTEAM API](https://github.com/AS7RIDENIED/LOLZTEAM) (Forum + Market).
All methods are auto-generated from OpenAPI schemas.

## Key Features

| Feature | Details |
|---|---|
| 🔗 **266 endpoints** | Forum (151) + Market (115) — full API coverage |
| 📤 **Multipart upload** | File upload support |
| 🌐 **Proxy** | HTTP / HTTPS / SOCKS5, separate for forum and market |
| ♻️ **Auto-retry** | 429 / 502 / 503 / 504 + network errors, exponential backoff with jitter |
| 🔔 **on_retry callback** | Real-time monitoring of every retry attempt |
| 🪣 **Token-bucket Rate Limiter** | Proactive request throttling (Forum: 300/min, Market: 120/min) |
| 🔍 **Search Rate Limit** | Separate limit for search endpoints (Market: 20/min) |
| ⚡ **Code generation** | From OpenAPI 3.1 JSON (`codegen/`) |
| 🚀 **CI/CD** | GitHub Actions for automatic releases to Maven Central |

## Quick Start

### Maven

```xml
<dependency>
    <groupId>com.lolzteam</groupId>
    <artifactId>lolzteam-api</artifactId>
    <version>0.1.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'com.lolzteam:lolzteam-api:0.1.0'
```

### Minimal Example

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

## Configuration

### Full Builder

```java
import com.lolzteam.LolzteamClient;
import java.time.Duration;

LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
    // Proxy
    .forumProxy("socks5://127.0.0.1:1080")
    .marketProxy("http://user:pass@proxy.example.com:8080")
    // Retry
    .maxRetries(5)
    .baseDelayMs(1000)
    .maxDelayMs(60_000)
    // Timeout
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

### Builder Options

| Method | Description | Default |
|---|---|---|
| `.proxy(url)` | Shared proxy for both APIs | — |
| `.forumProxy(url)` | Forum API proxy | — |
| `.marketProxy(url)` | Market API proxy | — |
| `.maxRetries(n)` | Maximum retry attempts | `5` |
| `.baseDelayMs(ms)` | Initial backoff delay | `1000` |
| `.maxDelayMs(ms)` | Maximum backoff delay | `60000` |
| `.timeout(dur)` | Request timeout | `30s` |
| `.forumRateLimit(rpm)` | Forum rate limit (req/min) | `300` |
| `.marketRateLimit(rpm)` | Market rate limit (req/min) | `120` |
| `.marketSearchRateLimit(rpm)` | Market search rate limit | `20` |
| `.noRateLimit()` | Disable rate limiting | — |
| `.onRetry(callback)` | Retry callback | — |

## Error Handling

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

## 📖 Documentation

| Document | Description |
|---|---|
| [Full Documentation (RU)](DOCS_RU.md) | All Forum API + Market API methods, parameters, request bodies |
| [Full Documentation (EN)](DOCS_EN.md) | Complete API reference in English |
| [README (RU)](../README.md) | Russian version of this README |

## 📚 Examples

All examples are in the [`examples/`](../examples/) directory. Pass your token as a command-line argument:

```bash
# Compile and run (add lolzteam-api JAR to classpath)
javac -cp lolzteam-api.jar examples/general/Basic.java
java -cp .:lolzteam-api.jar examples.general.Basic YOUR_TOKEN
```

### General

| Example | Description |
|---|---|
| [Basic](../examples/general/Basic.java) | Minimal example — forum + market |
| [ErrorHandling](../examples/general/ErrorHandling.java) | Handling all error types |
| [Proxy](../examples/general/Proxy.java) | Shared proxy via Builder |
| [SeparateProxies](../examples/general/SeparateProxies.java) | Separate proxies for forum and market |

### Forum API

| Example | Description |
|---|---|
| [Activity](../examples/forum/Activity.java) | Profile, posts, threads, followers |
| [Chatbox](../examples/forum/Chatbox.java) | Chat messages, online users, leaderboard |
| [Conversations](../examples/forum/Conversations.java) | Private messages |
| [ForumCategories](../examples/forum/ForumCategories.java) | Categories, forums, navigation |
| [ForumMisc](../examples/forum/ForumMisc.java) | Notifications, tags, likes |
| [ForumSearch](../examples/forum/ForumSearch.java) | Search threads, posts, users |
| [ForumThreads](../examples/forum/ForumThreads.java) | Threads, followers, navigation |
| [ForumUsers](../examples/forum/ForumUsers.java) | Users, trophies, profile fields |
| [Notifications](../examples/forum/Notifications.java) | Notification list |
| [Posts](../examples/forum/Posts.java) | Posts in threads |
| [ProfilePosts](../examples/forum/ProfilePosts.java) | Profile posts and comments |

### Market API

| Example | Description |
|---|---|
| [Arbitrage](../examples/market/Arbitrage.java) | Disputes and sales |
| [BatchOperations](../examples/market/BatchOperations.java) | Mass bump, statistics |
| [Managing](../examples/market/Managing.java) | Item management: price, guarantee, bump |
| [MarketCategories](../examples/market/MarketCategories.java) | Categories, platforms, parameters |
| [MarketItem](../examples/market/MarketItem.java) | Account information |
| [MarketProfile](../examples/market/MarketProfile.java) | Profile, balance, favorites, cart |
| [MarketSearch](../examples/market/MarketSearch.java) | Search with price filters |
| [Monitor](../examples/market/Monitor.java) | Real-time monitoring of new listings |
| [Orders](../examples/market/Orders.java) | Orders and categories |
| [Payments](../examples/market/Payments.java) | Balance and payment history |
| [Purchasing](../examples/market/Purchasing.java) | Purchase check, discount request |

## Code Generation

Methods are generated from OpenAPI schemas:

```bash
# Build the code generator
mvn -pl codegen clean package -DskipTests

# Run code generation
java -jar codegen/target/lolzteam-codegen-*-jar-with-dependencies.jar \
    schemas/forum.json schemas/market.json \
    lolzteam-api/src/main/java/com/lolzteam
```

## License

MIT — see [LICENSE](../LICENSE).

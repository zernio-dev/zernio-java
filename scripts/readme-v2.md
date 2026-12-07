## v2

Version 0.1.0 adds a client for the Zernio API v2 (`https://api.zernio.com/v2`) in the packages `dev.zernio.v2.*`. The v1 classes in `dev.zernio.api` and `dev.zernio.model` do not change, and both use the same API key.

### Install

```xml
<dependency>
  <groupId>com.zernio</groupId>
  <artifactId>zernio-sdk</artifactId>
  <version>0.1.0</version>
</dependency>
```

### Create the client

```java
import dev.zernio.v2.client.ZernioV2Client;

ZernioV2Client zernio = ZernioV2Client.create(System.getenv("ZERNIO_API_KEY"));
```

`ZernioV2Client.builder().apiKey(key).baseUrl(url).timeout(Duration.ofSeconds(30)).build()` changes the defaults (base URL `https://api.zernio.com/v2`, 60 s timeout). Every request sends `Authorization: Bearer <key>` and `User-Agent: zernio-java/<version> (v2)`. `zernio.api(AccountsApi::new)` returns any generated Api class wired to the client.

### List with a cursor

```java
import dev.zernio.v2.api.AccountsApi;
import dev.zernio.v2.client.Pages;
import dev.zernio.v2.model.ListAccounts200Response;

AccountsApi accounts = zernio.api(AccountsApi::new);

ListAccounts200Response page = accounts.listAccounts(50, null, null, null, null, null, null);
String next = page.getPagination().getNextCursor();

Pages.items(cursor -> accounts.listAccounts(50, cursor, null, null, null, null, null), ListAccounts200Response::getData)
    .forEach(account -> System.out.println(account.getId()));
```

`Pages.items` follows `pagination.nextCursor` while `pagination.hasMore` is true and stops if the API returns a cursor it already sent.

### Writes and idempotency keys

```java
import dev.zernio.v2.api.PostsApi;
import dev.zernio.v2.model.CreatePostRequest;
import dev.zernio.v2.model.Post;

Post post = zernio.api(PostsApi::new).createPost(new CreatePostRequest().content("Hello").isDraft(true), null);
```

Operations that require an `Idempotency-Key` get a UUID v4 automatically when you pass `null`. Pass your own key when you retry a call yourself, so every attempt carries the same key.

### Errors

Every non-2xx response throws `ZernioV2Error` (unchecked), parsed from the v2 error envelope:

```java
import dev.zernio.v2.client.ZernioV2Error;

try {
  zernio.api(PostsApi::new).getPost("missing", null);
} catch (ZernioV2Error e) {
  System.out.println(e.status() + " " + e.code() + " " + e.type() + " " + e.getMessage());
  System.out.println("request " + e.requestId() + ", retryable " + e.retryable() + ", details " + e.details());
}
```

`param()`, `issues()`, `accepted()` and `docUrl()` carry the rest of the envelope. Generated methods still declare the checked `ApiException` for connection failures; `ZernioV2Error.from(apiException)` converts one into a `ZernioV2Error` with `type()` `connection_error`.


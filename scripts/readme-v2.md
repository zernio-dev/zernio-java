## v2

Use `dev.zernio.v2.*` for API v2. Both clients use the same API key. Existing v1 integrations can keep using `dev.zernio.api` and `dev.zernio.model`.

### Create the client

Set `ZERNIO_API_KEY` to your API key. To run all four snippets in order, also set `ZERNIO_PROFILE_ID` to a profile ID you own, then start JShell with the SDK and its dependencies on the classpath. The third snippet saves a draft.

```java
import dev.zernio.v2.client.ZernioV2Client;

ZernioV2Client zernio = ZernioV2Client.create(System.getenv("ZERNIO_API_KEY"));
```

`ZernioV2Client.builder().apiKey(key).baseUrl(url).timeout(Duration.ofSeconds(30)).build()` changes the defaults (base URL `https://api.zernio.com/v2`, 60 s timeout). Every request sends `Authorization: Bearer <key>` and `User-Agent: zernio-java/<version> (v2)`. `zernio.api(AccountsApi::new)` returns any generated Api class wired to the client.

### List with a cursor

The first call reads one page. The `Pages.items` example starts again from the first page and prints every account ID.

```java
import dev.zernio.v2.api.AccountsApi;
import dev.zernio.v2.client.Pages;
import dev.zernio.v2.model.ListAccounts200Response;

AccountsApi accounts = zernio.api(AccountsApi::new);

ListAccounts200Response page = accounts.listAccounts(50, null, null, null, null, null, null);
String next = page.getPagination().getNextCursor();

Pages.items(
    cursor -> accounts.listAccounts(50, cursor, null, null, null, null, null),
    ListAccounts200Response::getData).forEach(account -> System.out.println(account.getId()));
```

`Pages.items` follows `pagination.nextCursor` while `pagination.hasMore` is true and stops if the API returns a cursor it already sent.

### Writes and idempotency keys

Save a draft under that profile without choosing a destination. Use `.platforms(null)` to omit the field. The SDK defaults to an empty list, which the API rejects.

```java
import dev.zernio.v2.api.PostsApi;
import dev.zernio.v2.model.CreatePostRequest;
import dev.zernio.v2.model.Post;

Post post = zernio.api(PostsApi::new).createPost(
    new CreatePostRequest().content("Hello")
        .profileId(System.getenv("ZERNIO_PROFILE_ID")).platforms(null).isDraft(true),
    null);
```

Operations that require an `Idempotency-Key` get a UUID v4 automatically when you pass `null`. Pass your own key when you retry a call yourself, so every attempt carries the same key.

### Errors

The client throws `ZernioV2Error` for non-2xx responses. This example requests a nonexistent post to show how to read the error.

```java
import dev.zernio.v2.client.ZernioV2Error;

try {
  zernio.api(PostsApi::new).getPost("000000000000000000000000", null);
} catch (ZernioV2Error e) {
  System.out.println(e.status() + " " + e.code() + " " + e.type() + " " + e.getMessage());
  System.out.println("request " + e.requestId() + ", retryable " + e.retryable() + ", details " + e.details());
}
```

`param()`, `issues()`, `accepted()` and `docUrl()` carry the rest of the envelope. Generated methods still declare the checked `ApiException` for connection failures; `ZernioV2Error.from(apiException)` converts one into a `ZernioV2Error` with `type()` `connection_error`.


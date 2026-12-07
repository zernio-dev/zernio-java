package dev.zernio.v2.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.zernio.v2.api.AccountsApi;
import dev.zernio.v2.api.PostsApi;
import dev.zernio.v2.model.CreatePostRequest;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class RequestDefaultsTest {
  private static final String EMPTY_PAGE = "{\"data\":[],\"pagination\":{\"hasMore\":false,\"nextCursor\":null}}";

  @Test
  void sendsBearerKeyAndVersionedUserAgent() throws Exception {
    try (RecordingServer server = RecordingServer.respondingWith(new RecordingServer.Reply(200, EMPTY_PAGE))) {
      server.client().api(AccountsApi::new).listAccounts(2, null, null, null, null, null, null);

      assertEquals("Bearer sk_test", server.requestHeaders.get(0).getFirst("Authorization"));
      assertEquals(ZernioV2Client.USER_AGENT, server.requestHeaders.get(0).getFirst("User-Agent"));
      assertTrue(ZernioV2Client.USER_AGENT.matches("zernio-java/\\d+\\.\\d+\\.\\d+.* \\(v2\\)"));
      assertEquals("/v2/accounts?limit=2", server.requestPaths.get(0));
    }
  }

  @Test
  void addsAnIdempotencyKeyOnlyWhereTheOperationRequiresOne() throws Exception {
    try (RecordingServer server = RecordingServer.respondingWith(new RecordingServer.Reply(200, "{}"))) {
      ZernioV2Client client = server.client();
      client.api(PostsApi::new).createPost(new CreatePostRequest(), null);
      client.api(AccountsApi::new).listAccounts(null, null, null, null, null, null, null);

      String key = server.requestHeaders.get(0).getFirst("Idempotency-Key");
      assertEquals(4, UUID.fromString(key).version());
      assertNull(server.requestHeaders.get(1).getFirst("Idempotency-Key"));
    }
  }

  @Test
  void keepsTheCallersIdempotencyKey() throws Exception {
    try (RecordingServer server = RecordingServer.respondingWith(new RecordingServer.Reply(200, "{}"))) {
      server.client().api(PostsApi::new).createPost(new CreatePostRequest(), "caller-key");

      assertEquals(
          List.of("caller-key"), server.requestHeaders.get(0).get("Idempotency-Key"));
    }
  }

  @Test
  void reusesTheKeyWhenTheSameRequestIsPreparedAgain() {
    RequestDefaults defaults = new RequestDefaults("sk_test", URI.create("https://api.zernio.com/v2"));
    HttpRequest.Builder builder =
        HttpRequest.newBuilder(URI.create("https://api.zernio.com/v2/posts"))
            .POST(HttpRequest.BodyPublishers.ofString("{}"));

    defaults.accept(builder);
    String first = builder.build().headers().firstValue("Idempotency-Key").orElseThrow();
    defaults.accept(builder);

    assertEquals(
        List.of(first), builder.build().headers().allValues("Idempotency-Key"));
  }

  @Test
  void literalPathsWinOverTemplatedOnes() {
    Operation validation = Operations.find("POST", "/posts/validations").orElseThrow();
    Operation update = Operations.find("PATCH", "/posts/abc").orElseThrow();

    assertEquals("/posts/validations", validation.pathTemplate());
    assertEquals("/posts/{postId}", update.pathTemplate());
    assertFalse(Operations.find("GET", "/does-not-exist").isPresent());
    assertFalse(Operations.all().isEmpty());
    assertEquals(CursorLocation.QUERY, Operations.byId("listAccounts").orElseThrow().cursorLocation());
    assertTrue(Operations.byId("createPost").orElseThrow().idempotencyRequired());
  }
}

package dev.zernio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.net.httpserver.HttpServer;
import dev.zernio.api.ApiKeysApi;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SdkUserAgentTest {
  private final List<List<String>> userAgents = new CopyOnWriteArrayList<>();
  private HttpServer server;

  @BeforeEach
  void startServer() throws Exception {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/",
        exchange -> {
          userAgents.add(exchange.getRequestHeaders().get("User-Agent"));
          exchange.getRequestBody().readAllBytes();
          byte[] body = "{}".getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().add("Content-Type", "application/json");
          exchange.sendResponseHeaders(200, body.length);
          try (OutputStream out = exchange.getResponseBody()) {
            out.write(body);
          }
        });
    server.start();
  }

  @AfterEach
  void stopServer() {
    server.stop(0);
  }

  private ApiClient client() {
    return new ApiClient(
        ApiClient.createDefaultHttpClientBuilder(),
        ApiClient.createDefaultObjectMapper(),
        "http://127.0.0.1:" + server.getAddress().getPort() + "/api");
  }

  @Test
  void sendsVersionedUserAgent() throws Exception {
    new ApiKeysApi(client()).listApiKeys();

    assertEquals(List.of(SdkUserAgent.USER_AGENT), userAgents.get(0));
    assertTrue(SdkUserAgent.USER_AGENT.matches("zernio-java/\\d+\\.\\d+\\.\\d+.*"));
  }

  @Test
  void keepsTheUserAgentWhenTheCallerSetsAnInterceptor() throws Exception {
    ApiClient client = client().setRequestInterceptor(b -> b.header("Authorization", "Bearer sk_test"));
    new ApiKeysApi(client).listApiKeys();

    assertEquals(List.of(SdkUserAgent.USER_AGENT), userAgents.get(0));
  }

  @Test
  void keepsTheCallersOwnUserAgent() throws Exception {
    ApiClient client = client().setRequestInterceptor(b -> b.header("User-Agent", "my-app/1.0"));
    new ApiKeysApi(client).listApiKeys();
    new ApiKeysApi(client()).listApiKeys(Map.of("User-Agent", "per-call/2.0"));

    assertEquals(List.of("my-app/1.0"), userAgents.get(0));
    assertEquals(List.of("per-call/2.0"), userAgents.get(1));
  }
}

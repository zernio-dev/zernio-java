package dev.zernio.v2.client;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.UUID;
import java.util.function.Consumer;

final class RequestDefaults implements Consumer<HttpRequest.Builder> {
  static final String IDEMPOTENCY_KEY = "Idempotency-Key";

  private final String apiKey;
  private final String basePath;

  RequestDefaults(String apiKey, URI baseUrl) {
    this.apiKey = apiKey;
    this.basePath = baseUrl.getRawPath();
  }

  @Override
  public void accept(HttpRequest.Builder builder) {
    builder.setHeader("Authorization", "Bearer " + apiKey);
    builder.setHeader("User-Agent", ZernioV2Client.USER_AGENT);
    HttpRequest request = builder.build();
    if (request.headers().firstValue(IDEMPOTENCY_KEY).isEmpty() && requiresIdempotencyKey(request)) {
      builder.setHeader(IDEMPOTENCY_KEY, UUID.randomUUID().toString());
    }
  }

  private boolean requiresIdempotencyKey(HttpRequest request) {
    return Operations.find(request.method(), pathWithinApi(request.uri()))
        .map(Operation::idempotencyRequired)
        .orElse(false);
  }

  private String pathWithinApi(URI uri) {
    String path = uri.getRawPath();
    return path.startsWith(basePath) ? path.substring(basePath.length()) : path;
  }
}

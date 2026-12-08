package dev.zernio;

import dev.zernio.v2.client.ZernioV2Client;
import java.net.http.HttpRequest;
import java.util.function.Consumer;

/**
 * Hand-written, not generated: adds {@code User-Agent: zernio-java/<version>} to every v1 request.
 * scripts/patch-v1-user-agent.py wires it into {@link ApiClient#getRequestInterceptor()} after each
 * regeneration. The caller's interceptor runs first, so a User-Agent it sets is kept.
 */
final class SdkUserAgent {
  static final String USER_AGENT = "zernio-java/" + ZernioV2Client.VERSION;

  private SdkUserAgent() {}

  static Consumer<HttpRequest.Builder> withUserAgent(Consumer<HttpRequest.Builder> interceptor) {
    return builder -> {
      if (interceptor != null) {
        interceptor.accept(builder);
      }
      if (builder.build().headers().firstValue("User-Agent").isEmpty()) {
        builder.setHeader("User-Agent", USER_AGENT);
      }
    };
  }
}

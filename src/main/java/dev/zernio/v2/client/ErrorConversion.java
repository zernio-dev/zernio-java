package dev.zernio.v2.client;

import dev.zernio.v2.ApiClient;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

final class ErrorConversion implements Consumer<HttpResponse<InputStream>> {
  @Override
  public void accept(HttpResponse<InputStream> response) {
    if (response.statusCode() / 100 == 2) {
      return;
    }
    throw ZernioV2Error.fromResponse(
        new ResponseParts()
            .status(response.statusCode())
            .body(readBody(response))
            .headers(response.headers()));
  }

  private static String readBody(HttpResponse<InputStream> response) {
    try (InputStream body = ApiClient.getResponseBody(response)) {
      return body == null ? "" : new String(body.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }
}

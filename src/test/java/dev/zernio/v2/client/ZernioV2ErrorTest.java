package dev.zernio.v2.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.zernio.v2.ApiException;
import dev.zernio.v2.api.AccountsApi;
import java.net.http.HttpHeaders;
import java.net.http.HttpTimeoutException;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ZernioV2ErrorTest {
  private static final String ENVELOPE =
      "{\"error\":{\"code\":\"unknown_field\",\"type\":\"invalid_request_error\","
          + "\"message\":\"Unknown field bogus\",\"param\":\"bogus\","
          + "\"issues\":[{\"path\":\"bogus\",\"code\":\"unrecognized_keys\",\"message\":\"no\"}],"
          + "\"accepted\":[\"limit\",\"cursor\"],\"details\":{\"scope\":\"key\"},"
          + "\"requestId\":\"req_body\",\"retryable\":true,\"docUrl\":\"https://docs.zernio.com/errors\"}}";

  @Test
  void everyNonSuccessResponseIsThrownAsZernioV2Error() throws Exception {
    RecordingServer.Reply reply = new RecordingServer.Reply(400, ENVELOPE).header("x-request-id", "req_header");
    try (RecordingServer server = RecordingServer.respondingWith(reply)) {
      AccountsApi accounts = server.client().api(AccountsApi::new);

      ZernioV2Error error =
          assertThrows(
              ZernioV2Error.class,
              () -> accounts.listAccounts(null, null, null, null, null, null, null));

      assertEquals(400, error.status());
      assertEquals("unknown_field", error.code());
      assertEquals("invalid_request_error", error.type());
      assertEquals("Unknown field bogus", error.getMessage());
      assertEquals("bogus", error.param());
      assertEquals("unrecognized_keys", error.issues().get(0).get("code"));
      assertEquals(List.of("limit", "cursor"), error.accepted());
      assertEquals(Map.of("scope", "key"), error.details());
      assertEquals("req_body", error.requestId());
      assertTrue(error.retryable());
      assertEquals("https://docs.zernio.com/errors", error.docUrl());
    }
  }

  @Test
  void requestIdFallsBackToTheHeader() {
    HttpHeaders headers = HttpHeaders.of(Map.of("x-request-id", List.of("req_header")), (k, v) -> true);

    ZernioV2Error error =
        ZernioV2Error.fromResponse(
            new ResponseParts()
                .status(404)
                .body("{\"error\":{\"code\":\"not_found\",\"message\":\"No such post\"}}")
                .headers(headers));

    assertEquals("req_header", error.requestId());
    assertEquals("api_error", error.type());
    assertFalse(error.retryable());
  }

  @Test
  void aBodyWithoutTheEnvelopeGetsAnHttpStatusCode() {
    ZernioV2Error error =
        ZernioV2Error.fromResponse(
            new ResponseParts().status(502).body("<html>Bad gateway</html>"));

    assertEquals("http_502", error.code());
    assertEquals("HTTP 502", error.getMessage());
    assertTrue(error.issues().isEmpty());
  }

  @Test
  void convertsTheGeneratedApiException() {
    HttpHeaders headers = HttpHeaders.of(Map.of(), (k, v) -> true);
    ApiException generated = new ApiException(409, "conflict", headers, ENVELOPE);

    ZernioV2Error error = ZernioV2Error.from(generated);

    assertEquals(409, error.status());
    assertEquals("unknown_field", error.code());
    assertSame(generated, error.getCause());
  }

  @Test
  void aTimeoutBecomesATypedConnectionError() {
    ApiException generated = new ApiException(new HttpTimeoutException("request timed out"));

    ZernioV2Error error = ZernioV2Error.from(generated);

    assertEquals(0, error.status());
    assertEquals("timeout", error.code());
    assertEquals("connection_error", error.type());
  }
}

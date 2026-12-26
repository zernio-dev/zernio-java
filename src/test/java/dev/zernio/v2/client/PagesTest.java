package dev.zernio.v2.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import dev.zernio.v2.ApiClient;
import dev.zernio.v2.ApiException;
import dev.zernio.v2.model.ListAccounts200Response;
import java.net.http.HttpHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class PagesTest {
  private static ListAccounts200Response page(String nextCursor) {
    // The generator can rename shared inline pagination models between specs.
    Map<String, Object> pagination = new HashMap<>();
    pagination.put("hasMore", nextCursor != null);
    pagination.put("nextCursor", nextCursor);
    return ApiClient.createDefaultObjectMapper().convertValue(
        Map.of("data", List.of(), "pagination", pagination), ListAccounts200Response.class);
  }

  @Test
  void followsNextCursorWhileHasMore() {
    Map<String, String> next = Map.of("start", "c1", "c1", "c2");
    List<String> cursorsSent = new ArrayList<>();

    List<String> items =
        Pages.items(
                cursor -> {
                  String key = cursor == null ? "start" : cursor;
                  cursorsSent.add(key);
                  return page(next.get(key));
                },
                p -> List.of("item-" + cursorsSent.get(cursorsSent.size() - 1)))
            .collect(Collectors.toList());

    assertEquals(List.of("start", "c1", "c2"), cursorsSent);
    assertEquals(List.of("item-start", "item-c1", "item-c2"), items);
  }

  @Test
  void stopsOnARepeatedCursor() {
    List<String> cursorsSent = new ArrayList<>();

    long count =
        Pages.items(
                cursor -> {
                  cursorsSent.add(String.valueOf(cursor));
                  return page("same");
                },
                p -> List.of("x"))
            .count();

    assertEquals(List.of("null", "same"), cursorsSent);
    assertEquals(2, count);
  }

  @Test
  void apiExceptionsSurfaceAsZernioV2Error() {
    HttpHeaders headers = HttpHeaders.of(Map.of(), (k, v) -> true);
    PageFetcher<ListAccounts200Response> failing =
        cursor -> {
          throw new ApiException(500, "boom", headers, "{\"error\":{\"code\":\"internal\"}}");
        };

    ZernioV2Error error =
        assertThrows(
            ZernioV2Error.class,
            () -> Pages.items(failing, ListAccounts200Response::getData).count());

    assertEquals("internal", error.code());
  }
}

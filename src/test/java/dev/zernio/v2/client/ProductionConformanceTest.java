package dev.zernio.v2.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import dev.zernio.v2.ApiClient;
import dev.zernio.v2.api.AccountsApi;
import dev.zernio.v2.model.Account;
import dev.zernio.v2.model.ListAccounts200Response;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

@EnabledIfEnvironmentVariable(named = "ZERNIO_V2_API_KEY", matches = ".+")
class ProductionConformanceTest {
  private final ZernioV2Client client = ZernioV2Client.create(System.getenv("ZERNIO_V2_API_KEY"));
  private final AccountsApi accounts = client.api(AccountsApi::new);

  private ListAccounts200Response listAccounts(int limit, String cursor) {
    return Pages.fetch(c -> accounts.listAccounts(limit, c, null, null, null, null, null), cursor);
  }

  @Test
  void listsAccountsWithLimitTwo() {
    ListAccounts200Response page = listAccounts(2, null);

    assertNotNull(page.getData());
    assertTrue(page.getData().size() <= 2);
    assertNotNull(page.getPagination());
  }

  @Test
  void walksTwoPagesWithoutOverlap() {
    ListAccounts200Response first = listAccounts(1, null);
    String cursor = Pages.nextCursor(first);
    assumeTrue(cursor != null, "the key reaches a single account");

    ListAccounts200Response second = listAccounts(1, cursor);

    Set<String> firstIds = ids(first.getData());
    Set<String> secondIds = ids(second.getData());
    assertEquals(1, secondIds.size());
    secondIds.retainAll(firstIds);
    assertTrue(secondIds.isEmpty());
  }

  @Test
  void iteratorStopsAfterTheRequestedItems() {
    List<String> walked =
        Pages.items(c -> accounts.listAccounts(1, c, null, null, null, null, null), ListAccounts200Response::getData)
            .limit(3)
            .map(Account::getId)
            .collect(Collectors.toList());

    assertEquals(walked.size(), new HashSet<>(walked).size());
  }

  @Test
  void unknownQueryFieldIsATyped400WithRequestId() throws Exception {
    ApiClient apiClient = client.apiClient();
    HttpRequest.Builder builder =
        HttpRequest.newBuilder(URI.create(apiClient.getBaseUri() + "/accounts?limit=1&bogusField=1")).GET();
    apiClient.getRequestInterceptor().accept(builder);
    HttpResponse<InputStream> response =
        apiClient.getHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofInputStream());

    ZernioV2Error error =
        assertThrows(ZernioV2Error.class, () -> apiClient.getResponseInterceptor().accept(response));

    assertEquals(400, error.status());
    assertNotNull(error.code());
    assertNotNull(error.requestId());
  }

  private static Set<String> ids(List<Account> accounts) {
    return accounts.stream().map(Account::getId).collect(Collectors.toSet());
  }
}

package dev.zernio.v2.client;

import dev.zernio.v2.ApiClient;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.time.Duration;
import java.util.Objects;
import java.util.Properties;
import java.util.function.Function;

public final class ZernioV2Client {
  public static final String DEFAULT_BASE_URL = "https://api.zernio.com/v2";
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(60);
  public static final String VERSION = readVersion();
  public static final String USER_AGENT = "zernio-java/" + VERSION + " (v2)";

  private final ApiClient apiClient;

  private ZernioV2Client(Builder builder) {
    String baseUrl = stripTrailingSlash(builder.baseUrl);
    apiClient =
        new ApiClient(
            ApiClient.createDefaultHttpClientBuilder(),
            ApiClient.createDefaultObjectMapper(),
            baseUrl);
    apiClient.setConnectTimeout(builder.timeout);
    apiClient.setReadTimeout(builder.timeout);
    apiClient.setRequestInterceptor(
        new RequestDefaults(builder.apiKey, USER_AGENT, URI.create(baseUrl).getRawPath()));
    apiClient.setResponseInterceptor(new ErrorConversion());
  }

  public static ZernioV2Client create(String apiKey) {
    return builder().apiKey(apiKey).build();
  }

  public static Builder builder() {
    return new Builder();
  }

  public ApiClient apiClient() {
    return apiClient;
  }

  public <T> T api(Function<ApiClient, T> apiConstructor) {
    return apiConstructor.apply(apiClient);
  }

  private static String stripTrailingSlash(String url) {
    return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
  }

  private static String readVersion() {
    Properties properties = new Properties();
    try (InputStream in = ZernioV2Client.class.getResourceAsStream("zernio-sdk.properties")) {
      if (in != null) {
        properties.load(in);
      }
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
    return properties.getProperty("version", "unknown");
  }

  public static final class Builder {
    private String apiKey;
    private String baseUrl = DEFAULT_BASE_URL;
    private Duration timeout = DEFAULT_TIMEOUT;

    private Builder() {}

    public Builder apiKey(String apiKey) {
      this.apiKey = apiKey;
      return this;
    }

    public Builder baseUrl(String baseUrl) {
      this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl");
      return this;
    }

    public Builder timeout(Duration timeout) {
      this.timeout = Objects.requireNonNull(timeout, "timeout");
      return this;
    }

    public ZernioV2Client build() {
      if (apiKey == null || apiKey.isBlank()) {
        throw new IllegalArgumentException("apiKey is required");
      }
      return new ZernioV2Client(this);
    }
  }
}

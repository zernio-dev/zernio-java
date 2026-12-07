package dev.zernio.v2.client;

import java.net.http.HttpHeaders;
import java.util.Map;

public final class ResponseParts {
  private int status;
  private String body = "";
  private HttpHeaders headers = HttpHeaders.of(Map.of(), (name, value) -> true);

  public ResponseParts status(int status) {
    this.status = status;
    return this;
  }

  public ResponseParts body(String body) {
    this.body = body;
    return this;
  }

  public ResponseParts headers(HttpHeaders headers) {
    if (headers != null) {
      this.headers = headers;
    }
    return this;
  }

  int status() {
    return status;
  }

  String body() {
    return body;
  }

  HttpHeaders headers() {
    return headers;
  }
}

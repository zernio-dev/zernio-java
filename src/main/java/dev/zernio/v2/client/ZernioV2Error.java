package dev.zernio.v2.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.zernio.v2.ApiException;
import java.net.http.HttpHeaders;
import java.net.http.HttpTimeoutException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ZernioV2Error extends RuntimeException {
  private static final ObjectMapper MAPPER = new ObjectMapper();
  private static final HttpHeaders NO_HEADERS = HttpHeaders.of(Map.of(), (name, value) -> true);

  private final int status;
  private final String code;
  private final String type;
  private final String param;
  private final List<Map<String, Object>> issues;
  private final List<String> accepted;
  private final Map<String, Object> details;
  private final String requestId;
  private final boolean retryable;
  private final String docUrl;

  private ZernioV2Error(Fields fields) {
    super(fields.message, fields.cause);
    this.status = fields.status;
    this.code = fields.code;
    this.type = fields.type;
    this.param = fields.param;
    this.issues = fields.issues;
    this.accepted = fields.accepted;
    this.details = fields.details;
    this.requestId = fields.requestId;
    this.retryable = fields.retryable;
    this.docUrl = fields.docUrl;
  }

  public static ZernioV2Error from(ApiException exception) {
    if (exception.getCode() == 0) {
      return connectionError(exception);
    }
    HttpHeaders headers =
        exception.getResponseHeaders() == null ? NO_HEADERS : exception.getResponseHeaders();
    Fields fields = fieldsFromResponse(exception.getCode(), exception.getResponseBody(), headers);
    fields.cause = exception;
    return new ZernioV2Error(fields);
  }

  public static ZernioV2Error fromResponse(int status, String body, HttpHeaders headers) {
    return new ZernioV2Error(fieldsFromResponse(status, body, headers));
  }

  private static Fields fieldsFromResponse(int status, String body, HttpHeaders headers) {
    JsonNode envelope = parse(body).path("error");
    String headerRequestId = headers.firstValue("x-request-id").orElse(null);
    if (!envelope.path("code").isTextual()) {
      Fields fields = new Fields(status, "http_" + status, "api_error");
      fields.message = envelope.isTextual() ? envelope.asText() : "HTTP " + status;
      fields.requestId = headerRequestId;
      return fields;
    }
    Fields fields = new Fields(status, envelope.get("code").asText(), text(envelope, "type"));
    if (fields.type == null) {
      fields.type = "api_error";
    }
    String message = text(envelope, "message");
    fields.message = message == null ? "HTTP " + status : message;
    fields.param = text(envelope, "param");
    fields.issues = convert(envelope.get("issues"), new TypeReference<List<Map<String, Object>>>() {});
    fields.accepted = convert(envelope.get("accepted"), new TypeReference<List<String>>() {});
    fields.details = convert(envelope.get("details"), new TypeReference<Map<String, Object>>() {});
    String bodyRequestId = text(envelope, "requestId");
    fields.requestId = bodyRequestId == null ? headerRequestId : bodyRequestId;
    fields.retryable = envelope.path("retryable").asBoolean(false);
    fields.docUrl = text(envelope, "docUrl");
    return fields;
  }

  private static ZernioV2Error connectionError(ApiException exception) {
    boolean timedOut = exception.getCause() instanceof HttpTimeoutException;
    Fields fields =
        new Fields(0, timedOut ? "timeout" : "network_error", "connection_error");
    fields.message =
        timedOut
            ? "The request timed out before the API answered"
            : "The API could not be reached: " + exception.getMessage();
    fields.cause = exception;
    return new ZernioV2Error(fields);
  }

  private static JsonNode parse(String body) {
    if (body == null || body.isBlank()) {
      return MAPPER.missingNode();
    }
    try {
      return MAPPER.readTree(body);
    } catch (JsonProcessingException e) {
      return MAPPER.missingNode();
    }
  }

  private static String text(JsonNode node, String field) {
    JsonNode value = node.get(field);
    return value == null || value.isNull() ? null : value.asText();
  }

  private static <T> T convert(JsonNode node, TypeReference<T> type) {
    if (node == null || node.isNull()) {
      return null;
    }
    try {
      return MAPPER.convertValue(node, type);
    } catch (IllegalArgumentException e) {
      return null;
    }
  }

  public int status() {
    return status;
  }

  public String code() {
    return code;
  }

  public String type() {
    return type;
  }

  public String param() {
    return param;
  }

  public List<Map<String, Object>> issues() {
    return issues == null ? Collections.emptyList() : issues;
  }

  public List<String> accepted() {
    return accepted;
  }

  public Map<String, Object> details() {
    return details;
  }

  public String requestId() {
    return requestId;
  }

  public boolean retryable() {
    return retryable;
  }

  public String docUrl() {
    return docUrl;
  }

  private static final class Fields {
    final int status;
    final String code;
    String type;
    String message;
    String param;
    List<Map<String, Object>> issues;
    List<String> accepted;
    Map<String, Object> details;
    String requestId;
    boolean retryable;
    String docUrl;
    Throwable cause;

    Fields(int status, String code, String type) {
      this.status = status;
      this.code = code;
      this.type = type;
    }
  }
}

package dev.zernio.v2.client;

import java.util.regex.Pattern;

public final class Operation {
  private final String operationId;
  private final String method;
  private final String pathTemplate;
  private final boolean idempotencyRequired;
  private final CursorLocation cursorLocation;
  private final Pattern pathPattern;
  private final int pathParameterCount;

  Operation(
      String operationId,
      String method,
      String pathTemplate,
      boolean idempotencyRequired,
      CursorLocation cursorLocation) {
    this.operationId = operationId;
    this.method = method;
    this.pathTemplate = pathTemplate;
    this.idempotencyRequired = idempotencyRequired;
    this.cursorLocation = cursorLocation;
    this.pathPattern = Pattern.compile(templateToRegex(pathTemplate));
    this.pathParameterCount = pathTemplate.split("\\{", -1).length - 1;
  }

  public String operationId() {
    return operationId;
  }

  public String method() {
    return method;
  }

  public String pathTemplate() {
    return pathTemplate;
  }

  public boolean idempotencyRequired() {
    return idempotencyRequired;
  }

  public CursorLocation cursorLocation() {
    return cursorLocation;
  }

  int pathParameterCount() {
    return pathParameterCount;
  }

  boolean matches(String requestMethod, String rawPath) {
    return method.equalsIgnoreCase(requestMethod) && pathPattern.matcher(rawPath).matches();
  }

  private static String templateToRegex(String template) {
    StringBuilder regex = new StringBuilder();
    for (String part : template.split("(?=\\{)|(?<=\\})")) {
      regex.append(part.startsWith("{") ? "[^/]+" : Pattern.quote(part));
    }
    return regex.toString();
  }
}

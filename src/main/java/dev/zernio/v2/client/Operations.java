package dev.zernio.v2.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public final class Operations {
  private static final List<Operation> MOST_SPECIFIC_FIRST =
      readTable().stream()
          .sorted(Comparator.comparingInt(Operation::pathParameterCount))
          .collect(Collectors.toUnmodifiableList());

  private Operations() {}

  public static List<Operation> all() {
    return MOST_SPECIFIC_FIRST;
  }

  public static Optional<Operation> find(String method, String pathWithinApi) {
    return MOST_SPECIFIC_FIRST.stream().filter(op -> op.matches(method, pathWithinApi)).findFirst();
  }

  public static Optional<Operation> byId(String operationId) {
    return MOST_SPECIFIC_FIRST.stream()
        .filter(op -> op.operationId().equals(operationId))
        .findFirst();
  }

  private static List<Operation> readTable() {
    InputStream table = Operations.class.getResourceAsStream("operations.tsv");
    if (table == null) {
      throw new IllegalStateException("operations.tsv is missing from the zernio-sdk jar");
    }
    try (BufferedReader reader =
        new BufferedReader(new InputStreamReader(table, StandardCharsets.UTF_8))) {
      return reader.lines()
          .filter(row -> !row.isBlank())
          .map(Operation::fromTableRow)
          .collect(Collectors.toList());
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }
}

package dev.zernio.v2.client;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public final class Operations {
  private static final List<Operation> MOST_SPECIFIC_FIRST =
      OperationTable.OPERATIONS.stream()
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
}

package dev.zernio.v2.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.zernio.v2.ApiClient;
import dev.zernio.v2.ApiException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public final class Pages {
  private static final ObjectMapper MAPPER = ApiClient.createDefaultObjectMapper();

  private Pages() {}

  public static <P, T> Stream<T> items(PageFetcher<P> fetcher, Function<P, List<T>> data) {
    Iterable<T> iterable = () -> new ItemIterator<>(fetcher, data);
    return StreamSupport.stream(iterable.spliterator(), false);
  }

  static <P> P fetch(PageFetcher<P> fetcher, String cursor) {
    try {
      return fetcher.fetch(cursor);
    } catch (ApiException e) {
      throw ZernioV2Error.from(e);
    }
  }

  static String nextCursor(Object page) {
    JsonNode pagination = MAPPER.valueToTree(page).path("pagination");
    JsonNode next = pagination.path("nextCursor");
    if (!pagination.path("hasMore").asBoolean(false) || !next.isTextual() || next.asText().isEmpty()) {
      return null;
    }
    return next.asText();
  }

  private static final class ItemIterator<P, T> implements Iterator<T> {
    private final PageFetcher<P> fetcher;
    private final Function<P, List<T>> data;
    private final Set<String> seenCursors = new HashSet<>();
    private Iterator<T> current = Collections.emptyIterator();
    private String cursor;
    private boolean started;

    ItemIterator(PageFetcher<P> fetcher, Function<P, List<T>> data) {
      this.fetcher = fetcher;
      this.data = data;
    }

    @Override
    public boolean hasNext() {
      while (!current.hasNext() && hasMorePages()) {
        P page = fetch(fetcher, cursor);
        started = true;
        List<T> items = page == null ? null : data.apply(page);
        current = items == null ? Collections.emptyIterator() : items.iterator();
        cursor = page == null ? null : nextCursor(page);
      }
      return current.hasNext();
    }

    private boolean hasMorePages() {
      if (!started) {
        return true;
      }
      return cursor != null && seenCursors.add(cursor);
    }

    @Override
    public T next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }
      return current.next();
    }
  }
}

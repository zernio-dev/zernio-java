package dev.zernio.v2.client;

import dev.zernio.v2.ApiException;

@FunctionalInterface
public interface PageFetcher<P> {
  P fetch(String cursor) throws ApiException;
}

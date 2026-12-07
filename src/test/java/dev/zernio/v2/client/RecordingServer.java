package dev.zernio.v2.client;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

final class RecordingServer implements AutoCloseable {
  final List<Headers> requestHeaders = new ArrayList<>();
  final List<String> requestPaths = new ArrayList<>();
  private final HttpServer server;

  private RecordingServer(HttpServer server) {
    this.server = server;
  }

  static RecordingServer respondingWith(Reply reply) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    RecordingServer recording = new RecordingServer(server);
    server.createContext(
        "/",
        exchange -> {
          synchronized (recording) {
            recording.requestHeaders.add(exchange.getRequestHeaders());
            recording.requestPaths.add(exchange.getRequestURI().toString());
          }
          exchange.getRequestBody().readAllBytes();
          reply.headers.forEach(header -> exchange.getResponseHeaders().add(header[0], header[1]));
          exchange.getResponseHeaders().add("Content-Type", "application/json");
          byte[] body = reply.body.getBytes(StandardCharsets.UTF_8);
          exchange.sendResponseHeaders(reply.status, body.length == 0 ? -1 : body.length);
          try (OutputStream out = exchange.getResponseBody()) {
            out.write(body);
          }
        });
    server.start();
    return recording;
  }

  String baseUrl() {
    return "http://127.0.0.1:" + server.getAddress().getPort() + "/v2";
  }

  ZernioV2Client client() {
    return ZernioV2Client.builder().apiKey("sk_test").baseUrl(baseUrl()).build();
  }

  @Override
  public void close() {
    server.stop(0);
  }

  static final class Reply {
    final int status;
    final String body;
    final List<String[]> headers = new ArrayList<>();

    Reply(int status, String body) {
      this.status = status;
      this.body = body;
    }

    Reply header(String name, String value) {
      headers.add(new String[] {name, value});
      return this;
    }
  }
}

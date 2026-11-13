package web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** A REST-style round trip with only the JDK (HttpServer, HttpClient) plus Jackson for JSON. */
public class HttpDemo {
    record Greeting(String message) { }

    public static void main(String[] args) throws Exception {
        ObjectMapper json = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);   // port 0 = any free port
        server.createContext("/greet", exchange -> {
            String method = exchange.getRequestMethod();
            if (!method.equals("GET")) { exchange.sendResponseHeaders(405, -1); exchange.close(); return; }       // 405 Method Not Allowed
            String query = exchange.getRequestURI().getQuery();                                                    // name=Ann
            String name = query != null && query.startsWith("name=") ? query.substring(5) : null;
            if (name == null || name.isBlank()) { exchange.sendResponseHeaders(400, -1); exchange.close(); return; }  // 400 Bad Request
            byte[] body = json.writeValueAsBytes(new Greeting("Hello, " + name));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            try (var out = exchange.getResponseBody()) { out.write(body); }
        });
        server.start();
        try {
            String base = "http://127.0.0.1:" + server.getAddress().getPort();
            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> ok = client.send(HttpRequest.newBuilder(URI.create(base + "/greet?name=Ann")).GET().build(), HttpResponse.BodyHandlers.ofString());
            System.out.println(ok.statusCode() + " " + ok.headers().firstValue("Content-Type").orElse("?") + " " + ok.body());
            Greeting g = json.readValue(ok.body(), Greeting.class);
            System.out.println("parsed: " + g);

            System.out.println(client.send(HttpRequest.newBuilder(URI.create(base + "/greet")).GET().build(), HttpResponse.BodyHandlers.ofString()).statusCode());
            System.out.println(client.send(HttpRequest.newBuilder(URI.create(base + "/greet?name=Ann")).POST(HttpRequest.BodyPublishers.noBody()).build(), HttpResponse.BodyHandlers.ofString()).statusCode());
            System.out.println(client.send(HttpRequest.newBuilder(URI.create(base + "/nothing")).GET().build(), HttpResponse.BodyHandlers.ofString()).statusCode());
        } finally { server.stop(0); }
    }
}

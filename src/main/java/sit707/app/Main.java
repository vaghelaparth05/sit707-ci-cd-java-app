package sit707.app;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> home(exchange));
        server.createContext("/health", exchange -> health(exchange));

        server.start();

        System.out.println("SIT707 Java CI/CD application started on port " + port);
    }

    private static void home(HttpExchange exchange) throws IOException {
        String response = "SIT707 HD Task 7.2H Java CI/CD Application is running successfully.";
        sendResponse(exchange, response);
    }

    private static void health(HttpExchange exchange) throws IOException {
        String response = "Application health check passed.";
        sendResponse(exchange, response);
    }

    private static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());

        OutputStream outputStream = exchange.getResponseBody();
        outputStream.write(response.getBytes());
        outputStream.close();
    }
}
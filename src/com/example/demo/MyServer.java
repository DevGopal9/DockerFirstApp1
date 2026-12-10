
package com.example.demo;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.OutputStream;

public class MyServer {

    public static void main(String[] args) throws IOException {

    	int port = Integer.parseInt(
    		    System.getenv().getOrDefault("PORT", "8080")
    		);

    		HttpServer server = HttpServer.create(
    		    new InetSocketAddress("0.0.0.0", port), 0
    		);

        server.createContext("/", exchange -> {

            String response = """
                <html>
                <body>
                    <h1>Hello, Gopal Pawar here! 🚀</h1>
                    <h2>I am Happy to share that, that's My First Docker Website</h2>
                    <p>Java application is running!</p>
                </body>
                </html>
                """;

            exchange.getResponseHeaders()
                .set("Content-Type", "text/html; charset=UTF-8");

            byte[] bytes = response.getBytes("UTF-8");

            exchange.sendResponseHeaders(200, bytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.start();

        System.out.println("Server running on port 8080");
    }
}

package javatml.http;

import com.sun.net.httpserver.HttpServer;

import javatml.core.Page;
import javatml.utils.BrowserUtils;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashSet;
import java.util.Set;

public class ServerPages {

    private static final int DEFAULT_PORT = 3535;

    private final HttpServer server;
    private final int port;
    private final Set<String> routes;
    private final boolean openInBrowser;

    private boolean isRunning;

    public ServerPages() throws IOException {
        this.port = DEFAULT_PORT;
        this.routes = new HashSet<>();
        this.server = HttpServer.create(new InetSocketAddress(this.port), 0);
        this.isRunning = false;
        this.openInBrowser = true;
    }

    public void start() {
        if (isRunning) {
            System.out.println("Server is already running.");
            return;
        }

        if (routes.isEmpty()) {
            Page defaultPage = new Page();
            defaultPage.setTitle("Default Page");
            defaultPage.addContent(new javatml.core.Paragraph("Welcome to the default page! Try adding some content."));
            addPage("/", defaultPage);
        }

        server.setExecutor(null);
        server.start();
        isRunning = true;
        System.out.println("Server started on port: " + port);

        String path = routes.contains("/") ? "/" : routes.iterator().next();

        if (openInBrowser) {
            BrowserUtils.openInBrowser("http://localhost:" + port + path);
        }
    }

    public void addPage(String path, Page page) {
        if (isRunning) {
            System.out.println("Cannot add page while server is running. Please stop the server first.");
            return;
        }

        if (path == null || path.isEmpty()) {
            System.out.println("Path cannot be null or empty.");
            return;
        }

        if (!path.startsWith("/")) {
            path = "/" + path;
        } else {
            path = path.replaceAll("/+", "/");
        }

        if (routes.contains(path)) {
            System.out.println("Route already exists: " + path);
            return;
        }

        server.createContext(path, exchange -> {
            String htmlContent = page.buildHtml();
            sendResponse(exchange, htmlContent);
        });

        this.routes.add(path);
    }

    private static void sendResponse(HttpExchange exchange, String html) throws IOException {
        byte[] bytes = html.getBytes();
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}

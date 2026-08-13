package javatml.serves;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashSet;
import java.util.Set;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import javatml.core.Page;
import javatml.core.Paragraph;
import javatml.utils.BrowserUtils;
import javatml.utils.Tracer;

/**
 * ServerPages
 * 
 * HTTP server implementation for serving dynamically generated HTML pages.
 * Built on Java's {@code HttpServer} (com.sun.net.httpserver), this class
 * provides a lightweight web server for development and prototyping purposes.
 * 
 * <h2>Features</h2>
 * <ul>
 *   <li>Serve multiple HTML pages from a single {@link Page} object</li>
 *   <li>Automatic browser opening on server start</li>
 *   <li>Route registration via {@link #append(String, Page)}</li>
 *   <li>Default page generation if no routes defined</li>
 *   <li>Input validation for paths and routes</li>
 * </ul>
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * // Create and configure server
 * ServerPages server = new ServerPages();
 * 
 * // Add custom pages
 * Page home = new Page().setTitle("Home");
 * home.addContent(new Paragraph("Welcome to my site!"));
 * server.append("/", home);
 * 
 * Page about = new Page().setTitle("About");
 * about.addContent(new Paragraph("About us content..."));
 * server.append("/about", about);
 * 
 * // Start the server (opens browser automatically)
 * server.start();
 * }</pre>
 * 
 * <h2>Important Notes</h2>
 * <ul>
 *   <li><strong>Thread Safety:</strong> Pages cannot be added while the server is running.
 *       Call {@link #stop()} before modifying routes.</li>
 *   <li><strong>Path Normalization:</strong> Paths are automatically normalized:
 *       <ul>
 *         <li>Missing leading slash added ({@code "about"} → {@code "/about"})</li>
 *         <li>Multiple slashes collapsed ({@code "//about//page"} → {@code "/about/page"})</li>
 *       </ul>
 *   </li>
 *   <li><strong>Default Port:</strong> Uses port {@value DEFAULT_PORT} (3535) by default</li>
 *   <li><strong>Duplicate Routes:</strong> Attempting to register an existing route logs a warning</li>
 * </ul>
 * 
 * @author Timëo Soeur
 * @version 1.0
 * @since 2026
 */
public class ServerPages extends ServingPagesBase {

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

    @Override
    public void run() {
        if (isRunning) {
            Tracer.ERROR("Server is already running.");
            return;
        }

        if (routes.isEmpty()) {
            Page defaultPage = new Page();
            defaultPage.setTitle("Default Page");
            defaultPage.addContent(new Paragraph("Welcome to the default page! Try adding some content."));
            append("/", defaultPage);
        }

        server.setExecutor(null);
        server.start();
        isRunning = true;
        Tracer.INFO("Server started on port: " + port);

        String path = routes.contains("/") ? "/" : routes.iterator().next();

        if (openInBrowser) {
            BrowserUtils.openInBrowser("http://localhost:" + port + path);
        }
    }

    @Override
    public void append(String path, Page page) {
        if (isRunning) {
            Tracer.ERROR("Cannot add page while server is running. Please stop the server first.");
            return;
        }

        if (path == null || path.isEmpty()) {
            Tracer.ERROR("Path cannot be null or empty.");
            return;
        }

        if (!path.startsWith("/")) {
            path = "/" + path;
        } else {
            path = path.replaceAll("/+", "/");
        }

        if (routes.contains(path)) {
            Tracer.ERROR("Route already exists: " + path);
            return;
        }

        server.createContext(path, exchange -> {
            // String htmlContent = page.buildHtml(); TODO
            // sendResponse(exchange, htmlContent);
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

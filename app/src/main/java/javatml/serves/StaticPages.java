package javatml.serves;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import javatml.core.Page;
import javatml.utils.BrowserUtils;
import javatml.utils.HtmlFileUtils;
import javatml.utils.HtmlPathCleaner;
import javatml.utils.ResourceLoader;
import javatml.utils.Tracer;

/**
 * StaticPages
 * 
 * This class generates all HTML pages from a single source file.
 * It uses JavaScript to manage page separation and navigation.
 * Features:
 * - Single-file HTML generation
 * - Auto-injectable customizable header component
 * - Client-side page switching via element identifiers (IDs)
 */
public class StaticPages extends ServingPagesBase {

    private final Map<String, Page> pages;

    public StaticPages() {
        this.pages = new LinkedHashMap<>();
    }

    @Override
    public void append(String path, Page page) {
        String cleanPath = HtmlPathCleaner.clean(path);

        if (this.pages.containsKey(cleanPath)) {
            Tracer.ERROR(String.format("Could not add '%s' : already exists.", path));
            return;
        }

        this.pages.put(cleanPath, page);
    }

    @Override
    public void run() {
        // get an available directory
        Optional<Page> maybeFirst = this.pages.values().stream().findFirst();
        if (maybeFirst.isEmpty()) {
            Tracer.ERROR("Does not contains page.");
            return;
        }
        Page first = maybeFirst.get();

        Path path = HtmlFileUtils.createTempDirectory();
        String template = HtmlFileUtils.getTemplate();

        // inject main
        StringBuilder builder = new StringBuilder();
        pages.forEach((name, page) -> {
            builder.append(page.buildMain());
        });
        template = template.replace("%MAIN%", builder.toString());

        // inject head with files
        String head = String.format("""
                <title>%s</title>
                <link rel="stylesheet" href="css/styles.css">
                <script src="js/script.js" defer></script>
                """, first.getTitle());
        template = template.replace("%HEAD%", head);

        // move css file or copy it if it was given
        try {
            Path cssPath = Files.createDirectories(path.resolve("css"));
            ResourceLoader.copyResourceToFile("css/styles.css", cssPath.resolve("styles.css"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // generate js file
        // TODO

        // create and open
        File file = HtmlFileUtils.writeToFile(path.resolve("index.html"), template);
        BrowserUtils.openInBrowser(file.toURI().toString());
    }

}

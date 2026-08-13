package javatml.serves;

import java.io.Console;
import java.io.File;
import java.nio.file.Path;
import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import javatml.core.Page;
import javatml.utils.BrowserUtils;
import javatml.utils.HtmlFileUtils;
import javatml.utils.HtmlPathCleaner;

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
            System.out.printf("Could not add '%s' : already exists.", path);
            return;
        }

        this.pages.put(cleanPath, page);
    }

    @Override
    public void run() {
        // get an available directory
        Optional<Page> maybeFirst = this.pages.values().stream().findFirst();
        if (maybeFirst.isEmpty()) {
            System.out.println("Does not contains page.");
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
        
        // inject header and JS
        String head = String.format("""
                <title>%s</title>
                """, first.getTitle(), this.styles);

        template.replace("%HEAD%", head);
        
        // create and open
        File file = HtmlFileUtils.writeToFile(path.resolve("index.html"), template);
        BrowserUtils.openInBrowser(file.toURI().toString());
    }

}

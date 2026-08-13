package javatml.serves;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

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
        this.pages = new HashMap<>();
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
        Path file = HtmlFileUtils.createTempDirectory();

        // inject header and JS

        // inject body

        String htmlContent = buildHtml("");
        Path dir = HtmlFileUtils.createTempDirectory();
        File file = HtmlFileUtils.writeToFile(Path.of(dir, "javatml"), htmlContent);
        BrowserUtils.openInBrowser(file.toURI().toString());
    }

}

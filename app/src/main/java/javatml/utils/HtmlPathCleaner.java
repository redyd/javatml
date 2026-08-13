package javatml.utils;

public class HtmlPathCleaner {
    
    public static String clean(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "id";
        }
        
        String cleaned = input.replaceAll("[^a-zA-Z0-9_:.\\-]", "-");
        
        cleaned = cleaned.replaceAll("^[^a-zA-Z]+", "");
        
        if (cleaned.isEmpty()) {
            return "id";
        }
        
        cleaned = cleaned.replaceAll("-+", "-");
        
        cleaned = cleaned.replaceAll("^[-_]+|[-_]$", "");
        
        return cleaned;
    }
    
}


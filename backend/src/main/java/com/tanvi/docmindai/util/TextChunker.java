package com.tanvi.docmindai.util;

import java.util.ArrayList;
import java.util.List;

public class TextChunker {

    private TextChunker() {
        // Utility class
    }

    public static List<String> chunkText(String text, int chunkSize) {

        List<String> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        // Clean extra spaces
        text = text.replaceAll("\\s+", " ").trim();

        int overlap = 200;
        int start = 0;

        while (start < text.length()) {

            int end = Math.min(start + chunkSize, text.length());

            // Try to split at a sentence or word boundary
            if (end < text.length()) {

                int lastPeriod = text.lastIndexOf(".", end);
                int lastSpace = text.lastIndexOf(" ", end);

                int split = Math.max(lastPeriod, lastSpace);

                if (split > start) {
                    end = split + 1;
                }
            }

            String chunk = text.substring(start, end).trim();

            if (!chunk.isBlank()) {
                chunks.add(chunk);
            }

            // Exit after processing the final chunk
            if (end == text.length()) {
                break;
            }

            // Move forward with overlap
            start = Math.max(end - overlap, 0);
        }

        return chunks;
    }
}
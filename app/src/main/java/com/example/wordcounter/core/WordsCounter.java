package com.example.wordcounter.core;

public class WordsCounter implements MetricCounter {
    @Override
    public int count(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        String[] parts = trimmed.split("[\\s,\\.]+");
        int c = 0;
        for (String p : parts) if (!p.isEmpty()) c++;
        return c;
    }
}


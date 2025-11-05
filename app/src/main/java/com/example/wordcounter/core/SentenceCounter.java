package com.example.wordcounter.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SentenceCounter implements MetricCounter {
    private static final Pattern ENDING = Pattern.compile("[.!?]+");
    @Override
    public int count(String text) {
        Matcher m = ENDING.matcher(text);
        int c = 0;
        while (m.find()) c++;
        return c;
    }
}

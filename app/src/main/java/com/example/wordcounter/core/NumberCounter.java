package com.example.wordcounter.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberCounter implements MetricCounter {
    private static final Pattern NUM = Pattern.compile("\\d+");
    @Override
    public int count(String text) {
        Matcher m = NUM.matcher(text);
        int c = 0;
        while (m.find()) c++;
        return c;
    }
}

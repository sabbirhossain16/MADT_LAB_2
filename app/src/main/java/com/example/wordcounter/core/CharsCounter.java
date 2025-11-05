package com.example.wordcounter.core;

public class CharsCounter implements MetricCounter {
    @Override
    public int count(String text) {
        return text.length();
    }
}

package com.adirvic;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Solution {

    public String hello(String name) {
        return "Hello, " + name + "!";
    }

    public String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }

    public List<String> topThreeWords(String text) {
        if (text == null || text.isBlank()) {
            return new ArrayList<>();
        }

        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String word : text.toLowerCase().split("[^\\p{L}\\p{N}']+")) {
            String cleaned = word.replaceAll("^'+|'+$", "");
            if (!cleaned.isEmpty()) {
                counts.merge(cleaned, 1, Integer::sum);
            }
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort(Map.Entry.<String, Integer>comparingByValue().reversed()
                .thenComparing(Map.Entry.comparingByKey()));

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(3, entries.size()); i++) {
            result.add(entries.get(i).getKey());
        }
        return result;
    }
}

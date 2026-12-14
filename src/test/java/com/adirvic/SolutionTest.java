package com.adirvic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void shouldSayHello() {
        assertEquals("Hello, Taller!", solution.hello("Taller"));
    }

    @Test
    void shouldReturnTopThreeWordsWithAlphabeticalTieBreak() {
        String text = "The cat and the dog. The END, and the cat!";
        assertEquals(List.of("the", "and", "cat"), solution.topThreeWords(text));
    }

    @Test
    void shouldReturnEmptyListForNullOrBlankText() {
        assertEquals(List.of(), solution.topThreeWords(null));
        assertEquals(List.of(), solution.topThreeWords("   "));
    }
}

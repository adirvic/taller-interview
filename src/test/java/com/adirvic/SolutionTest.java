package com.adirvic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void shouldSayHello() {
        assertEquals("Hello, Taller!", solution.hello("Taller"));
    }
}

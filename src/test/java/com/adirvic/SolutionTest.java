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

}

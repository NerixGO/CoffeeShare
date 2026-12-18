package com.nerixgo.coffeeshare.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VersionTest {
    @Test
    void versionIsCorrect() {
        assertEquals("0.1.0", Version.VALUE);
    }
}

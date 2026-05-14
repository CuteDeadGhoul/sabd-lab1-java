package org.example.lab1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class StringObfuscatorTest {
    @Test
    void shouldRestoreOriginalTextAfterObfuscation() {
        String original = "Lokesh Gupta 111 Russia";
        String obfuscated = StringObfuscator.obfuscate(original);
        String restored = StringObfuscator.deobfuscate(obfuscated);

        assertNotEquals(original, obfuscated);
        assertEquals(original, restored);
    }
}

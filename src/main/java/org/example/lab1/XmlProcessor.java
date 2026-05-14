package org.example.lab1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class XmlProcessor {

    public static void process(String input, String output, boolean obfuscate) throws IOException {
        String xml = Files.readString(Path.of(input), StandardCharsets.UTF_8);

        String result;

        if (obfuscate) {
            result = StringObfuscator.obfuscate(xml);
        } else {
            result = StringObfuscator.deobfuscate(xml);
        }

        Files.writeString(Path.of(output), result, StandardCharsets.UTF_8);

        System.out.println("Done: " + (obfuscate ? "obfuscate" : "deobfuscate"));
        System.out.println("Input: " + input);
        System.out.println("Output: " + output);
    }
}
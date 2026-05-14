package org.example.lab1;

public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.out.println("Usage: obfuscate|deobfuscate input.xml output.xml");
            return;
        }

        String mode = args[0];
        String input = args[1];
        String output = args[2];

        if (mode.equalsIgnoreCase("obfuscate")) {
            XmlProcessor.process(input, output, true);
        } else if (mode.equalsIgnoreCase("deobfuscate")) {
            XmlProcessor.process(input, output, false);
        } else {
            System.out.println("Unknown mode");
        }
    }
}
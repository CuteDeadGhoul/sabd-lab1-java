package org.example.lab1;

public class StringObfuscator {

    private static final String SOURCE =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final String TARGET =
            "Q5A8ZWS0XEDC6RFVT9GBY4HNU3J2MI1KO7LPqazwsxedcrfvtgbyhnujmikolp123456789";

    public static String obfuscate(String text) {
        return translate(text, SOURCE, TARGET);
    }

    public static String deobfuscate(String text) {
        return translate(text, TARGET, SOURCE);
    }

    private static String translate(String text, String from, String to) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            int index = from.indexOf(c);

            if (index >= 0) {
                result.append(to.charAt(index));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}
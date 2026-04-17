package com._bit.shortener.constant;

public class Rng {
    public static final int SHORTENER_MULTIPLIER = 267786057;
    public static final int ALL_COMBINATION = 916132832;

    public static String toShortenedCode(int decimal) {
        if (decimal == 0) return "0";

        String codeChars = "aJtApvh3SxnguiBVZYPHCEW59dDsbFol6kfz8Q1M0yT7wNmrROLXGcIKqUe4j2";
        StringBuilder codeBuilder = new StringBuilder();

        while (decimal > 0) {
            int remainder = decimal % 62;
            codeBuilder.insert(0, codeChars.charAt(remainder));
            decimal = decimal / 62;
        }

        return codeBuilder.toString();
    }

    public static String calculateCode(int id) {
        int modded = (id * SHORTENER_MULTIPLIER) % ALL_COMBINATION;
        return toShortenedCode(modded);
    }
}

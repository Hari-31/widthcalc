package com.example.widthcalc;

import java.util.Map;

public class WidthCalculatorService {

    public static double calculateWidth(String input, FontSeries series) {
        if (input == null || input.isEmpty()) return 0;

        Map<Character, Spacing> map = (series == FontSeries.C)
            ? LetterSpacingData.SERIES_C
            : LetterSpacingData.SERIES_D;

        double total = 0.0;

        for (char c : input.toCharArray()) {
            Spacing spacing = map.get(c);
            if (spacing != null) {
                total += spacing.total();
            }
        }

        // Subtract left of first and right of last
        char first = input.charAt(0);
        char last = input.charAt(input.length() - 1);

        if (map.containsKey(first)) {
            total -= map.get(first).left;
        }
        if (map.containsKey(last)) {
            total -= map.get(last).right;
        }

        return total;
    }
}

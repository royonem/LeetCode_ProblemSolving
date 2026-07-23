package problems;

import java.util.LinkedHashMap;
import java.util.Map;

public class LeetCode_12_IntegerRoman {

    // intuition multiple 'ifs'
    public static String intToRomanManual(int num) {
        StringBuilder roman = new StringBuilder();

        // Thousand Check
        if (num > 999) {
            int thousand = num / 1000;
            while (thousand >= 1) {
                roman.append("M");
                thousand--;
                num -= 1000;
            }
        }
        // Five Hundred Check
        if (num > 899) {
            roman.append("C");
            roman.append("M");
            num %= 100;
        } else if (num > 499) {
            roman.append("D");
            num -= 500;
            int hundred = num / 100;
            while (hundred >= 1) {
                roman.append("C");
                hundred--;
                num -= 100;
            }
        } else if (num > 399) {
            roman.append("C");
            roman.append("D");
            num -= 400;
        } else if (num > 99) {
            int hundred = num / 100;
            while (hundred >= 1) {
                roman.append("C");
                hundred--;
                num -= 100;
            }
        }
        // Fifty Check
        if (num > 89) {
            roman.append("X");
            roman.append("C");
            num %= 10;
        } else if (num > 49) {
            roman.append("L");
            num -= 50;
            int tens = num / 10;
            while (tens >= 1) {
                roman.append("X");
                tens--;
                num -= 10;
            }
        } else if (num > 39) {
            roman.append("X");
            roman.append("L");
            num -= 40;
        } else if (num > 9) {
            int tens = num / 10;
            while (tens >= 1) {
                roman.append("X");
                tens--;
                num -= 10;
            }
        }
        // Single Digit Check
        if (num == 9) {
            roman.append("I");
            roman.append("X");
        } else if (num > 4) {
            roman.append("V");
            num -= 5;
            while (num >= 1) {
                roman.append("I");
                num--;
            }
        } else if (num == 4) {
            roman.append("I");
            roman.append("V");
        } else {
            while (num >= 1) {
                roman.append("I");
                num--;
            }
        }
        return roman.toString();
    }

    // Linked Hashmap Variant
    public static String intToRoman(int num) {
        Map<Integer, String> romanMap = new LinkedHashMap<>();
        romanMap.put(1000, "M");
        romanMap.put(900, "CM");
        romanMap.put(500, "D");
        romanMap.put(400, "CD");
        romanMap.put(100, "C");
        romanMap.put(90, "XC");
        romanMap.put(50, "L");
        romanMap.put(40, "XL");
        romanMap.put(10, "X");
        romanMap.put(9, "IX");
        romanMap.put(5, "V");
        romanMap.put(4, "IV");
        romanMap.put(1, "I");

        StringBuilder roman = new StringBuilder();
        for (Map.Entry<Integer, String> entry : romanMap.entrySet()) {
            while (num >= entry.getKey()) {
                roman.append(entry.getValue());
                num -= entry.getKey();
            }
        }
        return roman.toString();
    }

    public static String intToRomanArrays(int num) {
        int[] values =  {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder roman = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                roman.append(symbols[i]);
                num -= values[i];
            }
        }
        return roman.toString();
    }
}

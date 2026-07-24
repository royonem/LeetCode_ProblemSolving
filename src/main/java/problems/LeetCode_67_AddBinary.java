package problems;

import static java.lang.Character.getNumericValue;

// Given two binary strings a and b, return their sum as a binary string.
// 11 + 1 = 100, 1010 + 1011 = 10101, 1001 + 10 = 1011, // 10011 + 110 = 11001 + 011 = 10011
// binary math rules : 1 + 1 = 10, 0 + 0 = 0, 1 + 0 = 1, 1 + 1 + 1 = 11

public class LeetCode_67_AddBinary {

    // Original Code (passed, took 1 hour)
    /* public static String addBinaryOld(String a, String b) {
        String reverseA = new StringBuilder(a).reverse().toString();
        String reverseB = new StringBuilder(b).reverse().toString();
        System.out.println("reverseA = " + reverseA);
        System.out.println("reverseB = " + reverseB);
        StringBuilder reverseC = new StringBuilder();
        int longStringSize = Math.max(a.length(), b.length());

        int carry = 0;

        for (int i = 0; i < longStringSize; i++) {
            if (i >= reverseA.length()) {
                int bDigit = reverseB.charAt(i) - '0';
                if (bDigit + carry == 2) {
                    reverseC.append(0);
                    carry = 1;
                } else if (bDigit + carry == 1) {
                    reverseC.append(1);
                    carry = 0;
                } else {
                    reverseC.append(0);
                    carry = 0;
                }
            } else if (i >= reverseB.length()) {
                int aDigit = reverseA.charAt(i) - '0';
                if (aDigit + carry == 2) {
                    reverseC.append(0);
                    carry = 1;
                } else if (aDigit + carry == 1) {
                    reverseC.append(1);
                    carry = 0;
                } else {
                    reverseC.append(0);
                    carry = 0;
                }
            } else {
                int aDigit = reverseA.charAt(i) - '0';
                int bDigit = reverseB.charAt(i) - '0';

                if (aDigit + bDigit + carry == 0) {
                    reverseC.append(0);
                } else if (aDigit + bDigit + carry == 1) {
                    reverseC.append(1);
                    carry = 0;
                } else if (aDigit + bDigit + carry == 2) {
                    reverseC.append(0);
                    carry = 1;
                } else if (aDigit + bDigit + carry == 3) {
                    reverseC.append(1);
                    carry = 1;
                }
            }
        }
        if (carry == 1) {
            reverseC.append(1);
        }
        return reverseC.reverse().toString();
    }
     */

    // New Code, Organized and Cleaner with Reverse String
    public static String addBinaryReverse(String a, String b) {
        String reverseA = new StringBuilder(a).reverse().toString();
        String reverseB = new StringBuilder(b).reverse().toString();
        StringBuilder reverseC = new StringBuilder();
        int longStringSize = Math.max(a.length(), b.length());
        int carry = 0;
        int aDigit = 0;
        int bDigit = 0;

        for (int i = 0; i < longStringSize; i++) {
            if (i >= reverseA.length()) {
                bDigit = reverseB.charAt(i) - '0';
                aDigit = 0;
            } else if (i >= reverseB.length()) {
                aDigit = reverseA.charAt(i) - '0';
                bDigit = 0;
            } else {
                aDigit = reverseA.charAt(i) - '0';
                bDigit = reverseB.charAt(i) - '0';
            }

            if (aDigit + bDigit + carry == 0) {
                reverseC.append(0);
            } else if (aDigit + bDigit + carry == 1) {
                reverseC.append(1);
                carry = 0;
            } else if (aDigit + bDigit + carry == 2) {
                reverseC.append(0);
                carry = 1;
            } else if (aDigit + bDigit + carry == 3) {
                reverseC.append(1);
                carry = 1;
            }
        }
        if (carry == 1) {
            reverseC.append(1);
        }
        return reverseC.reverse().toString();
    }

    // New Code without Reverse
    public static String addBinary(String a, String b) {
        StringBuilder c = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0) {
            int aDigit = (i >= 0) ? a.charAt(i) - '0' : 0;
            int bDigit = (j >= 0) ? b.charAt(j) - '0' : 0;

            int sum = aDigit + bDigit + carry;
            c.append(sum % 2);
            carry = sum / 2;
            i--;
            j--;
        }
        return carry == 1 ? c.append(1).reverse().toString() : c.reverse().toString();
    }
}

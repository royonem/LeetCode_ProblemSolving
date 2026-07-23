package problems;

import java.util.ArrayDeque;
import java.util.Deque;

import static java.lang.Long.valueOf;

public class LeetCode_7_ReverseInteger {

    // Stack Version
    public static int reverseStack(int x) {
        String xString = String.valueOf(Math.abs((long) x));

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < xString.length(); i++) {
            stack.push(xString.charAt(i));
        }

        StringBuilder builder = new StringBuilder();
        while (!stack.isEmpty()) {
            builder.append(stack.pop());
        }

        long reversedValue = Long.parseLong(builder.toString());
        if (reversedValue > Integer.MAX_VALUE || reversedValue < Integer.MIN_VALUE) {
            return 0;
        }
        return x < 0 ? (int) -reversedValue : (int) reversedValue;
    }

    // Math Methods For Only
    public static int reverseFor(int x) {
        int digits;
        if (x == 0) {
            digits = 1;
        } else {
            digits = (int) Math.log10(Math.abs((long) x)) + 1;
        }

        long absoluteLong = Math.abs((long) x);
        long newNum = 0L;
        for (int n = 0; n < digits; n++) {
            newNum *= 10;
            long incoming = absoluteLong % ((long) Math.pow(10, n + 1));
            incoming /= (long) Math.pow(10, n);
            newNum += incoming;
        }

        if (newNum > Integer.MAX_VALUE || newNum < Integer.MIN_VALUE) {
            return 0;
        }
        return x < 0 ? (int) -newNum : (int) newNum;
    }

    // Math Methods using While
    public static int reverse(int x) {
        long absX = Math.abs((long) x);
        long newNum = 0L;
        int n = 0;
        while (absX > 0) {
            long digit = absX % 10;
            newNum = (newNum * 10) + digit;
            absX /= 10;
        }

        if (newNum > Integer.MAX_VALUE) {
            return 0;
        }
        return x < 0 ? (int) -newNum : (int) newNum;
    }
}

package problems;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;

public class LeetCode_66_PlusOne {

    // Original Intuition Code
    public int[] plusOneOG(int[] digits) {
        int i = digits.length - 1;
        boolean carry = false;
        boolean first = true;
        ArrayList<Integer> list = new ArrayList<>();

        while (i >= 0) {
            boolean nine = digits[i] == 9;
            if (first && nine) {
                carry = true;
                list.add(0);
            } else if (first) {
                list.add(digits[i] + 1);
            } else if (carry && nine) {
                list.add(0);
            } else if (carry) {
                list.add(digits[i] + 1);
                carry = false;
            } else {
                list.add(digits[i]);
            }
            first = false;
            i--;
        }
        if (carry) list.add(1);
        Collections.reverse(list);
        return list.stream().mapToInt(k -> k).toArray();
    }

    // Trying for shorter cleaner code
    public int[] plusOneClean(int[] digits) {
        int i = digits.length - 1;
        int carry = 0;
        ArrayList<Integer> list = new ArrayList<>();

        if (digits[i] == 9) {
            list.add(0);
            carry = 1;
        } else {
            list.add(digits[i] + 1);
        }
        i--;

        while (i >= 0) {
            int sum = carry + digits[i];
            list.add(sum % 10);
            carry = sum / 10;
            i--;
        }
        if (carry == 1) list.add(1);
        Collections.reverse(list);
        return list.stream().mapToInt(k -> k).toArray();
    }

    // Directly to Array
    public int[] plusOne(int[] digits) {
        int i = digits.length - 1;
        int carry = 0;
        int first = 1;

        while (i >= 0) {
            int sum = carry + digits[i] + first;
            digits[i] = sum % 10;
            if (digits[i] < 9 && digits[i] != 0) {
                return digits;
            }
            carry = sum / 10;
            first = 0;
            i--;
        }
        if (carry == 1) {
            int[] biggerArray = new int[digits.length + 1];
            biggerArray[0] = 1;
            return biggerArray;
        }
        return digits;
    }

    // Trying to Create Ideal from Memory
    public int[] plusOneIdeal(int[] digits) {
        int i = digits.length - 1;
        while (i >= 0) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
            i--;
        }
        int[] biggerArray = new int[digits.length + 1];
        biggerArray[0] = 1;
        return biggerArray;
    }
}

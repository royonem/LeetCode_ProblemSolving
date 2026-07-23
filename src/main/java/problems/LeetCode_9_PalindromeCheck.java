package problems;

public class LeetCode_9_PalindromeCheck {

    // first gut version
    public static boolean isPalindromeFirst(int x) {
        if (x < 0) {
            return false;
        }
        String stringX = String.valueOf(x);
        int right = stringX.length() - 1;
        for (int left = 0; left < stringX.length() / 2; left++, right--) {
            if (stringX.charAt(left) != stringX.charAt(right)) {
                return false;
            }
        }
        return true;
    }

    // second polished version math only
    public static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reversedHalf = 0;
        while (x > reversedHalf) {
            int digit = x % 10;
            reversedHalf = (reversedHalf * 10) + digit;
            System.out.println("reversed half = " + reversedHalf);
            x /= 10;
            System.out.println("x = " + x);
        }
        return x == reversedHalf || x == reversedHalf / 10;
    }
}

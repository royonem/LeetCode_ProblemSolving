package problems;
/*
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters
and removing all non-alphanumeric characters, it reads the same forward and backward.
Alphanumeric characters include letters and numbers.
Given a string s, return true if it is a palindrome, or false otherwise.
 */

import java.util.Locale;

// Solved in 8 minutes albeit some syntax help (replace All) not optimal speed but solved quickly
// for optimal speed try using !Character.isLetterOrDigit next time
public class LeetCode_125_ValidPalindrome {
    public boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        if (cleaned.isEmpty()) {
            return true;
        }
        int right = cleaned.length() - 1;
        for (int i = 0; i <= cleaned.length() / 2; i++) {
            if (cleaned.charAt(i) != cleaned.charAt(right)) {
                return false;
            }
            right--;
        }
        return true;
     }
}

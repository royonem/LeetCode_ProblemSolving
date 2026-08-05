package problems.math;

/*
Classified easy but probably more medium.
Thought process: Just using a substring comparison probably doesn't work although I tried it.
Would I have to use two pointers here? Recursion? This is an array/string problem so I doubt it?
I should probably find the divisor for each string first. I think I need to use slow and fast pointers here?
*/
/*
For two strings s and t, we say "t divides s" if and only if s = t + t + t + ... + t + t
(i.e., t is concatenated with itself one or more times).
Given two strings str1 and str2, return the largest string x such that x divides both str1 and str2.
Example 1:
Input: str1 = "ABCABC", str2 = "ABC"
Output: "ABC"
Example 2:
Input: str1 = "ABABAB", str2 = "ABAB"
Output: "AB"
Example 3:
Input: str1 = "LEET", str2 = "CODE"
Output: ""
Example 4:
Input: str1 = "AAAAAB", str2 = "AAA"
Output: ""
 */
public class X_LeetCode_1071_GreatestCommonDivisorString {
    /*
    Cheated. Consider it as incomplete for now.
    How could I not think of the fact that the two strings added together
    needed to be the same for them to have a divisor.
    */
    public static String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        int divisor = gcd(str1.length(), str2.length());
        return str1.substring(0, divisor);
    }

    public static int gcd(int a, int b) {
        int small = Math.min(a, b);
        int big = Math.max(a, b);
        while (small != 0) {
            int remainder = big % small;
            big = small;
            small = remainder;
        }
        return big;
    }
}

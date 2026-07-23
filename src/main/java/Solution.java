
import java.util.Arrays;

import static problems.LeetCode_10_ExpressionMatching.isMatch;
import static problems.LeetCode_14_LongestCommonPrefix.longestCommonPrefix;

class Solution {
    // Unsolved: 10
    public static void main(String[] args) {
        String[] strs = {"great", "gregory", "grendma", "greesome"};
        String[] strs1 = {"ab", "a", "cd"};
        String[] strs2 = {"dog", "rea", "bat"};

        System.out.println("test input = " + Arrays.toString(strs1));

        String result = longestCommonPrefix(strs1);

        System.out.println("test result = " + result);
    }
}

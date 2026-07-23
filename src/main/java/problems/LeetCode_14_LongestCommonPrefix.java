package problems;

/*
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".
 */
public class LeetCode_14_LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        String string1 = strs[0];
        if (string1.isEmpty()) {
            return "";
        }
        if (strs.length == 1) {
            return string1;
        }

        int prefixCounter = 0;
        boolean match = true;

        // for inside while
        while (match && prefixCounter < string1.length()) {
            for (String str : strs) {
                if (str.length() <= prefixCounter) {
                    match = false;
                    break;
                }
                if (str.charAt(prefixCounter) != string1.charAt(prefixCounter)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                prefixCounter++;
            }
        }

        if (prefixCounter == 0) {
            return "";
        }
        return string1.substring(0, prefixCounter);
    }
}

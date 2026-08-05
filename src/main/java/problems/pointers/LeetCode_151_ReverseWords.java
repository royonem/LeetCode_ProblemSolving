package problems.pointers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Given an input string s, reverse the order of the words.
A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.
Return a string of the words in reverse order concatenated by a single space.
Note that s may contain leading or trailing spaces or multiple spaces between two words.
The returned string should only have a single space separating the words. Do not include any extra spaces.
 */
/*
Thought Process:
StringBuilder and hashmaps?
I think this is two pointers too. Just from the same end this time.
I won't use hashmaps yet, maybe will use like Arrays.
 */
public class LeetCode_151_ReverseWords {

    // Works just highly inefficient. Improved it by reordering the code.
    public String reverseWords(String s) {
        StringBuilder builder = new StringBuilder();
        List<String> words = getStrings(s);
        Collections.reverse(words);
        for (String word : words) {
            builder.append(word);
            builder.append(" ");
        }
        return builder.toString().stripTrailing();
    }

    private static List<String> getStrings(String s) {
        List<String> words = new ArrayList<>();
        int left = 0;
        int right = 1;
        while (right <= s.length()) {
            if (s.charAt(left) == ' ') {
                left++;
                right++;
                continue;
            }
            if (right == s.length() || s.charAt(right) == ' ') {
                words.add(s.substring(left, right));
                left = right + 1;
                right = right + 1;
            }
            right++;
        }
        return words;
    }
}

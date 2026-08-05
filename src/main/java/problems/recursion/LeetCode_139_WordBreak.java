package problems.recursion;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Given a string s and a dictionary of strings wordDict,
return true if s can be segmented into a space-separated sequence of one or more dictionary words.
Note that the same word in the dictionary may be reused multiple times in the segmentation.
Example 1:
Input: s = "leetcode", wordDict = ["leet","code"]
Output: true
Explanation: Return true because "leetcode" can be segmented as "leet code".
Example 2:
Input: s = "applepenapple", wordDict = ["apple","pen"]
Output: true
Explanation: Return true because "applepenapple" can be segmented as "apple pen apple".
Note that you are allowed to reuse a dictionary word.
Example 3:
Input: s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
Output: false
 */
/*
Thought Process: I was breezing through this, and it seemed too easy until I reached the wrinkle.
Two words in the dictionary can be nearly identical with 1 letter off and throw off the code.
Now, how can I fix this? I'm thinking I need to start from big to small instead of small to big.
I think this is another two pointer method. Okay now I'm confused.
I drew a visualization of big to small and ran into another wrinkle. Basically it doesn't work.
Now I have to think of something else.

I think I do basically have to check if the output is false on first check, check again in a different way.
Man this is tougher than I thought. But maybe I can modify my first method.
Man...I think this is recursion. That's what my brain thought at first but I wasn't sure.
Ugh, let's try it i guess. I did put in a lot of worked and deepened my understanding of recursion.
However, I still needed some assistance and this wasn't fully solved by myself.
Most notably, the use of memos was something I never saw or tried before.
 */
public class LeetCode_139_WordBreak {
    // Used double for but ran into multiple wrinkles.
    public static boolean wordBreakFor(String s, List<String> wordDict) {
        if (s.length() < 2) {
            return wordDict.contains(s);
        }

        for (int i = 0; i <= s.length() - 1; i++) {
            System.out.println("starting at " + i);
            if (i == s.length() - 1) {
                return wordDict.contains(s.substring(i));
            }
            if (wordDict.contains(s.substring(i))) {
                return true;
            }

            for (int j = i + 1; j <= s.length(); j++) {
                System.out.println("ending at " + j);
                String dummy = s.substring(i, j);
                if (wordDict.contains(dummy)) {
                    i = j - 1;
                    System.out.println("word contained");
                    break;
                }
            }
        }
        return true;
    }

    // Less than Optimal Complexity: Time: O(n³) Space: O(n²)
    public static boolean wordBreak(String s, List<String> wordDict) {
        Map<String, Boolean> memo = new HashMap<>();
        wordBreakHelperLog(s, wordDict, memo);
        return wordBreakHelper(s, wordDict, memo);
    }

    public static boolean wordBreakHelper(String s, List<String> wordDict, Map<String, Boolean> memo) {
        if (wordDict.contains(s)) {
            return true;
        }
        if (memo.containsKey(s)) {
            return memo.get(s);
        }

        for (int i = 1; i <= s.length(); i++) {
            String brokenWord = s.substring(0, i);
            String remainder = s.substring(i);
            if (wordDict.contains(brokenWord)) {
                if (wordBreakHelper(remainder, wordDict, memo)) {
                    memo.put(s, true);
                    return true;
                }
            }
        }
        memo.put(s, false);
        return false;
    }

    static int depth = 0;
    public static boolean wordBreakHelperLog(String s, List<String> wordDict,  Map<String, Boolean> memo) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "CALL wordBreak(\"" + s + "\")");

        if (wordDict.contains(s)) {
            System.out.println(indent + "  -> \"" + s + "\" is a whole word, return true");
            return true;
        }

        if (memo.containsKey(s)) {
            System.out.println(indent + "  -> CACHE HIT for \"" + s + "\", return " + memo.get(s) + " instantly");
            return memo.get(s);
        }

        for (int i = 1; i <= s.length(); i++) {
            String brokenWord = s.substring(0, i);
            String remainder = s.substring(i);

            if (wordDict.contains(brokenWord)) {
                System.out.println(indent + "  \"" + brokenWord + "\" is a word, trying remainder \"" + remainder + "\"");
                depth++;
                boolean result = wordBreakHelperLog(remainder, wordDict, memo);
                depth--;

                if (result) {
                    System.out.println(indent + "  -> \"" + remainder + "\" worked, caching \"" + s + "\" = true");
                    memo.put(s, true);
                    return true;
                } else {
                    System.out.println(indent + "  -> \"" + remainder + "\" failed, trying next split");
                }
            }
        }

        System.out.println(indent + "  -> no split worked for \"" + s + "\", caching false");
        memo.put(s, false);
        return false;
    }
}

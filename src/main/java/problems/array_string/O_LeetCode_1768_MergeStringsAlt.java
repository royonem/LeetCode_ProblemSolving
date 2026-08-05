package problems.array_string;

/*
Took me about 5 and a half minutes. I think as close to optimally solved using pure brain
 */
public class O_LeetCode_1768_MergeStringsAlt {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder builder = new StringBuilder();
        int shortLength = Math.min(word1.length(), word2.length());
        String longerWord = word1.length() > word2.length() ? word1 : word2;
        for (int i = 0; i < shortLength; i++) {
            builder.append(word1.charAt(i));
            builder.append(word2.charAt(i));
        }
        if (longerWord.length() > shortLength) {
            builder.append(longerWord.substring(shortLength));
        }
        return builder.toString();
    }
}

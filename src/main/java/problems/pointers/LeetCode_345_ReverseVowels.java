package problems.pointers;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
Given a string s, reverse only all the vowels in the string and return it.
The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.
Thought process: Looks not difficult on paper. Should i create an array?
I could use Hashmap to track location but that seems inefficient.
 */
public class LeetCode_345_ReverseVowels {
    // Tried string builder and arraylists but doesn't work because i need a placeholder which is near impossible
    public String reverseVowelsOld(String s) {
        StringBuilder builder = new StringBuilder();
        List<Character> availableVowels = new ArrayList<>(
                List.of('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        ArrayList<Character> vowelList = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (!availableVowels.contains(s.charAt(i))) {
                builder.append(s.charAt(i));
            } else {
                vowelList.add(s.charAt(i));
                builder.append(' ');
            }
        }
        builder.reverse();
        int vowelCounter = 0;
        for (int j = 0; j < builder.length(); j++) {
            if (builder.charAt(j) == ' ') {
                builder.setCharAt(j, vowelList.get(vowelCounter));
                vowelCounter++;
            }
        }
        return builder.reverse().toString();
    }

    public static Set<Character> availableVowels = Set.of(
            'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');

    private static final boolean[] IS_VOWEL = new boolean[128];

    static {
        for (char c : "aeiouAEIOU".toCharArray()) {
            IS_VOWEL[c] = true;
        }
    }

    // Using String Builder and pointers
    public String reverseVowelsBuilder(String s) {
        StringBuilder builder = new StringBuilder(s);
        int left = 0;
        int right = builder.length() - 1;
        while (left < right) {
            char leftChar = builder.charAt(left);
            char rightChar = builder.charAt(right);
            if (!availableVowels.contains(leftChar)) {
                left++;
            } else if (!availableVowels.contains(rightChar)) {
                right--;
            } else {
                builder.setCharAt(left, rightChar);
                builder.setCharAt(right, leftChar);
                left++;
                right--;
            }
        }
        return builder.toString();
    }

    // Using Array and pointers (fastest)
    public String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char leftChar = chars[left];
            char rightChar = chars[right];
            if (!availableVowels.contains(leftChar)) {
                left++;
            } else if (!availableVowels.contains(rightChar)) {
                right--;
            } else {
                chars[left] = rightChar;
                chars[right] = leftChar;
                left++;
                right--;
            }
        }
        return new String(chars);
    }

    // Ideal fastest with AI Help. I would never think to make it into a char array like that yet
    public String reverseVowelsIdeal(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char leftChar = chars[left];
            char rightChar = chars[right];
            if (!IS_VOWEL[leftChar]) {
                left++;
            } else if (!IS_VOWEL[rightChar]) {
                right--;
            } else {
                chars[left] = rightChar;
                chars[right] = leftChar;
                left++;
                right--;
            }
        }
        return new String(chars);
    }

}

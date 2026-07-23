package problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeetCode_3_LongestSubstring {

    // Double For Loop (Works but too slow in extreme cases)
    public static int lengthOfLongestSubstringDoubleForLoop(String s) {
        int maxLength = s.length();
        // System.out.println("maxLength = " + maxLength);
        int longestLength = 1;
        int currentLength = 1;

        List<Character> existing = new ArrayList<>();

        for (int i = 0; i < maxLength; i++) {
            // System.out.println("Beginning from letter = " + s.charAt(i));
            existing.add(s.charAt(i));

            for (int j = i + 1; j < maxLength; j++) {
                char letter = s.charAt(j);
                if (existing.contains(letter)) {
                    currentLength = 0;
                    existing.clear();
                    // System.out.println("break. starting from new point");
                } else {
                    existing.add(letter);
                    // System.out.println("existing letters = " + existing);
                    currentLength++;
                    // System.out.println("new current length = " + currentLength);
                }
                if (currentLength > longestLength) {
                    longestLength = currentLength;
                }
            }
            // System.out.println("Begin from next letter");
            existing.clear();
            currentLength = 1;
            // System.out.println("Memory cleared");
        }
        return maxLength == 0 ? maxLength : longestLength;
    }

    // Sliding Window Variant (not really sliding window variant)
    public static int lengthOfLongestSubstringSlidingWindow1(String s) {
        int maxLength = s.length();
        int longestLength = 1;
        int currentLength = 0;

        List<Character> existing = new ArrayList<>();
        for (int i = 0; i < maxLength; i++) {
            char letter = s.charAt(i);
            if (existing.contains(letter)) {
                int removeIndex = existing.indexOf(letter);
                while (existing.contains(letter)) {
                    existing.removeFirst();
                }
                currentLength -= removeIndex;
                existing.add(letter);
            } else {
                existing.add(letter);
                currentLength++;
            }
            if (currentLength > longestLength) {
                longestLength = currentLength;
            }
            System.out.println(existing);
        }
        return maxLength == 0 ? maxLength : longestLength;
    }

    // More Efficient Sliding Window Variant = actually less efficient
    public static int lengthOfLongestSubstringSlidingWindow2(String s) {
        int maxLength = s.length();
        int longestLength = 0;
        int currentLength = 0;

        int leftPoint = 0;
        int rightPoint = 0;

        List<Character> existing = new ArrayList<>();
        for (int i = 0; i < maxLength; i++) {
            char letter = s.charAt(i);
            int lastSeen = existing.lastIndexOf(letter);
            System.out.println("starting with letter = " + letter + " index #" + i);
            System.out.println("last seen = " + lastSeen);
            System.out.println("left and right pointers = " + leftPoint + " " + rightPoint);
            System.out.println("existing word array = " + existing);
            System.out.print("current word scanned = ");
            for (int p = leftPoint; p <= rightPoint; p++) {
                System.out.print(s.charAt(p) + " ");
            }
            System.out.println("");

            if (existing.contains(letter)) {
                if (leftPoint == rightPoint) {
                    existing.add(letter);
                    lastSeen++;
                }
                if (lastSeen >= leftPoint) {
                    existing.add(letter);
                    System.out.println("last seen " + letter + " = " + lastSeen);
                    leftPoint = lastSeen + 1;
                    // currentLength -= lastSeen;
                    System.out.println("match, left pointer moved up to index " + (lastSeen + 1));
                } else {
                    System.out.println("match but before left pointer");
                    existing.add(letter);
                }
            } else {
                existing.add(letter);
                System.out.println("no match, adding letter to array and moving on");
            }
            currentLength = rightPoint - leftPoint + 1;
            rightPoint++;
            if (currentLength > longestLength) {
                longestLength = currentLength;
                System.out.print("longest current word = ");
                for (int p = leftPoint; p <= rightPoint; p++) {
                    System.out.print(s.charAt(p) + " ");
                }
                System.out.println("");
            }
            System.out.println("current length = " + currentLength);
            System.out.println("longest current length = " + longestLength);
            System.out.println("loop finished" + "\n");
        }
        return maxLength == 0 ? maxLength : longestLength;
    }

    // using hashmap = most efficient so far
    public static int lengthOfLongestSubstringHashMapPrint(String s) {
        int maxLength = s.length();
        int longestLength = 0;
        int currentLength = 0;
        int leftPoint = 0;
        int rightPoint = 0;

        Map<Character, Integer> letterMap = new HashMap<>();

        for (int i = 0; i < maxLength; i++) {
            char letter = s.charAt(i);
            int lastSeen = -1;
            if (letterMap.containsKey(letter)) {
                lastSeen = letterMap.get(letter);
            }

            System.out.println("starting with letter = " + letter + " index #" + i);
            System.out.println("last seen = " + lastSeen);
            System.out.println("left and right pointers = " + leftPoint + " " + rightPoint);
            System.out.println("existing word array = " + letterMap);
            System.out.print("current word scanned = ");
            for (int p = leftPoint; p <= rightPoint; p++) {
                System.out.print(s.charAt(p) + " ");
            }
            System.out.println("");

            if (letterMap.containsKey(letter)) {
                if (leftPoint == rightPoint) {
                    letterMap.put(letter, i);
                    lastSeen++;
                }
                if (lastSeen >= leftPoint) {
                    letterMap.put(letter, i);
                    System.out.println("last seen " + letter + " = " + lastSeen);
                    leftPoint = lastSeen + 1;
                    System.out.println("match, left pointer moved up to index " + (lastSeen + 1));
                } else {
                    System.out.println("match but before left pointer");
                    letterMap.put(letter, i);
                }
            } else {
                letterMap.put(letter, i);
                System.out.println("no match, adding letter to array and moving on");
            }
            currentLength = rightPoint - leftPoint + 1;
            rightPoint++;

            if (currentLength > longestLength) {
                longestLength = currentLength;
                System.out.print("longest current word = ");
                for (int p = leftPoint; p <= rightPoint; p++) {
                    System.out.print(s.charAt(p) + " ");
                }
                System.out.println("");
            }

            System.out.println("current length = " + currentLength);
            System.out.println("longest current length = " + longestLength);
            System.out.println("loop finished" + "\n");
        }
        return maxLength == 0 ? maxLength : longestLength;
    }

    // map with no prints (87, 82) most efficient
    public static int lengthOfLongestSubstringHashMap(String s) {
        int maxLength = s.length();
        int longestLength = 0;
        int currentLength;
        int leftPoint = 0;

        Map<Character, Integer> letterMap = new HashMap<>();

        for (int rightPoint = 0; rightPoint < maxLength; rightPoint++) {
            char letter = s.charAt(rightPoint);
            int lastSeen;

            if (letterMap.containsKey(letter)) {
                lastSeen = letterMap.get(letter);
                if (lastSeen >= leftPoint) {
                    leftPoint = lastSeen + 1;
                }
            }
            letterMap.put(letter, rightPoint);
            currentLength = rightPoint - leftPoint + 1;
            if (currentLength > longestLength) {
                longestLength = currentLength;
            }
        }
        return maxLength == 0 ? maxLength : longestLength;
    }
}

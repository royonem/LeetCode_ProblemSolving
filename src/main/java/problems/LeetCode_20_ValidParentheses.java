package problems;

import java.util.*;

/*
Given a string s containing just the characters (, ), {, }, [ and ],
determine if the input string is valid.
An input string is valid if:
Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
 */

/*
Thought Process;
I immediately thought about giving each symbol a value and then validating based on checking the
order of values. Tried using a hashmap. This won't work how I intended though
because of multiple same brackets. I know how to solve this if I were to create a slightly less
optimal code. Maybe I'll try it anyway. Update: never mind.
Oh man I'm worried this is another center out problem. Those aren't easy.
I couldn't solve the last one I encountered. I do think it is a center out ugh.
 */
// ( { [ {  } [  ]  ] {  }  } )
// 1 2 3 2 22 3 33 33 2 22 22 11

public class LeetCode_20_ValidParentheses {

    // First attempt = using double for (doesn't work)
    public boolean isValidDoubleFor(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('(', 1);
        map.put(')', 11);
        map.put('{', 2);
        map.put('}', 22);
        map.put('[', 3);
        map.put(']', 33);

        for (int i = 0; i < s.length() - 1; i++) {
            System.out.println("1st loop");
            int cur = map.get(s.charAt(i));

            for (int j = i + 1; j < s.length(); j++) {
                System.out.println("2nd loop");
                int right = map.get(s.charAt(j));

                if (cur == 1 && right > 11) {
                    System.out.println("check1");
                    return false;
                } else if (cur == 1 && right == 11) {
                    System.out.println("check true");
                    break;
                } else if (cur == 2 && right > 3 && right != 22) {
                    System.out.println("check2");
                    return false;
                } else if (cur == 2 && right == 22) {
                    break;
                } else if (cur == 3 && right > 3 && right != 33) {
                    System.out.println("check3");
                    return false;
                } else if (cur == 3 && right == 33) {
                    break;
                }

                if (j == s.length() - 1 && right < 10) {
                    System.out.println("check4");
                    return false;
                }
            }
        }
        return true;
    }

    // Second attempt = using two pointers and while. don't think this will work either
    public boolean isValidFailed(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('(', 1);
        map.put(')', 11);
        map.put('{', 2);
        map.put('}', 22);
        map.put('[', 3);
        map.put(']', 33);

        int firstRight = -1;
        int point = 0;

        while (point < s.length()) {
            if (map.get(s.charAt(point)) > 10) {
                firstRight = point;
                break;
            }
            point++;
        }

        if (firstRight <= 0) {
            return false;
        }

        int rightPoint = firstRight;
        int leftPoint = firstRight - 1;

        while (leftPoint < s.length() - 1) {
            int cur = map.get(s.charAt(leftPoint));
            int right = map.get(s.charAt(rightPoint));
            if (cur > 10) {
                return false;
            }
            if (right < 10) {
                rightPoint++;
            }


            if (cur % 10 == right % 10) {
                leftPoint += 2;
                rightPoint += 2;
            }
        }
        return true;
    }

    // Third attempt = using stack with idea suggestion
    // Passes but not optimal speed
    public boolean isValidStackMap(String s) {
        Deque<Integer> testStack = new ArrayDeque<>();
        Map<Character, Integer> map = new HashMap<>();
        map.put('(', 1);
        map.put(')', 11);
        map.put('{', 2);
        map.put('}', 22);
        map.put('[', 3);
        map.put(']', 33);

        for (int i = 0; i < s.length(); i++) {
            int cur = map.get(s.charAt(i));
            if (cur < 10) {
                testStack.push(cur);
            } else if (cur > 10) {
                if (testStack.peek() == null) {
                    return false;
                }
                if (testStack.peek() % 10 == cur % 10) {
                    testStack.pop();
                } else if (testStack.peek() % 10 != cur % 10) {
                    return false;
                }
            }
        }
        return testStack.isEmpty();
    }

    // Ideal Code - AI
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> map = Map.of(')', '(', ']', '[', '}', '{');

        for (char c : s.toCharArray()) {
            if (map.containsValue(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty() || stack.pop() != map.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

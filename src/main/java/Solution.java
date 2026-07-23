
import problems.LeetCode_2_AddTwoNumbers;

import java.util.Arrays;

import static problems.LeetCode_2_AddTwoNumbers.addTwoNumbers;

class Solution {
    // Unsolved: 10
    public static void main(String[] args) {
        System.out.println("573 + 541");

        LeetCode_2_AddTwoNumbers.ListNode l1 =
                new LeetCode_2_AddTwoNumbers.ListNode(9,
                        new LeetCode_2_AddTwoNumbers.ListNode(9,
                                new LeetCode_2_AddTwoNumbers.ListNode(9,
                                        new LeetCode_2_AddTwoNumbers.ListNode(9,
                                                new LeetCode_2_AddTwoNumbers.ListNode(9,
                                                        new LeetCode_2_AddTwoNumbers.ListNode(9,
                                                                new LeetCode_2_AddTwoNumbers.ListNode(9)))))));

        LeetCode_2_AddTwoNumbers.ListNode l2 =
                new LeetCode_2_AddTwoNumbers.ListNode(9,
                        new LeetCode_2_AddTwoNumbers.ListNode(9,
                                new LeetCode_2_AddTwoNumbers.ListNode(9,
                                        new LeetCode_2_AddTwoNumbers.ListNode(9))));

        LeetCode_2_AddTwoNumbers.ListNode l3 =
                new LeetCode_2_AddTwoNumbers.ListNode(5,
                        new LeetCode_2_AddTwoNumbers.ListNode(7,
                                new LeetCode_2_AddTwoNumbers.ListNode(3)));

        LeetCode_2_AddTwoNumbers.ListNode l4 =
                new LeetCode_2_AddTwoNumbers.ListNode(5,
                        new LeetCode_2_AddTwoNumbers.ListNode(4,
                                new LeetCode_2_AddTwoNumbers.ListNode(1)));


        LeetCode_2_AddTwoNumbers.ListNode l5 =
                new LeetCode_2_AddTwoNumbers.ListNode(9,
                        new LeetCode_2_AddTwoNumbers.ListNode(9));

        LeetCode_2_AddTwoNumbers.ListNode l6 =
                new LeetCode_2_AddTwoNumbers.ListNode(1);

        LeetCode_2_AddTwoNumbers.ListNode result = addTwoNumbers(l3, l4);

        System.out.println("correct answer = 8,9,9,9,0,0,0,1");
        System.out.print("Result list: ");
        LeetCode_2_AddTwoNumbers.ListNode curr = result;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " -> " : ""));
            curr = curr.next;
        }
        System.out.println("");
    }
}

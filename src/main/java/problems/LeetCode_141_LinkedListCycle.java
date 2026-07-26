package problems;

import tools.ListNode;

import java.util.ArrayList;
import java.util.List;

/*
Given head, the head of a linked list, determine if the linked list has a cycle in it.
There is a cycle in a linked list if there is some node in the list
that can be reached again by continuously following the next pointer.
Internally, pos is used to denote the index of the node that tail's next pointer is connected to.
Note that pos is not passed as a parameter.
Return true if there is a cycle in the linked list. Otherwise, return false.
 */

/*
Thought Process: Right off the bat, even though this is classified as easy, to me it's not.
Mainly because it revolves around LinkedLists which I had a tough time struggling with before.
At least it'll give me more practice with it even though it's an outdated method.
I'm thinking I need to use either a For or a While Loop to solve this. Also think maybe I need an array
or something to track the actual contents of the LinkedList and compare.
Doesn't look bad but what happens if there's just 2 parts of the LinkedList that are extremely long
and identical without actually being a cycle?
So I solved it and the key was to use two trackers at different speeds.
Something really simple and yet I couldn't think of it. I need to start thinking outside the box more.
 */

public class LeetCode_141_LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}

package problems.unsolved;

import tools.ListNode;

import java.util.HashMap;
import java.util.Map;

/*
You are given the head of a singly linked-list. The list can be represented as:
L0 → L1 → … → Ln - 1 → Ln
Reorder the list to be on the following form:
L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …
You may not modify the values in the list's nodes. Only nodes themselves may be changed.
 */
/*
Thought process: How would I even do this? I can't simply figure out how many nodes in a linked list.
My brain immediately goes to; oh, this is probably recursion. Let's see if there's a way I guess.
I'm also thinking I need to use a memo?
Now I'm thinking It's actually not recursion. Maybe two pointer?
So using Hashmaps is not the way to go apparently.
 */
public class LeetCode_143_ReorderList {
    // HashMap variant. Failed. Too complex
    public void reorderListMap(ListNode head) {
        Map<Integer, ListNode> firstHalf = new HashMap<>();
        Map<Integer, ListNode> secondHalf = new HashMap<>();
        ListNode slow = head;
        ListNode fast = head;
        int size = 1;
        int middle = 1;
        int counter = 0;
        int counter2 = 0;

        while (slow.next != null) {
            if (fast.next != null) {
                firstHalf.put(counter, slow);
                if (fast.next.next == null) {
                    slow = slow.next;
                    fast = fast.next;
                    size++;
                    middle++;
                } else {
                    slow = slow.next;
                    fast = fast.next.next;
                    size += 2;
                    middle++;
                }
                counter++;
            } else {
                secondHalf.put(size - middle - 1 - counter2, slow);
                slow = slow.next;
                counter2++;
            }
        }

        while (counter2 > 0) {
            head.next = firstHalf.get(1);
            counter2--;
        }

        for (int i = 1; i <= middle; i++) {
            head.next = firstHalf.get(i);
            head = head.next;
            if (secondHalf.size() >= i) {
                head.next = secondHalf.get(i);
            }
        }
    }

    // Failed. Taking ab reak
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Find End and Middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode curr = slow.next;
        slow.next = null;
        ListNode prev = null;

        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
    }

    // AI Cheat with prints for tracking
    public void reorderListCheat(ListNode head) {
        if (head == null || head.next == null) return;

        System.out.println("=== 1. FINDING THE MIDDLE ===");
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            System.out.println("Slow = " + slow.val);
            System.out.println("Fast = " + fast.val);
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("-> Middle found! 'slow' is pointing at node: " + slow.val);

        System.out.println("\n=== 2. CUTTING AND REVERSING THE SECOND HALF ===");
        ListNode curr = slow.next; // Start of second half
        slow.next = null;          // Cut the list
        ListNode prev = null;

        System.out.println("-> Cut made. First half ends at: " + slow.val);
        System.out.println("-> Second half starts at: " + curr.val);

        int step = 1;
        while (curr != null) {
            System.out.println("\n--- Reversal Loop Iteration " + step + " ---");
            System.out.println("Before changes -> curr is at: " + curr.val + ", prev is at: " + (prev == null ? "null" : prev.val));

            ListNode nextTemp = curr.next; // 1. Save the rest
            System.out.println("1. Saved nextTemp as: " + (nextTemp == null ? "null" : nextTemp.val));

            curr.next = prev;            // 2. Flip backward
            System.out.println("2. Flipped " + curr.val + ".next to point to: " + (prev == null ? "null" : prev.val));

            prev = curr;                 // 3. Shift prev
            System.out.println("3. Shifted prev up to: " + prev.val);

            curr = nextTemp;             // 4. Shift curr
            System.out.println("4. Shifted curr up to: " + (curr == null ? "null" : curr.val));

            step++;
        }

        System.out.println("\n-> Reversal complete! 'prev' is now sitting on the new head: " + prev.val);

        System.out.println("\n=== 3. ZIPPING THE TWO HALVES TOGETHER ===");
        ListNode first = head;
        ListNode second = prev;

        while (second != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
        System.out.println("-> Zipping complete!");
    }
}

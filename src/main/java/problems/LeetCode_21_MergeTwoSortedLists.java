package problems;

import tools.ListNode;

/*
You are given the heads of two sorted linked lists list1 and list2.
Merge the two lists into one sorted list.
The list should be made by splicing together the nodes of the first two lists.
Return the head of the merged linked list.
 */
public class LeetCode_21_MergeTwoSortedLists {
    // Original (35 minutes)
    public ListNode mergeTwoListsOG(ListNode list1, ListNode list2) {
        ListNode newNode = new ListNode();
        ListNode current = newNode;

        while (list1 != null || list2 != null) {
            if (list2 == null) {
                current.next = new ListNode(list1.val);
                list1 = list1.next;
                current = current.next;
                continue;
            } else if (list1 == null) {
                current.next = new ListNode(list2.val);
                list2 = list2.next;
                current = current.next;
                continue;
            }

            if (list1.val < list2.val) {
                current.next = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                current.next = new ListNode(list2.val);
                list2 = list2.next;
            }
            current = current.next;
        }
        return newNode.next;
    }

    // Attempt at more compact
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newNode = new ListNode();
        ListNode current = newNode;

        while (list1 != null || list2 != null) {
            if (list1 == null || list2 == null) {
                current.next = list1 == null ? list2 : list1;
                current = current.next;
                break;
            }

            if (list1.val < list2.val) {
                current.next = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                current.next = new ListNode(list2.val);
                list2 = list2.next;
            }
            current = current.next;
        }
        return newNode.next;
    }
}

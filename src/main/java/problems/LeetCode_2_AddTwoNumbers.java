package problems;

// Unsolved
public class LeetCode_2_AddTwoNumbers {
    /* You are given two non-empty linked lists representing two non-negative integers.
    The digits are stored in reverse order, and each of their nodes contains a single digit.
    Add the two numbers and return the sum as a linked list.
    You may assume the two numbers do not contain any leading zero, except the number 0 itself.
     */

    //shit load of next
    public static ListNode addTwoNumbersNext(ListNode l1, ListNode l2) {
        boolean carryOver = false;
        ListNode l3 = new ListNode(0);
        ListNode current = l3;

        if (l1.val + l2.val > 9) {
            current.next = new ListNode(l1.val + l2.val - 10);
            carryOver = true;
        } else {
            current.next = new ListNode(l1.val + l2.val);
        }
        current = current.next;

        while ((l1 != null) || (l2 != null)) {
            if (carryOver) {
                if (l1.next == null) {
                    if (l2.next.val == 9) {
                        current.next = new ListNode(9);
                    } else {
                        current.next = new ListNode(l2.next.val + 1);
                        l2 = l2.next;
                    }
                    break;
                } else if (l2.next == null) {
                    if (l1.next.val == 9) {
                        current.next = new ListNode(9);
                    } else {
                        current.next = new ListNode(l1.next.val + 1);
                        l1 = l1.next;
                    }
                    break;
                }

                if (l1.next.val + l2.next.val >= 9) {
                    current.next = new ListNode((l1.next.val + l2.next.val) - 9);
                    System.out.println("test");
                } else {
                    current.next = new ListNode(l1.next.val + l2.next.val + 1);
                    carryOver = false;
                }
            } else {
                if (l1.next == null) {
                    current.next = new ListNode(l2.next.val);
                    l2 = l2.next;
                    break;
                } else if (l2.next == null) {
                    current.next = new ListNode(l1.next.val);
                    l1 = l1.next;
                    break;
                }

                if (l1.next.val + l2.next.val > 9) {
                    current.next = new ListNode((l1.next.val + l2.next.val) - 10);
                    carryOver = true;
                } else {
                    current.next = new ListNode(l1.next.val + l2.next.val);
                }
            }
            current = current.next;
            l1 = l1.next;
            l2 = l2.next;
        }

        if (l1.next == null && l2.next == null && carryOver) {
            current.next = new ListNode(1);
        }
        if (carryOver) {
            current.val = current.val + 1;
        }

        return l3.next;
    }

    // not ideal either
    public static ListNode addTwoNumbersFail(ListNode l1, ListNode l2) {
        boolean carryOver = false;
        ListNode l3 = new ListNode(0);
        ListNode current = l3;

        if (l1.val + l2.val > 9) {
            current.next = new ListNode(l1.val + l2.val - 10);
            carryOver = true;
        } else {
            current.next = new ListNode(l1.val + l2.val);
        }

        current = current.next;
        l1 = l1.next;
        l2 = l2.next;

        while (l1 != null || l2 != null) {
            boolean l1HasNext = (l1 != null && l1.next != null);
            boolean l2HasNext = (l2 != null && l2.next != null);
            if (l1HasNext || l2HasNext) {
                if (carryOver) {
                    if (l1 == null || l1.next == null) {
                        if (l2.val == 9) {
                            current.next = new ListNode(0);
                        } else {
                            current.next = new ListNode(l2.val + 1);
                            l2 = l2.next;
                        }
                        l2 = l2.next;
                        current = current.next;
                        continue;
                    } else if (l2 == null || l2.next == null) {
                        if (l1.val == 9) {
                            current.next = new ListNode(0);
                        } else {
                            current.next = new ListNode(l1.val + 1);
                            l1 = l1.next;
                        }
                        l1 = l1.next;
                        current = current.next;
                        continue;
                    }
                }
                if (l1 == null || l1.next == null) {
                    if (l2.val == 9) {
                        current.next = new ListNode(9);
                    } else {
                        current.next = new ListNode(l2.val + 1);
                    }
                    l2 = l2.next;
                    current = current.next;
                    continue;
                } else if (l2 == null || l2.next == null) {
                    if (l1.val == 9) {
                        current.next = new ListNode(9);
                    } else {
                        current.next = new ListNode(l1.val + 1);
                    }
                    l1 = l1.next;
                    current = current.next;
                    continue;
                }
            }

            if (carryOver) {
                if (l1.val + l2.val >= 9) {
                    current.next = new ListNode((l1.val + l2.val) - 9);
                    System.out.println(l1.val);
                    System.out.println(l2.val);
                    System.out.println(current.next.val);
                } else {
                    current.next = new ListNode(l1.val + l2.val + 1);
                    carryOver = false;
                    System.out.println("test");
                }
            } else {
                if (l1.val + l2.val > 9) {
                    current.next = new ListNode((l1.val + l2.val) - 10);
                    carryOver = true;
                } else {
                    current.next = new ListNode(l1.val + l2.val);
                }
            }
            current = current.next;
            l1 = l1.next;
            l2 = l2.next;
            System.out.println("reached");
        }

        if (carryOver) {
            current.next = new ListNode(1);
        }

        return l3.next;
    }

    // correct solution
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int sum = val1 + val2 + carry;
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummy.next;
    }

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {
        }

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}

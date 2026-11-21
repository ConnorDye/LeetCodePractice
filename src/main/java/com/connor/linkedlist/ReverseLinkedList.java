package com.connor.linkedlist;


//TimeO(n) Each node is processed once as recursion unwinds.
//Auxiliary space O(n) The recursive call stack can contain up to n calls.
public class ReverseLinkedList {

    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseList(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;

    }


    public static ListNode reverseList2(ListNode head) {
        ListNode previous = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next; // Save next node with the rest of the list
            current.next = previous;      // Reverse pointer
            previous = current;           // Advance previous
            current = next;               // Advance current
        }

        return previous;
    }
}

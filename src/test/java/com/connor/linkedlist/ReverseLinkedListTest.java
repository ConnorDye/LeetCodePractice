package com.connor.linkedlist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReverseLinkedListTest {
    @Test
    public void testReverseList(){
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode reversed = ReverseLinkedList.reverseList(head);
        assertEquals(5, reversed.val);
        assertEquals(4, reversed.next.val);
        assertEquals(3, reversed.next.next.val);
        assertEquals(2, reversed.next.next.next.val);
        assertEquals(1, reversed.next.next.next.next.val);




    }

    @Test
    public void testReverseListIteratively() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);


        ListNode reversed2 = ReverseLinkedList.reverseList2(head);
        assertEquals(5, reversed2.val);
        assertEquals(4, reversed2.next.val);
        assertEquals(3, reversed2.next.next.val);
        assertEquals(2, reversed2.next.next.next.val);
        assertEquals(1, reversed2.next.next.next.next.val);
    }
}

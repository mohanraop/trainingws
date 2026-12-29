package com.interview.linklist;

/**
 * Removes duplicates from a sorted list, keeping one node per value.
 * Time complexity O(n), space complexity O(1).
 *
 * http://www.geeksforgeeks.org/remove-duplicates-from-a-sorted-linked-list/
 * Test cases
 * All duplicates
 * No duplicates
 * Duplicates only in starting
 * Duplicates only at the end
 * 0 1 or more nodes in the list
 */
public class RemoveDuplicatesSortedList {

    public void removeDuplicates(Node head){
        Node current = head;
        while(current != null && current.next != null){
            if(current.data == current.next.data){
                current.next = current.next.next;
            }else{
                current = current.next;
            }
        }
    }
    
    public static void main(String[] args){
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{1, 1, 1, 4, 4, 5, 6, 6, 6}) {
            head = ll.addNode(value, head);
        }
        RemoveDuplicatesSortedList rds = new RemoveDuplicatesSortedList();
        rds.removeDuplicates(head);
        ll.printList(head);
    }
}

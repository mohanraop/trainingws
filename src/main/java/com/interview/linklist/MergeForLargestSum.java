package com.interview.linklist;

/**
 * Given two sorted lists with some common values, builds the path of maximum sum that may switch between
 * the lists only at common nodes. Between two consecutive common nodes the segment with the larger sum
 * is kept. Time complexity O(m + n), space complexity O(1) (lists are re-linked in place).
 *
 * http://www.geeksforgeeks.org/maximum-sum-linked-list-two-sorted-linked-lists-common-nodes/
 * Test cases
 * Test that chains never meet
 * Test that chain meets only once
 * Test that chain meets multiple times
 * Test that one chain ends where it meets chain 2
 */
public class MergeForLargestSum {

    Node maxChain(Node head1, Node head2){
        if(head1 == null){
            return head2;
        }
        if(head2 == null){
            return head1;
        }
        Node curr1 = head1;
        Node curr2 = head2;
        int sum1 = 0;
        int sum2 = 0;
        Node result = null;
        Node prev = null;
        while(curr1!= null && curr2 != null){
            if(curr1.data == curr2.data){
                sum1 += curr1.data;
                sum2 += curr2.data;
                if(sum1 <= sum2){
                    if(result == null){
                        result = head2;
                        prev = curr2;
                    }else{
                        prev.next = head2.next;
                        prev = curr2;
                    }
                }else{
                    if(result == null){
                        result = head1;
                        prev = curr1;
                    }else{
                        prev.next = head1.next;
                        prev = curr1;
                    }
                }
                head1 = curr1;
                head2 = curr2;
                sum1 = 0;
                sum2 = 0;
                curr1 = curr1.next;
                curr2 = curr2.next;
            }
            else if(curr1.data < curr2.data){
                sum1 += curr1.data;
                curr1 = curr1.next;
            }
            else{
                sum2 += curr2.data;
                curr2 = curr2.next;
            }
        }
        while(curr1 != null){
            sum1+= curr1.data;
            curr1 = curr1.next;
        }
        while(curr2 != null){
            sum2 += curr2.data;
            curr2 = curr2.next;
        }
        if(result != null){
            prev.next = sum1 <= sum2 ? head2.next : head1.next;
        }else{
            result = sum1 <= sum2 ? head2 : head1;
        }
        return result;
    }
    
    public static void main(String[] args){
        LinkList ll = new LinkList();
        Node head1 = null;
        for (int value : new int[]{1, 3, 30, 90, 120, 240, 243, 251, 511}) {
            head1 = ll.addNode(value, head1);
        }
        Node head2 = null;
        for (int value : new int[]{0, 3, 12, 32, 90, 125, 240, 249, 251, 260}) {
            head2 = ll.addNode(value, head2);
        }

        MergeForLargestSum mls = new MergeForLargestSum();
        Node result = mls.maxChain(head1, head2);
        ll.printList(result);
    }
}

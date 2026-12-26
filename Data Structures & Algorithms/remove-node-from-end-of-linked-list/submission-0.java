/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null){
            return head;
        }

        ListNode temp = new ListNode(0, head);
        ListNode slowPtr = temp;
        ListNode fastPtr = head;

        while(n>0){
            fastPtr = fastPtr.next;
            n--;
        }

        while(fastPtr != null){
            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next;
        }

        slowPtr.next = slowPtr.next.next;
        return temp.next;
    }
}

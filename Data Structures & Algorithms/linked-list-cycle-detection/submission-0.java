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
    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> visited = new HashSet<>();
        ListNode temp = head;

        if(head == null || head.next == null){
            return false; //because it is not cyclic
        }

        while(temp != null){
            if(!visited.contains(temp)){
                visited.add(temp);
                temp = temp.next;
            } else {
                return true;
            }
        }

        return false;
    }
}

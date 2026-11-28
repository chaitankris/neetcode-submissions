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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if(l1 == null){
            return l2;
        }

        if(l2 == null){
            return l1;
        }
        ListNode start = new ListNode(-1000);
        ListNode head = start;

        while(l1 != null && l2 != null){
            if(l1.val <= l2.val){
                ListNode temp = l1.next;
                start.next = l1;
                l1.next = null;
                start = start.next;
                l1 = temp;
            }else {
                ListNode temp = l2.next;
                start.next = l2;
                l2.next = null;
                start = start.next;
                l2 = temp;
            }
        }

        if(l1 != null){
            start.next = l1;
        }

        if(l2 != null){
            start.next = l2;
        }

        return head.next;

    }
}
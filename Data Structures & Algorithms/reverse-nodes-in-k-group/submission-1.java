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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode prevGroup = dummy;


        while(true){
            // We pass prevGroup as its not part of our group
            ListNode kthNode = getKthNode(prevGroup, k);

            if(kthNode == null){
                break;
            }

            ListNode nextGroup = kthNode.next;

            // reverse the group

            ListNode prev = nextGroup;
            // As this is the first Node of our group
            ListNode cur = prevGroup.next;

            while(cur != nextGroup){
                ListNode temp = cur.next;
                cur.next = prev;
                prev = cur;
                cur = temp;
            }
            
            ListNode temp = prevGroup.next;
            prevGroup.next = kthNode;
            prevGroup = temp ;
        }

        return dummy.next;
    }

    public ListNode getKthNode(ListNode cur , int k){
        while(cur!=null && k>0){
            cur = cur.next;
            k--;
        }
        return cur;
    }
}

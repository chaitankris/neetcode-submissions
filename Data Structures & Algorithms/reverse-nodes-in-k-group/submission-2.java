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
            
            // 1. Save the original first node (which is now the tail of this reversed group)
            ListNode temp = prevGroup.next;
            // 2. Connect the previous group to the new head of this reversed group
            prevGroup.next = kthNode;
            // 3. Advance prevGroup to the tail of this group, ready for the next iteration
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
